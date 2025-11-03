package org.sang.service;

import org.sang.bean.ContentRecommendationLog;
import org.sang.mapper.ContentRecommendationLogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 内容推荐日志服务接口及实现
 */
@Service
@Transactional
public class ContentRecommendationLogService {
    @Autowired
    private ContentRecommendationLogMapper contentRecommendationLogMapper;

    /**
     * 保存内容推荐日志
     * @param contentRecommendationLog 内容推荐日志实体
     * @return 保存成功的记录数
     */
    public int saveContentRecommendationLog(ContentRecommendationLog contentRecommendationLog) {
        return contentRecommendationLogMapper.insert(contentRecommendationLog);
    }

    /**
     * 根据ID删除内容推荐日志
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    public int deleteContentRecommendationLogById(Long id) {
        return contentRecommendationLogMapper.deleteById(id);
    }

    /**
     * 更新内容推荐日志
     * @param contentRecommendationLog 内容推荐日志实体
     * @return 更新成功的记录数
     */
    public int updateContentRecommendationLog(ContentRecommendationLog contentRecommendationLog) {
        return contentRecommendationLogMapper.update(contentRecommendationLog);
    }

    /**
     * 根据ID获取内容推荐日志
     * @param id 记录ID
     * @return 内容推荐日志实体
     */
    public ContentRecommendationLog getContentRecommendationLogById(Long id) {
        return contentRecommendationLogMapper.selectById(id);
    }

    /**
     * 根据用户ID获取内容推荐日志
     * @param userId 用户ID
     * @return 内容推荐日志实体列表
     */
    public List<ContentRecommendationLog> getContentRecommendationLogByUserId(Long userId) {
        return contentRecommendationLogMapper.selectByUserId(userId);
    }

    /**
     * 根据内容ID获取内容推荐日志
     * @param contentId 内容ID
     * @return 内容推荐日志实体列表
     */
    public List<ContentRecommendationLog> getContentRecommendationLogByContentId(Long contentId) {
        return contentRecommendationLogMapper.selectByContentId(contentId);
    }

    /**
     * 根据推荐类型获取内容推荐日志
     * @param recommendationType 推荐类型
     * @return 内容推荐日志实体列表
     */
    public List<ContentRecommendationLog> getContentRecommendationLogByRecommendationType(String recommendationType) {
        return contentRecommendationLogMapper.selectByRecommendationType(recommendationType);
    }

    /**
     * 获取所有内容推荐日志
     * @return 内容推荐日志实体列表
     */
    public List<ContentRecommendationLog> getAllContentRecommendationLog() {
        return contentRecommendationLogMapper.selectAll();
    }
}
