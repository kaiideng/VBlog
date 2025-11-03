package org.sang.bean;

import java.sql.Timestamp;

/**
 * 文章日度数据实体类
 * 记录每篇文章每天的互动数据（阅读、点赞、评论、分享）
 */
public class ContentDataDaily {
    private Long id;
    private Long articleId;
    private Long userId;
    private Timestamp dataDate;
    private Integer pageView;
    private Integer likeCount;
    private Integer commentCount;
    private Integer shareCount;
    private String sourceChannels;
    private Timestamp createTime;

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

    public Timestamp getDataDate() {
        return dataDate;
    }

    public void setDataDate(Timestamp dataDate) {
        this.dataDate = dataDate;
    }

    public Integer getPageView() {
        return pageView;
    }

    public void setPageView(Integer pageView) {
        this.pageView = pageView;
    }

    public Integer getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(Integer likeCount) {
        this.likeCount = likeCount;
    }

    public Integer getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(Integer commentCount) {
        this.commentCount = commentCount;
    }

    public Integer getShareCount() {
        return shareCount;
    }

    public void setShareCount(Integer shareCount) {
        this.shareCount = shareCount;
    }

    public String getSourceChannels() {
        return sourceChannels;
    }

    public void setSourceChannels(String sourceChannels) {
        this.sourceChannels = sourceChannels;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }
}