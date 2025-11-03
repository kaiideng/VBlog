package org.sang.service;

import org.sang.bean.UserBehaviorFunnel;
import org.sang.mapper.UserBehaviorFunnelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

/**
 * 用户行为漏斗服务类
 */
@Service
public class UserBehaviorFunnelService {
    @Autowired
    private UserBehaviorFunnelMapper userBehaviorFunnelMapper;

    /**
     * 保存用户行为漏斗数据
     * @param userBehaviorFunnel 用户行为漏斗数据对象
     * @return 处理结果
     */
    public boolean saveUserBehaviorFunnel(UserBehaviorFunnel userBehaviorFunnel) {
        if (userBehaviorFunnel == null) {
            return false;
        }
        userBehaviorFunnel.setBehaviorTime(new Timestamp(System.currentTimeMillis()));
        return userBehaviorFunnelMapper.insertUserBehaviorFunnel(userBehaviorFunnel) > 0;
    }

    /**
     * 根据用户ID查询指定时间范围内的用户行为漏斗数据
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据列表
     */
    public List<UserBehaviorFunnel> getUserBehaviorFunnelByUserIdAndDateRange(Long userId, Date startDate, Date endDate) {
        if (userId == null || startDate == null || endDate == null) {
            return null;
        }
        return userBehaviorFunnelMapper.getUserBehaviorFunnelByUserIdAndDateRange(userId, startDate, endDate);
    }

    /**
     * 根据行为类型查询指定时间范围内的用户行为漏斗数据
     * @param behaviorType 行为类型
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据列表
     */
    public List<UserBehaviorFunnel> getUserBehaviorFunnelByTypeAndDateRange(String behaviorType, Date startDate, Date endDate) {
        if (behaviorType == null || startDate == null || endDate == null) {
            return null;
        }
        return userBehaviorFunnelMapper.getUserBehaviorFunnelByTypeAndDateRange(behaviorType, startDate, endDate);
    }

    /**
     * 统计指定时间范围内的用户行为漏斗数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据统计结果
     */
    public List<UserBehaviorFunnel> getFunnelStatisticsByDateRange(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return null;
        }
        return userBehaviorFunnelMapper.getFunnelStatisticsByDateRange(startDate, endDate);
    }

    /**
     * 统计指定页面的用户平均停留时长
     * @param page 页面名称
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 平均停留时长（毫秒）
     */
    public Long getAverageStayDurationByPage(String page, Date startDate, Date endDate) {
        if (page == null || startDate == null || endDate == null) {
            return null;
        }
        return userBehaviorFunnelMapper.getAverageStayDurationByPage(page, startDate, endDate);
    }
}