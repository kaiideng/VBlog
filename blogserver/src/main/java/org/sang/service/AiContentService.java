package org.sang.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.sang.config.AiApiKeyManager;
import org.sang.config.AiRequestLimiter;
import org.sang.pojo.AiContentAssistant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

/**
 * AI内容服务
 * 用于调用第三方大模型API生成内容
 */
@Service
public class AiContentService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private AiApiKeyManager aiApiKeyManager;
    
    @Autowired
    private AiRequestLimiter aiRequestLimiter;
    
    @Autowired
    private AiContentAssistantService aiContentAssistantService;
    
    @Value("${ai.api.url}")
    private String aiApiUrl;
    
    @Value("${ai.api.model}")
    private String defaultModel;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * 生成AI内容
     * @param prompt 提示词
     * @return AI生成的内容
     * @throws Exception 异常
     */
    @Cacheable(value = "aiContent", key = "#prompt + #model")
    public String generateContent(String prompt) throws Exception {
        return generateContent(prompt, defaultModel);
    }
    
    /**
     * 生成AI内容
     * @param prompt 提示词
     * @param model 模型名称
     * @return AI生成的内容
     * @throws Exception 异常
     */
    @Cacheable(value = "aiContent", key = "#prompt + #model")
    public String generateContent(String prompt, String model) throws Exception {
        // 检查API密钥是否有效
        if (!aiApiKeyManager.isApiKeyValid()) {
            throw new IllegalArgumentException("AI API密钥未配置或无效");
        }
        
        // 尝试获取限流令牌
        if (!aiRequestLimiter.tryAcquire(5000)) {
            throw new TimeoutException("请求过于频繁，请稍后再试");
        }
        
        // 构建请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(aiApiKeyManager.getApiKey());
        
        // 构建请求体
        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "user", "content", prompt));
        
        Map<String, Object> requestBody = Map.of(
            "model", model,
            "messages", messages,
            "temperature", 0.7,
            "max_tokens", 1000
        );
        
        // 发送请求
        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);
        
        try {
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                aiApiUrl,
                HttpMethod.POST,
                requestEntity,
                String.class
            );
            
            // 解析响应
            return parseResponse(responseEntity.getBody());
        } catch (HttpClientErrorException e) {
            // 处理API错误
            throw new Exception("AI API调用失败: " + e.getResponseBodyAsString(), e);
        } catch (Exception e) {
            // 处理其他错误
            throw new Exception("AI内容生成失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 生成文章摘要
     * @param articleContent 文章内容
     * @return 文章摘要
     * @throws Exception 异常
     */
    public String generateArticleSummary(String articleContent) throws Exception {
        String prompt = "请为以下文章生成一篇简洁的摘要（不超过200字）：\n" + articleContent;
        return generateContent(prompt);
    }
    
    /**
     * 生成文章标签
     * @param articleContent 文章内容
     * @return 文章标签（逗号分隔）
     * @throws Exception 异常
     */
    public String generateArticleTags(String articleContent) throws Exception {
        String prompt = "请为以下文章生成5个相关的标签（用逗号分隔）：\n" + articleContent;
        return generateContent(prompt);
    }
    
    /**
     * 生成文章草稿
     * @param topic 文章主题
     * @return 文章草稿
     * @throws Exception 异常
     */
    public String generateArticleDraft(String topic) throws Exception {
        String prompt = "请以'" + topic + "'为主题生成一篇500字左右的文章草稿：\n";
        return generateContent(prompt);
    }
    
    /**
     * 保存AI生成的内容到数据库
     * @param articleId 文章ID
     * @param type 内容类型（1:草稿, 2:摘要, 3:标签）
     * @param content 内容
     * @return 保存后的AI内容助手对象
     * @throws Exception 异常
     */
    public AiContentAssistant saveAiContent(Long articleId, Integer type, String content) throws Exception {
        AiContentAssistant aiContent = new AiContentAssistant();
        aiContent.setArticleId(articleId);
        aiContent.setType(type);
        aiContent.setContent(content);
        return aiContentAssistantService.saveAiContent(aiContent);
    }
    
    /**
     * 解析AI API响应
     * @param responseBody 响应体
     * @return 解析后的内容
     * @throws Exception 异常
     */
    private String parseResponse(String responseBody) throws Exception {
        JsonNode rootNode = objectMapper.readTree(responseBody);
        JsonNode choicesNode = rootNode.get("choices");
        
        if (choicesNode != null && choicesNode.isArray() && choicesNode.size() > 0) {
            JsonNode firstChoice = choicesNode.get(0);
            JsonNode messageNode = firstChoice.get("message");
            JsonNode contentNode = messageNode.get("content");
            
            if (contentNode != null && contentNode.isTextual()) {
                return contentNode.asText().trim();
            }
        }
        
        throw new Exception("无法解析AI API响应: " + responseBody);
    }
}