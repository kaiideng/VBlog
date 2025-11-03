package org.sang.service;

import org.sang.bean.Article;
import org.sang.bean.ContentDataDaily;
import org.sang.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 数据聚合服务类
 * 用于定时汇总文章互动数据和用户行为数据
 */
@Service
public class DataAggregationService {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private ContentDataDailyService contentDataDailyService;

    /**
     * 每天凌晨1点执行文章数据汇总
     */
    @Scheduled(cron = "0 0 1 * * ?")
    public void aggregateArticleDataDaily() {
        // 获取昨天的日期
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        Date yesterday = calendar.getTime();

        // 获取所有已发布的文章
        List<Article> articles = articleMapper.getArticleByState(1, 0, Integer.MAX_VALUE, null, null);

        if (articles != null && !articles.isEmpty()) {
            for (Article article : articles) {
                // 创建文章日度数据记录
                ContentDataDaily contentDataDaily = new ContentDataDaily();
                contentDataDaily.setArticleId(article.getId());
                contentDataDaily.setUserId(article.getUid());
                contentDataDaily.setDataDate(new Timestamp(yesterday.getTime()));
                contentDataDaily.setPageView(article.getPageView());
                // 注意：目前Article实体类中没有点赞、评论、分享等字段，需要根据实际数据库结构补充
                contentDataDaily.setLikeCount(0); // 待补充
                contentDataDaily.setCommentCount(0); // 待补充
                contentDataDaily.setShareCount(0); // 待补充
                contentDataDaily.setSourceChannels("{}"); // 待补充，格式为JSON字符串

                // 保存或更新文章日度数据
                contentDataDailyService.saveOrUpdateContentDataDaily(contentDataDaily);
            }
        }
    }
}