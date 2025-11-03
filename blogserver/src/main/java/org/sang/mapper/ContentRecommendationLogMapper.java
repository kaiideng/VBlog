package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.ContentRecommendationLog;

import java.util.List;

/**
 * 内容推荐日志Mapper接口
 */
@Mapper
public interface ContentRecommendationLogMapper {
    /**
     * 插入内容推荐日志记录
     * @param contentRecommendationLog 内容推荐日志实体
     * @return 插入成功的记录数
     */
    int insert(ContentRecommendationLog contentRecommendationLog);

    /**
     * 根据ID删除内容推荐日志记录
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    int deleteById(Long id);

    /**
     * 更新内容推荐日志记录
     * @param contentRecommendationLog 内容推荐日志实体
     * @return 更新成功的记录数
     */
    int update(ContentRecommendationLog contentRecommendationLog);

    /**
     * 根据ID查询内容推荐日志记录
     * @param id 记录ID
     * @return 内容推荐日志实体
     */
    ContentRecommendationLog selectById(Long id);

    /**
     * 根据用户ID查询内容推荐日志记录
     * @param userId 用户ID
     * @return 内容推荐日志实体列表
     */
    List<ContentRecommendationLog> selectByUserId(Long userId);

    /**
     * 根据内容ID查询内容推荐日志记录
     * @param contentId 内容ID
     * @return 内容推荐日志实体列表
     */
    List<ContentRecommendationLog> selectByContentId(Long contentId);

    /**
     * 根据推荐类型查询内容推荐日志记录
     * @param recommendationType 推荐类型
     * @return 内容推荐日志实体列表
     */
    List<ContentRecommendationLog> selectByRecommendationType(String recommendationType);

    /**
     * 查询所有内容推荐日志记录
     * @return 内容推荐日志实体列表
     */
    List<ContentRecommendationLog> selectAll();
}