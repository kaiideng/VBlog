package org.sang.bean;

import java.sql.Timestamp;

/**
 * 运营策略模板实体类
 * 存储运营策略模板，包括策略名称、类型、适用场景和执行规则等
 */
public class OperationStrategy {
    private Long id;
    private String strategyName;
    private String strategyType;
    private String applicableScenario;
    private String executionRules;
    private String targetMetrics;
    private String status;
    private Long creatorId;
    private Timestamp createTime;
    private Timestamp updateTime;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }

    public String getStrategyType() {
        return strategyType;
    }

    public void setStrategyType(String strategyType) {
        this.strategyType = strategyType;
    }

    public String getApplicableScenario() {
        return applicableScenario;
    }

    public void setApplicableScenario(String applicableScenario) {
        this.applicableScenario = applicableScenario;
    }

    public String getExecutionRules() {
        return executionRules;
    }

    public void setExecutionRules(String executionRules) {
        this.executionRules = executionRules;
    }

    public String getTargetMetrics() {
        return targetMetrics;
    }

    public void setTargetMetrics(String targetMetrics) {
        this.targetMetrics = targetMetrics;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Timestamp getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Timestamp updateTime) {
        this.updateTime = updateTime;
    }
}