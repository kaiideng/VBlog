package org.sang.bean;

import java.sql.Timestamp;
import java.util.List;

/**
 * 用户阅读偏好表，存储用户的阅读偏好信息
 */
public class UserContentPreference {
    private Long id;
    private Long userId; // 关联的用户ID
    private List<String> preferredTags; // 偏好的标签列表
    private List<Long> preferredCategories; // 偏好的分类ID列表
    private String preferredContentTypes; // 偏好的内容类型（如技术、生活、娱乐等）
    private Timestamp createTime; // 创建时间
    private Timestamp updateTime; // 更新时间
    private Integer weight; // 权重，用于推荐算法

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

    public List<String> getPreferredTags() {
        return preferredTags;
    }

    public void setPreferredTags(List<String> preferredTags) {
        this.preferredTags = preferredTags;
    }

    public List<Long> getPreferredCategories() {
        return preferredCategories;
    }

    public void setPreferredCategories(List<Long> preferredCategories) {
        this.preferredCategories = preferredCategories;
    }

    public String getPreferredContentTypes() {
        return preferredContentTypes;
    }

    public void setPreferredContentTypes(String preferredContentTypes) {
        this.preferredContentTypes = preferredContentTypes;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Timestamp getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Timestamp updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }
}