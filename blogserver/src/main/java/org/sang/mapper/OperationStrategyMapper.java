package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.OperationStrategy;

import java.util.List;

/**
 * 运营策略模板Mapper接口
 */
@Mapper
public interface OperationStrategyMapper {
    /**
     * 插入运营策略模板
     * @param operationStrategy 运营策略模板对象
     * @return 插入结果
     */
    int insertOperationStrategy(OperationStrategy operationStrategy);

    /**
     * 根据ID查询运营策略模板
     * @param id 运营策略模板ID
     * @return 运营策略模板
     */
    OperationStrategy getOperationStrategyById(@Param("id") Long id);

    /**
     * 根据类型查询运营策略模板
     * @param strategyType 策略类型
     * @return 运营策略模板列表
     */
    List<OperationStrategy> getOperationStrategiesByType(@Param("strategyType") String strategyType);

    /**
     * 查询所有运营策略模板
     * @return 运营策略模板列表
     */
    List<OperationStrategy> getAllOperationStrategies();

    /**
     * 更新运营策略模板
     * @param operationStrategy 运营策略模板对象
     * @return 更新结果
     */
    int updateOperationStrategy(OperationStrategy operationStrategy);

    /**
     * 删除运营策略模板
     * @param id 运营策略模板ID
     * @return 删除结果
     */
    int deleteOperationStrategy(@Param("id") Long id);

    /**
     * 根据状态查询运营策略模板
     * @param status 策略状态
     * @return 运营策略模板列表
     */
    List<OperationStrategy> getOperationStrategiesByStatus(@Param("status") String status);
}