package org.sang.controller;

import org.sang.bean.ContentDataDaily;
import org.sang.bean.OperationStrategy;
import org.sang.bean.RespBean;
import org.sang.service.ContentDataDailyService;
import org.sang.service.OperationStrategyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

/**
 * 数据统计控制器
 * 提供数据统计相关的API接口
 */
@RestController
@RequestMapping("/data")
public class DataStatisticsController {
    @Autowired
    private ContentDataDailyService contentDataDailyService;
    @Autowired
    private OperationStrategyService operationStrategyService;

    /**
     * 获取指定日期的文章数据统计
     * @param date 日期
     * @return 统计结果
     */
    @GetMapping("/content/daily/{date}")
    public RespBean getContentDataDailyByDate(@PathVariable Date date) {
        ContentDataDaily data = contentDataDailyService.getTotalContentDataByDate(date);
        return RespBean.ok("获取成功", data);
    }

    /**
     * 获取指定时间范围内的文章数据统计
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果列表
     */
    @GetMapping("/content/range")
    public RespBean getContentDataDailyByDateRange(Date startDate, Date endDate) {
        List<ContentDataDaily> dataList = contentDataDailyService.getTotalContentDataByDateRange(startDate, endDate);
        return RespBean.ok("获取成功", dataList);
    }

    /**
     * 获取指定文章的日度数据统计
     * @param articleId 文章ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果列表
     */
    @GetMapping("/content/article/{articleId}")
    public RespBean getContentDataDailyByArticleId(Long articleId, Date startDate, Date endDate) {
        List<ContentDataDaily> dataList = contentDataDailyService.getContentDataDailyByArticleIdAndDateRange(articleId, startDate, endDate);
        return RespBean.ok("获取成功", dataList);
    }

    /**
     * 获取所有运营策略模板
     * @return 运营策略模板列表
     */
    @GetMapping("/operation/strategies")
    public RespBean getAllOperationStrategies() {
        List<OperationStrategy> strategies = operationStrategyService.getAllOperationStrategies();
        return RespBean.ok("获取成功", strategies);
    }

    /**
     * 获取指定类型的运营策略模板
     * @param strategyType 策略类型
     * @return 运营策略模板列表
     */
    @GetMapping("/operation/strategies/{type}")
    public RespBean getOperationStrategiesByType(@PathVariable String strategyType) {
        List<OperationStrategy> strategies = operationStrategyService.getOperationStrategiesByType(strategyType);
        return RespBean.ok("获取成功", strategies);
    }

    /**
     * 获取数据洞察报告
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 数据洞察报告
     */
    @GetMapping("/insights")
    public RespBean getDataInsights(Date startDate, Date endDate) {
        // 这里可以根据需求生成更复杂的数据洞察报告
        // 目前仅返回基础的统计数据
        List<ContentDataDaily> contentDataList = contentDataDailyService.getTotalContentDataByDateRange(startDate, endDate);
        return RespBean.ok("获取成功", contentDataList);
    }
}