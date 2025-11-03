package org.sang.service;

import org.sang.bean.CollaborationSession;
import org.sang.mapper.CollaborationSessionMapper;
import org.sang.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

/**
 * 协作会话服务
 */
@Service
@Transactional
public class CollaborationSessionService {
    
    @Autowired
    private CollaborationSessionMapper collaborationSessionMapper;
    
    /**
     * 创建新的协作会话
     * @param articleId 文章ID
     * @return 创建的会话对象
     */
    public CollaborationSession createSession(Long articleId) {
        CollaborationSession session = new CollaborationSession();
        session.setArticleId(articleId);
        session.setCreatorId(Util.getCurrentUser().getId());
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        session.setCreatedAt(timestamp);
        session.setUpdatedAt(timestamp);
        session.setStatus("active");
        
        collaborationSessionMapper.createSession(session);
        return session;
    }
    
    /**
     * 更新协作会话
     * @param session 会话对象
     * @return 更新结果
     */
    public int updateSession(CollaborationSession session) {
        session.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
        return collaborationSessionMapper.updateSession(session);
    }
    
    /**
     * 根据ID获取会话
     * @param id 会话ID
     * @return 会话对象
     */
    public CollaborationSession getSessionById(Long id) {
        return collaborationSessionMapper.getSessionById(id);
    }
    
    /**
     * 根据文章ID获取会话
     * @param articleId 文章ID
     * @return 会话列表
     */
    public List<CollaborationSession> getSessionsByArticleId(Long articleId) {
        return collaborationSessionMapper.getSessionsByArticleId(articleId);
    }
    
    /**
     * 获取当前用户创建的会话
     * @return 会话列表
     */
    public List<CollaborationSession> getCurrentUserSessions() {
        Long userId = Util.getCurrentUser().getId();
        return collaborationSessionMapper.getSessionsByCreatorId(userId);
    }
    
    /**
     * 根据状态获取会话
     * @param status 状态
     * @return 会话列表
     */
    public List<CollaborationSession> getSessionsByStatus(String status) {
        return collaborationSessionMapper.getSessionsByStatus(status);
    }
    
    /**
     * 删除会话
     * @param id 会话ID
     * @return 删除结果
     */
    public int deleteSessionById(Long id) {
        return collaborationSessionMapper.deleteSessionById(id);
    }
    
    /**
     * 更新会话状态
     * @param id 会话ID
     * @param status 新状态
     * @return 更新结果
     */
    public int updateSessionStatus(Long id, String status) {
        return collaborationSessionMapper.updateSessionStatus(id, status);
    }
    
    /**
     * 关闭会话
     * @param id 会话ID
     * @return 关闭结果
     */
    public int closeSession(Long id) {
        return updateSessionStatus(id, "closed");
    }
}