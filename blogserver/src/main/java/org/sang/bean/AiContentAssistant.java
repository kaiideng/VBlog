package org.sang.bean;

import java.sql.Timestamp;

/**
 * AI内容助手表，存储AI生成的草稿、摘要、标签等
 */
public class AiContentAssistant {
    private Long id;
    private Long articleId; // 关联的文章ID
    private Long userId; // 关联的用户ID
    private String type; // 内容类型：draft(草稿), summary(摘要), tags(标签), etc.
    private String content; // 生成的内容
    private String modelName; // 使用的模型名称
    private Timestamp generateTime; // 生成时间
    private String status; // 状态：success(成功), failed(失败), pending(处理中)
    private String errorMessage; // 错误信息（如果生成失败）

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Timestamp getGenerateTime() {
        return generateTime;
    }

    public void setGenerateTime(Timestamp generateTime) {
        this.generateTime = generateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}