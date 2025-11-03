package org.sang.service;

import org.sang.bean.ContentVersion;
import org.sang.bean.User;
import org.sang.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SubscribeMapping;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 协作WebSocket消息处理类
 */
@Controller
public class CollaborationWebSocketHandler {
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    @Autowired
    private ContentVersionService contentVersionService;
    
    @Autowired
    private UserCollaborationPermissionService permissionService;
    
    // 存储当前在线用户的会话信息
    private static final Map<String, Map<Long, User>> onlineUsers = new ConcurrentHashMap<>();
    
    /**
     * 用户加入协作会话
     * @param sessionId 会话ID
     * @return 加入结果
     */
    @MessageMapping("/collaboration.join")
    @SendTo("/topic/collaboration.{sessionId}.users")
    public Map<String, Object> joinSession(@Payload Map<String, Object> payload) {
        Long sessionId = Long.valueOf(payload.get("sessionId").toString());
        User currentUser = Util.getCurrentUser();
        
        // 检查用户是否有访问权限
        if (!permissionService.checkPermission(currentUser.getId(), sessionId)) {
            throw new RuntimeException("您没有访问该协作会话的权限");
        }
        
        // 将用户添加到在线用户列表
        onlineUsers.computeIfAbsent(sessionId.toString(), k -> new ConcurrentHashMap<>())
                .put(currentUser.getId(), currentUser);
        
        // 发送用户加入消息
        Map<String, Object> response = new HashMap<>();
        response.put("type", "userJoined");
        response.put("user", currentUser);
        response.put("onlineUsers", onlineUsers.get(sessionId.toString()));
        
        return response;
    }
    
    /**
     * 用户离开协作会话
     * @param sessionId 会话ID
     * @return 离开结果
     */
    @MessageMapping("/collaboration.leave")
    @SendTo("/topic/collaboration.{sessionId}.users")
    public Map<String, Object> leaveSession(@Payload Map<String, Object> payload) {
        Long sessionId = Long.valueOf(payload.get("sessionId").toString());
        User currentUser = Util.getCurrentUser();
        
        // 将用户从在线用户列表中移除
        Map<Long, User> users = onlineUsers.get(sessionId.toString());
        if (users != null) {
            users.remove(currentUser.getId());
            if (users.isEmpty()) {
                onlineUsers.remove(sessionId.toString());
            }
        }
        
        // 发送用户离开消息
        Map<String, Object> response = new HashMap<>();
        response.put("type", "userLeft");
        response.put("userId", currentUser.getId());
        response.put("onlineUsers", users);
        
        return response;
    }
    
    /**
     * 处理用户编辑内容
     * @param payload 编辑内容
     */
    @MessageMapping("/collaboration.edit")
    @Transactional
    public void handleEdit(@Payload Map<String, Object> payload) {
        Long sessionId = Long.valueOf(payload.get("sessionId").toString());
        Long articleId = Long.valueOf(payload.get("articleId").toString());
        String content = payload.get("content").toString();
        String comment = payload.getOrDefault("comment", "自动保存").toString();
        User currentUser = Util.getCurrentUser();
        
        // 检查用户是否有编辑权限
        if (!permissionService.checkEditPermission(currentUser.getId(), sessionId)) {
            throw new RuntimeException("您没有编辑该协作会话的权限");
        }
        
        // 创建新的内容版本
        ContentVersion version = contentVersionService.createVersion(articleId, content, comment);
        
        // 发送内容更新消息给其他用户
        Map<String, Object> response = new HashMap<>();
        response.put("type", "contentUpdated");
        response.put("content", content);
        response.put("version", version);
        response.put("userId", currentUser.getId());
        response.put("timestamp", new Timestamp(System.currentTimeMillis()));
        
        messagingTemplate.convertAndSend("/topic/collaboration." + sessionId + ".content", response);
    }
    
    /**
     * 处理用户光标位置变化
     * @param payload 光标位置信息
     */
    @MessageMapping("/collaboration.cursor")
    public void handleCursorPosition(@Payload Map<String, Object> payload) {
        Long sessionId = Long.valueOf(payload.get("sessionId").toString());
        User currentUser = Util.getCurrentUser();
        
        // 检查用户是否有访问权限
        if (!permissionService.checkPermission(currentUser.getId(), sessionId)) {
            throw new RuntimeException("您没有访问该协作会话的权限");
        }
        
        // 发送光标位置更新消息给其他用户
        Map<String, Object> response = new HashMap<>();
        response.put("type", "cursorPositionChanged");
        response.put("userId", currentUser.getId());
        response.put("cursorPosition", payload.get("cursorPosition"));
        response.put("selection", payload.get("selection"));
        
        messagingTemplate.convertAndSend("/topic/collaboration." + sessionId + ".cursor", response);
    }
    
    /**
     * 处理内容冲突
     * @param payload 冲突信息
     */
    @MessageMapping("/collaboration.conflict")
    public void handleConflict(@Payload Map<String, Object> payload) {
        Long sessionId = Long.valueOf(payload.get("sessionId").toString());
        User currentUser = Util.getCurrentUser();
        
        // 发送冲突消息给所有用户
        Map<String, Object> response = new HashMap<>();
        response.put("type", "contentConflict");
        response.put("conflictId", payload.get("conflictId"));
        response.put("currentContent", payload.get("currentContent"));
        response.put("conflictingContent", payload.get("conflictingContent"));
        response.put("userId", currentUser.getId());
        
        messagingTemplate.convertAndSend("/topic/collaboration." + sessionId + ".conflict", response);
    }
    
    /**
     * 订阅会话用户列表
     * @param sessionId 会话ID
     * @return 当前在线用户列表
     */
    @SubscribeMapping("/topic/collaboration.{sessionId}.users")
    public Map<String, Object> subscribeUsers(Long sessionId) {
        Map<String, Object> response = new HashMap<>();
        response.put("type", "initialUsers");
        response.put("onlineUsers", onlineUsers.getOrDefault(sessionId.toString(), new ConcurrentHashMap<>()));
        return response;
    }
    
    /**
     * 获取当前在线用户数
     * @param sessionId 会话ID
     * @return 在线用户数
     */
    public int getOnlineUserCount(Long sessionId) {
        Map<Long, User> users = onlineUsers.get(sessionId.toString());
        return users != null ? users.size() : 0;
    }
}