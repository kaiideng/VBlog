package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.UserBehaviorFunnel;

import java.util.Date;
import java.util.List;

/**
 * 用户行为漏斗Mapper接口
 */
@Mapper
public interface UserBehaviorFunnelMapper {
    /**
     * 插入用户行为漏斗数据
     * @param userBehaviorFunnel 用户行为漏斗数据对象
     * @return 插入结果
     */
    int insertUserBehaviorFunnel(UserBehaviorFunnel userBehaviorFunnel);

    /**
     * 根据用户ID查询指定时间范围内的用户行为漏斗数据
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据列表
     */
    List<UserBehaviorFunnel> getUserBehaviorFunnelByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 根据行为类型查询指定时间范围内的用户行为漏斗数据
     * @param behaviorType 行为类型
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据列表
     */
    List<UserBehaviorFunnel> getUserBehaviorFunnelByTypeAndDateRange(@Param("behaviorType") String behaviorType, @Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 统计指定时间范围内的用户行为漏斗数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户行为漏斗数据统计结果
     */
    List<UserBehaviorFunnel> getFunnelStatisticsByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 统计指定页面的用户停留时长
     * @param page 页面名称
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 停留时长统计结果
     */
    Long getAverageStayDurationByPage(@Param("page") String page, @Param("startDate") Date startDate, @Param("endDate") Date endDate);
}
