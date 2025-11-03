package org.sang.bean;

import java.sql.Timestamp;

/**
 * 内容推荐日志表，存储推荐记录与用户行为反馈
 */
public class ContentRecommendationLog {
    private Long id;
    private Long userId; // 关联的用户ID
    private Long contentId; // 推荐的内容ID（文章ID）
    private String recommendationType; // 推荐类型：personalized(个性化推荐), hot(热门推荐), similar(相似推荐), etc.
    private Timestamp recommendationTime; // 推荐时间
    private String userAction; // 用户行为：click(点击), read(阅读), like(点赞), share(分享), ignore(忽略)
    private Timestamp actionTime; // 行为发生时间
    private String feedback; // 用户反馈（如果有）
    private Integer score; // 评分（用于推荐算法优化）

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getContentId() {
        return contentId;
    }

    public void setContentId(Long contentId) {
        this.contentId = contentId;
    }

    public String getRecommendationType() {
        return recommendationType;
    }

    public void setRecommendationType(String recommendationType) {
        this.recommendationType = recommendationType;
    }

    public Timestamp getRecommendationTime() {
        return recommendationTime;
    }

    public void setRecommendationTime(Timestamp recommendationTime) {
        this.recommendationTime = recommendationTime;
    }

    public String getUserAction() {
        return userAction;
    }

    public void setUserAction(String userAction) {
        this.userAction = userAction;
    }

    public Timestamp getActionTime() {
        return actionTime;
    }

    public void setActionTime(Timestamp actionTime) {
        this.actionTime = actionTime;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}