package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.ContentDataDaily;

import java.util.Date;
import java.util.List;

/**
 * 文章日度数据Mapper接口
 */
@Mapper
public interface ContentDataDailyMapper {
    /**
     * 插入文章日度数据
     * @param contentDataDaily 文章日度数据对象
     * @return 插入结果
     */
    int insertContentDataDaily(ContentDataDaily contentDataDaily);

    /**
     * 根据文章ID和日期查询文章日度数据
     * @param articleId 文章ID
     * @param dataDate 数据日期
     * @return 文章日度数据
     */
    ContentDataDaily getContentDataDailyByArticleIdAndDate(@Param("articleId") Long articleId, @Param("dataDate") Date dataDate);

    /**
     * 根据文章ID查询指定时间范围内的文章日度数据
     * @param articleId 文章ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 文章日度数据列表
     */
    List<ContentDataDaily> getContentDataDailyByArticleIdAndDateRange(@Param("articleId") Long articleId, @Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 根据用户ID查询指定时间范围内的文章日度数据
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 文章日度数据列表
     */
    List<ContentDataDaily> getContentDataDailyByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 更新文章日度数据
     * @param contentDataDaily 文章日度数据对象
     * @return 更新结果
     */
    int updateContentDataDaily(ContentDataDaily contentDataDaily);

    /**
     * 统计指定日期的总阅读量、点赞量、评论量、分享量
     * @param dataDate 数据日期
     * @return 统计结果
     */
    ContentDataDaily getTotalContentDataByDate(@Param("dataDate") Date dataDate);

    /**
     * 统计指定时间范围内的总阅读量、点赞量、评论量、分享量
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果
     */
    ContentDataDaily getTotalContentDataByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}