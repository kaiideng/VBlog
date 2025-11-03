package org.sang.service;

import org.sang.bean.ContentDataDaily;
import org.sang.mapper.ContentDataDailyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

/**
 * 文章日度数据服务类
 */
@Service
public class ContentDataDailyService {
    @Autowired
    private ContentDataDailyMapper contentDataDailyMapper;

    /**
     * 保存或更新文章日度数据
     * @param contentDataDaily 文章日度数据对象
     * @return 处理结果
     */
    public boolean saveOrUpdateContentDataDaily(ContentDataDaily contentDataDaily) {
        if (contentDataDaily == null || contentDataDaily.getArticleId() == null || contentDataDaily.getDataDate() == null) {
            return false;
        }

        ContentDataDaily existingData = contentDataDailyMapper.getContentDataDailyByArticleIdAndDate(
                contentDataDaily.getArticleId(), contentDataDaily.getDataDate());

        if (existingData != null) {
            // 更新现有数据
            existingData.setPageView(contentDataDaily.getPageView());
            existingData.setLikeCount(contentDataDaily.getLikeCount());
            existingData.setCommentCount(contentDataDaily.getCommentCount());
            existingData.setShareCount(contentDataDaily.getShareCount());
            existingData.setSourceChannels(contentDataDaily.getSourceChannels());
            return contentDataDailyMapper.updateContentDataDaily(existingData) > 0;
        } else {
            // 创建新数据
            contentDataDaily.setCreateTime(new Timestamp(System.currentTimeMillis()));
            return contentDataDailyMapper.insertContentDataDaily(contentDataDaily) > 0;
        }
    }

    /**
     * 根据文章ID和日期查询文章日度数据
     * @param articleId 文章ID
     * @param dataDate 数据日期
     * @return 文章日度数据
     */
    public ContentDataDaily getContentDataDailyByArticleIdAndDate(Long articleId, Date dataDate) {
        if (articleId == null || dataDate == null) {
            return null;
        }
        return contentDataDailyMapper.getContentDataDailyByArticleIdAndDate(articleId, dataDate);
    }

    /**
     * 根据文章ID查询指定时间范围内的文章日度数据
     * @param articleId 文章ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 文章日度数据列表
     */
    public List<ContentDataDaily> getContentDataDailyByArticleIdAndDateRange(Long articleId, Date startDate, Date endDate) {
        if (articleId == null || startDate == null || endDate == null) {
            return null;
        }
        return contentDataDailyMapper.getContentDataDailyByArticleIdAndDateRange(articleId, startDate, endDate);
    }

    /**
     * 根据用户ID查询指定时间范围内的文章日度数据
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 文章日度数据列表
     */
    public List<ContentDataDaily> getContentDataDailyByUserIdAndDateRange(Long userId, Date startDate, Date endDate) {
        if (userId == null || startDate == null || endDate == null) {
            return null;
        }
        return contentDataDailyMapper.getContentDataDailyByUserIdAndDateRange(userId, startDate, endDate);
    }

    /**
     * 统计指定日期的总阅读量、点赞量、评论量、分享量
     * @param dataDate 数据日期
     * @return 统计结果
     */
    public ContentDataDaily getTotalContentDataByDate(Date dataDate) {
        if (dataDate == null) {
            return null;
        }
        return contentDataDailyMapper.getTotalContentDataByDate(dataDate);
    }

    /**
     * 统计指定时间范围内的总阅读量、点赞量、评论量、分享量
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果
     */
    public List<ContentDataDaily> getTotalContentDataByDateRange(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return null;
        }
        return contentDataDailyMapper.getTotalContentDataByDateRange(startDate, endDate);
    }
}