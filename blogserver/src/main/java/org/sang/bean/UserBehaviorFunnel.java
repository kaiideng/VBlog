package org.sang.bean;

import java.sql.Timestamp;

/**
 * 用户行为漏斗实体类
 * 记录用户行为数据，包括关注流转、停留时长等
 */
public class UserBehaviorFunnel {
    private Long id;
    private Long userId;
    private String behaviorType;
    private String fromPage;
    private String toPage;
    private Long stayDuration;
    private Timestamp behaviorTime;
    private String ipAddress;
    private String userAgent;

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

    public String getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(String behaviorType) {
        this.behaviorType = behaviorType;
    }

    public String getFromPage() {
        return fromPage;
    }

    public void setFromPage(String fromPage) {
        this.fromPage = fromPage;
    }

    public String getToPage() {
        return toPage;
    }

    public void setToPage(String toPage) {
        this.toPage = toPage;
    }

    public Long getStayDuration() {
        return stayDuration;
    }

    public void setStayDuration(Long stayDuration) {
        this.stayDuration = stayDuration;
    }

    public Timestamp getBehaviorTime() {
        return behaviorTime;
    }

    public void setBehaviorTime(Timestamp behaviorTime) {
        this.behaviorTime = behaviorTime;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
}