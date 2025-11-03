package org.sang.service;

import org.sang.bean.OperationStrategy;
import org.sang.mapper.OperationStrategyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;

/**
 * 运营策略模板服务类
 */
@Service
public class OperationStrategyService {
    @Autowired
    private OperationStrategyMapper operationStrategyMapper;

    /**
     * 保存运营策略模板
     * @param operationStrategy 运营策略模板对象
     * @return 处理结果
     */
    public boolean saveOperationStrategy(OperationStrategy operationStrategy) {
        if (operationStrategy == null) {
            return false;
        }
        Timestamp currentTime = new Timestamp(System.currentTimeMillis());
        operationStrategy.setCreateTime(currentTime);
        operationStrategy.setUpdateTime(currentTime);
        return operationStrategyMapper.insertOperationStrategy(operationStrategy) > 0;
    }

    /**
     * 根据ID查询运营策略模板
     * @param id 运营策略模板ID
     * @return 运营策略模板
     */
    public OperationStrategy getOperationStrategyById(Long id) {
        if (id == null) {
            return null;
        }
        return operationStrategyMapper.getOperationStrategyById(id);
    }

    /**
     * 根据类型查询运营策略模板
     * @param strategyType 策略类型
     * @return 运营策略模板列表
     */
    public List<OperationStrategy> getOperationStrategiesByType(String strategyType) {
        if (strategyType == null) {
            return null;
        }
        return operationStrategyMapper.getOperationStrategiesByType(strategyType);
    }

    /**
     * 查询所有运营策略模板
     * @return 运营策略模板列表
     */
    public List<OperationStrategy> getAllOperationStrategies() {
        return operationStrategyMapper.getAllOperationStrategies();
    }

    /**
     * 更新运营策略模板
     * @param operationStrategy 运营策略模板对象
     * @return 处理结果
     */
    public boolean updateOperationStrategy(OperationStrategy operationStrategy) {
        if (operationStrategy == null || operationStrategy.getId() == null) {
            return false;
        }
        operationStrategy.setUpdateTime(new Timestamp(System.currentTimeMillis()));
        return operationStrategyMapper.updateOperationStrategy(operationStrategy) > 0;
    }

    /**
     * 删除运营策略模板
     * @param id 运营策略模板ID
     * @return 处理结果
     */
    public boolean deleteOperationStrategy(Long id) {
        if (id == null) {
            return false;
        }
        return operationStrategyMapper.deleteOperationStrategy(id) > 0;
    }

    /**
     * 根据状态查询运营策略模板
     * @param status 策略状态
     * @return 运营策略模板列表
     */
    public List<OperationStrategy> getOperationStrategiesByStatus(String status) {
        if (status == null) {
            return null;
        }
        return operationStrategyMapper.getOperationStrategiesByStatus(status);
    }
}