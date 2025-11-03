package org.sang.bean;

import java.sql.Timestamp;

/**
 * 协作权限控制
 */
public class UserCollaborationPermission {
    private Long id;
    private Long userId;
    private Long sessionId;
    private String permissionType;
    private Timestamp createdAt;
    
    // 关联的用户对象
    private User user;
    // 关联的协作会话对象
    private CollaborationSession session;
    
    // getter和setter方法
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
    
    public Long getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getPermissionType() {
        return permissionType;
    }
    
    public void setPermissionType(String permissionType) {
        this.permissionType = permissionType;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public CollaborationSession getSession() {
        return session;
    }
    
    public void setSession(CollaborationSession session) {
        this.session = session;
    }
}