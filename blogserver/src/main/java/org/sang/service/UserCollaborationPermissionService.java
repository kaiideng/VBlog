package org.sang.service;

import org.sang.bean.UserCollaborationPermission;
import org.sang.mapper.UserCollaborationPermissionMapper;
import org.sang.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

/**
 * 用户协作权限服务
 */
@Service
@Transactional
public class UserCollaborationPermissionService {
    
    @Autowired
    private UserCollaborationPermissionMapper userCollaborationPermissionMapper;
    
    /**
     * 创建新的权限记录
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @param permissionType 权限类型
     * @return 创建的权限对象
     */
    public UserCollaborationPermission createPermission(Long userId, Long sessionId, String permissionType) {
        UserCollaborationPermission permission = new UserCollaborationPermission();
        permission.setUserId(userId);
        permission.setSessionId(sessionId);
        permission.setPermissionType(permissionType);
        permission.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        
        userCollaborationPermissionMapper.createPermission(permission);
        return permission;
    }
    
    /**
     * 根据ID获取权限
     * @param id 权限ID
     * @return 权限对象
     */
    public UserCollaborationPermission getPermissionById(Long id) {
        return userCollaborationPermissionMapper.getPermissionById(id);
    }
    
    /**
     * 根据用户ID获取所有权限
     * @param userId 用户ID
     * @return 权限列表
     */
    public List<UserCollaborationPermission> getPermissionsByUserId(Long userId) {
        return userCollaborationPermissionMapper.getPermissionsByUserId(userId);
    }
    
    /**
     * 根据会话ID获取所有权限
     * @param sessionId 会话ID
     * @return 权限列表
     */
    public List<UserCollaborationPermission> getPermissionsBySessionId(Long sessionId) {
        return userCollaborationPermissionMapper.getPermissionsBySessionId(sessionId);
    }
    
    /**
     * 根据用户ID和会话ID获取特定权限
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @return 权限对象
     */
    public UserCollaborationPermission getPermissionByUserIdAndSessionId(Long userId, Long sessionId) {
        return userCollaborationPermissionMapper.getPermissionByUserIdAndSessionId(userId, sessionId);
    }
    
    /**
     * 更新权限类型
     * @param id 权限ID
     * @param permissionType 新的权限类型
     * @return 更新结果
     */
    public int updatePermissionType(Long id, String permissionType) {
        return userCollaborationPermissionMapper.updatePermissionType(id, permissionType);
    }
    
    /**
     * 删除权限
     * @param id 权限ID
     * @return 删除结果
     */
    public int deletePermissionById(Long id) {
        return userCollaborationPermissionMapper.deletePermissionById(id);
    }
    
    /**
     * 删除会话的所有权限
     * @param sessionId 会话ID
     * @return 删除结果
     */
    public int deletePermissionsBySessionId(Long sessionId) {
        return userCollaborationPermissionMapper.deletePermissionsBySessionId(sessionId);
    }
    
    /**
     * 删除用户的所有权限
     * @param userId 用户ID
     * @return 删除结果
     */
    public int deletePermissionsByUserId(Long userId) {
        return userCollaborationPermissionMapper.deletePermissionsByUserId(userId);
    }
    
    /**
     * 检查用户是否有会话的访问权限
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @return 是否有访问权限
     */
    public boolean checkPermission(Long userId, Long sessionId) {
        UserCollaborationPermission permission = getPermissionByUserIdAndSessionId(userId, sessionId);
        return permission != null && ("editor".equals(permission.getPermissionType()) || "viewer".equals(permission.getPermissionType()));
    }
    
    /**
     * 检查用户是否有会话的编辑权限
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @return 是否有编辑权限
     */
    public boolean checkEditPermission(Long userId, Long sessionId) {
        UserCollaborationPermission permission = getPermissionByUserIdAndSessionId(userId, sessionId);
        return permission != null && "editor".equals(permission.getPermissionType());
    }
}