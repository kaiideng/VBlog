package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.UserCollaborationPermission;

import java.util.List;

/**
 * 用户协作权限Mapper
 */
@Mapper
public interface UserCollaborationPermissionMapper {
    /**
     * 创建新的权限记录
     * @param permission 权限对象
     * @return 受影响的行数
     */
    int createPermission(UserCollaborationPermission permission);
    
    /**
     * 根据ID获取权限记录
     * @param id 权限ID
     * @return 权限对象
     */
    UserCollaborationPermission getPermissionById(Long id);
    
    /**
     * 根据用户ID获取权限记录
     * @param userId 用户ID
     * @return 权限对象列表
     */
    List<UserCollaborationPermission> getPermissionsByUserId(Long userId);
    
    /**
     * 根据会话ID获取权限记录
     * @param sessionId 会话ID
     * @return 权限对象列表
     */
    List<UserCollaborationPermission> getPermissionsBySessionId(Long sessionId);
    
    /**
     * 根据用户ID和会话ID获取特定权限记录
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @return 权限对象
     */
    UserCollaborationPermission getPermissionByUserIdAndSessionId(@Param("userId") Long userId, @Param("sessionId") Long sessionId);
    
    /**
     * 更新权限类型
     * @param id 权限ID
     * @param permissionType 新的权限类型
     * @return 受影响的行数
     */
    int updatePermissionType(@Param("id") Long id, @Param("permissionType") String permissionType);
    
    /**
     * 删除权限记录
     * @param id 权限ID
     * @return 受影响的行数
     */
    int deletePermissionById(Long id);
    
    /**
     * 删除会话的所有权限记录
     * @param sessionId 会话ID
     * @return 受影响的行数
     */
    int deletePermissionsBySessionId(Long sessionId);
    
    /**
     * 删除用户的所有权限记录
     * @param userId 用户ID
     * @return 受影响的行数
     */
    int deletePermissionsByUserId(Long userId);
}