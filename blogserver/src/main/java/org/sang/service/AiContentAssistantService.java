package org.sang.service;

import org.sang.bean.AiContentAssistant;
import org.sang.mapper.AiContentAssistantMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * AI内容助手服务接口及实现
 */
@Service
@Transactional
public class AiContentAssistantService {
    @Autowired
    private AiContentAssistantMapper aiContentAssistantMapper;

    /**
     * 保存AI生成的内容
     * @param aiContentAssistant AI内容助手实体
     * @return 保存成功的记录数
     */
    public int saveAiContent(AiContentAssistant aiContentAssistant) {
        return aiContentAssistantMapper.insert(aiContentAssistant);
    }

    /**
     * 根据ID删除AI内容
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    public int deleteAiContentById(Long id) {
        return aiContentAssistantMapper.deleteById(id);
    }

    /**
     * 更新AI内容
     * @param aiContentAssistant AI内容助手实体
     * @return 更新成功的记录数
     */
    public int updateAiContent(AiContentAssistant aiContentAssistant) {
        return aiContentAssistantMapper.update(aiContentAssistant);
    }

    /**
     * 根据ID获取AI内容
     * @param id 记录ID
     * @return AI内容助手实体
     */
    public AiContentAssistant getAiContentById(Long id) {
        return aiContentAssistantMapper.selectById(id);
    }

    /**
     * 根据文章ID获取AI内容
     * @param articleId 文章ID
     * @return AI内容助手实体列表
     */
    public List<AiContentAssistant> getAiContentByArticleId(Long articleId) {
        return aiContentAssistantMapper.selectByArticleId(articleId);
    }

    /**
     * 根据用户ID获取AI内容
     * @param userId 用户ID
     * @return AI内容助手实体列表
     */
    public List<AiContentAssistant> getAiContentByUserId(Long userId) {
        return aiContentAssistantMapper.selectByUserId(userId);
    }

    /**
     * 根据类型获取AI内容
     * @param type 内容类型
     * @return AI内容助手实体列表
     */
    public List<AiContentAssistant> getAiContentByType(String type) {
        return aiContentAssistantMapper.selectByType(type);
    }

    /**
     * 获取所有AI内容
     * @return AI内容助手实体列表
     */
    public List<AiContentAssistant> getAllAiContent() {
        return aiContentAssistantMapper.selectAll();
    }
}
