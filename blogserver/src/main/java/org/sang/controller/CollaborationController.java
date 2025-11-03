package org.sang.controller;

import org.sang.bean.CollaborationSession;
import org.sang.bean.ContentVersion;
import org.sang.bean.RespBean;
import org.sang.bean.UserCollaborationPermission;
import org.sang.service.CollaborationSessionService;
import org.sang.service.ContentVersionService;
import org.sang.service.UserCollaborationPermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 协作服务Controller
 */
@RestController
@RequestMapping("/collaboration")
public class CollaborationController {
    
    @Autowired
    private CollaborationSessionService collaborationSessionService;
    
    @Autowired
    private ContentVersionService contentVersionService;
    
    @Autowired
    private UserCollaborationPermissionService permissionService;
    
    /**
     * 创建新的协作会话
     * @param articleId 文章ID
     * @return 创建的会话信息
     */
    @RequestMapping(value = "/session", method = RequestMethod.POST)
    public RespBean createSession(@RequestParam Long articleId) {
        try {
            CollaborationSession session = collaborationSessionService.createSession(articleId);
            // 为创建者添加编辑权限
            permissionService.createPermission(session.getCreatorId(), session.getId(), "editor");
            return new RespBean("success", "会话创建成功", session);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "会话创建失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据ID获取会话信息
     * @param id 会话ID
     * @return 会话信息
     */
    @RequestMapping(value = "/session/{id}", method = RequestMethod.GET)
    public RespBean getSessionById(@PathVariable Long id) {
        try {
            CollaborationSession session = collaborationSessionService.getSessionById(id);
            if (session == null) {
                return new RespBean("error", "会话不存在");
            }
            return new RespBean("success", "获取会话成功", session);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取会话失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据文章ID获取会话列表
     * @param articleId 文章ID
     * @return 会话列表
     */
    @RequestMapping(value = "/sessions/{articleId}", method = RequestMethod.GET)
    public RespBean getSessionsByArticleId(@PathVariable Long articleId) {
        try {
            List<CollaborationSession> sessions = collaborationSessionService.getSessionsByArticleId(articleId);
            return new RespBean("success", "获取会话列表成功", sessions);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取会话列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取当前用户的会话列表
     * @return 会话列表
     */
    @RequestMapping(value = "/sessions", method = RequestMethod.GET)
    public RespBean getCurrentUserSessions() {
        try {
            List<CollaborationSession> sessions = collaborationSessionService.getCurrentUserSessions();
            return new RespBean("success", "获取会话列表成功", sessions);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取会话列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 关闭会话
     * @param id 会话ID
     * @return 关闭结果
     */
    @RequestMapping(value = "/session/{id}", method = RequestMethod.DELETE)
    public RespBean closeSession(@PathVariable Long id) {
        try {
            int result = collaborationSessionService.closeSession(id);
            if (result == 1) {
                return new RespBean("success", "会话关闭成功");
            } else {
                return new RespBean("error", "会话关闭失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "会话关闭失败: " + e.getMessage());
        }
    }
    
    /**
     * 添加用户到会话
     * @param payload 用户和会话信息
     * @return 添加结果
     */
    @RequestMapping(value = "/permission", method = RequestMethod.POST)
    public RespBean addUserToSession(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = Long.valueOf(payload.get("userId").toString());
            Long sessionId = Long.valueOf(payload.get("sessionId").toString());
            String permissionType = payload.get("permissionType").toString();
            
            UserCollaborationPermission permission = permissionService.getPermissionByUserIdAndSessionId(userId, sessionId);
            if (permission != null) {
                return new RespBean("error", "用户已经在会话中");
            }
            
            permissionService.createPermission(userId, sessionId, permissionType);
            return new RespBean("success", "用户添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "用户添加失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取会话的权限列表
     * @param sessionId 会话ID
     * @return 权限列表
     */
    @RequestMapping(value = "/permissions/{sessionId}", method = RequestMethod.GET)
    public RespBean getPermissionsBySessionId(@PathVariable Long sessionId) {
        try {
            List<UserCollaborationPermission> permissions = permissionService.getPermissionsBySessionId(sessionId);
            return new RespBean("success", "获取权限列表成功", permissions);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取权限列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 更新用户权限
     * @param id 权限ID
     * @param permissionType 新的权限类型
     * @return 更新结果
     */
    @RequestMapping(value = "/permission/{id}", method = RequestMethod.PUT)
    public RespBean updatePermission(@PathVariable Long id, @RequestParam String permissionType) {
        try {
            int result = permissionService.updatePermissionType(id, permissionType);
            if (result == 1) {
                return new RespBean("success", "权限更新成功");
            } else {
                return new RespBean("error", "权限更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "权限更新失败: " + e.getMessage());
        }
    }
    
    /**
     * 从会话中移除用户
     * @param id 权限ID
     * @return 移除结果
     */
    @RequestMapping(value = "/permission/{id}", method = RequestMethod.DELETE)
    public RespBean removeUserFromSession(@PathVariable Long id) {
        try {
            int result = permissionService.deletePermissionById(id);
            if (result == 1) {
                return new RespBean("success", "用户移除成功");
            } else {
                return new RespBean("error", "用户移除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "用户移除失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取文章的版本历史
     * @param articleId 文章ID
     * @return 版本列表
     */
    @RequestMapping(value = "/versions/{articleId}", method = RequestMethod.GET)
    public RespBean getVersionsByArticleId(@PathVariable Long articleId) {
        try {
            List<ContentVersion> versions = contentVersionService.getVersionsByArticleId(articleId);
            return new RespBean("success", "获取版本历史成功", versions);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取版本历史失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据ID获取特定版本
     * @param id 版本ID
     * @return 版本信息
     */
    @RequestMapping(value = "/version/{id}", method = RequestMethod.GET)
    public RespBean getVersionById(@PathVariable Long id) {
        try {
            ContentVersion version = contentVersionService.getVersionById(id);
            if (version == null) {
                return new RespBean("error", "版本不存在");
            }
            return new RespBean("success", "获取版本成功", version);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取版本失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取文章的最新版本
     * @param articleId 文章ID
     * @return 最新版本信息
     */
    @RequestMapping(value = "/version/latest/{articleId}", method = RequestMethod.GET)
    public RespBean getLatestVersionByArticleId(@PathVariable Long articleId) {
        try {
            ContentVersion version = contentVersionService.getLatestVersionByArticleId(articleId);
            if (version == null) {
                return new RespBean("error", "没有找到版本");
            }
            return new RespBean("success", "获取最新版本成功", version);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespBean("error", "获取最新版本失败: " + e.getMessage());
        }
    }
}