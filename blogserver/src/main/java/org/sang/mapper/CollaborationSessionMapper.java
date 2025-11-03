package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.CollaborationSession;

import java.util.List;

/**
 * 协作会话Mapper
 */
@Mapper
public interface CollaborationSessionMapper {
    /**
     * 创建新的协作会话
     * @param session 协作会话对象
     * @return 受影响的行数
     */
    int createSession(CollaborationSession session);
    
    /**
     * 更新协作会话
     * @param session 协作会话对象
     * @return 受影响的行数
     */
    int updateSession(CollaborationSession session);
    
    /**
     * 根据ID获取协作会话
     * @param id 会话ID
     * @return 协作会话对象
     */
    CollaborationSession getSessionById(Long id);
    
    /**
     * 根据文章ID获取协作会话
     * @param articleId 文章ID
     * @return 协作会话对象列表
     */
    List<CollaborationSession> getSessionsByArticleId(Long articleId);
    
    /**
     * 根据创建者ID获取协作会话
     * @param creatorId 创建者ID
     * @return 协作会话对象列表
     */
    List<CollaborationSession> getSessionsByCreatorId(Long creatorId);
    
    /**
     * 根据状态获取协作会话
     * @param status 会话状态
     * @return 协作会话对象列表
     */
    List<CollaborationSession> getSessionsByStatus(String status);
    
    /**
     * 删除协作会话
     * @param id 会话ID
     * @return 受影响的行数
     */
    int deleteSessionById(Long id);
    
    /**
     * 更新会话状态
     * @param id 会话ID
     * @param status 新的状态
     * @return 受影响的行数
     */
    int updateSessionStatus(@Param("id") Long id, @Param("status") String status);
}