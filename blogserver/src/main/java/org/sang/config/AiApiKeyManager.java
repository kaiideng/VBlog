package org.sang.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * AI API密钥管理器
 * 用于统一管理第三方大模型API的密钥
 */
@Component
public class AiApiKeyManager {
    
    @Value("${ai.api.key:}")
    private String apiKey;
    
    @Value("${ai.api.secret:}")
    private String apiSecret;
    
    @Value("${ai.api.model:}")
    private String defaultModel;
    
    /**
     * 获取API密钥
     * @return API密钥
     */
    public String getApiKey() {
        return apiKey;
    }
    
    /**
     * 获取API密钥
     * @param serviceName 服务名称（预留扩展多服务支持）
     * @return API密钥
     */
    public String getApiKey(String serviceName) {
        // 目前只支持单服务，预留扩展多服务支持
        return getApiKey();
    }
    
    /**
     * 获取API密钥
     * @return API密钥
     */
    public String getApiSecret() {
        return apiSecret;
    }
    
    /**
     * 获取API密钥
     * @param serviceName 服务名称（预留扩展多服务支持）
     * @return API密钥
     */
    public String getApiSecret(String serviceName) {
        // 目前只支持单服务，预留扩展多服务支持
        return getApiSecret();
    }
    
    /**
     * 获取默认模型名称
     * @return 默认模型名称
     */
    public String getDefaultModel() {
        return defaultModel;
    }
    
    /**
     * 获取默认模型名称
     * @param serviceName 服务名称（预留扩展多服务支持）
     * @return 默认模型名称
     */
    public String getDefaultModel(String serviceName) {
        // 目前只支持单服务，预留扩展多服务支持
        return getDefaultModel();
    }
    
    /**
     * 检查API密钥是否有效
     * @return 是否有效
     */
    public boolean isApiKeyValid() {
        return apiKey != null && !apiKey.isEmpty();
    }
    
    /**
     * 检查API密钥是否有效
     * @param serviceName 服务名称（预留扩展多服务支持）
     * @return 是否有效
     */
    public boolean isApiKeyValid(String serviceName) {
        // 目前只支持单服务，预留扩展多服务支持
        return isApiKeyValid();
    }
}