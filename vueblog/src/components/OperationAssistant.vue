<template>
  <div class="operation-assistant">
    <el-container>
      <el-header>智能运营助手</el-header>
      <el-main>
        <el-row :gutter="20">
          <!-- 运营策略推荐 -->
          <el-col :span="16">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>运营策略推荐</span>
                  <el-button type="primary" size="small" @click="refreshStrategies">刷新推荐</el-button>
                </div>
              </template>
              <el-timeline v-if="strategies.length > 0">
                <el-timeline-item
                  v-for="strategy in strategies"
                  :key="strategy.id"
                  :timestamp="formatDate(strategy.createTime)"
                  :type="getStrategyTypeColor(strategy.strategyType)"
                >
                  <el-card class="strategy-card">
                    <template #header>
                      <div class="strategy-header">
                        <span class="strategy-title">{{ strategy.strategyName }}</span>
                        <el-tag :type="getStrategyStatusColor(strategy.status)">{{ strategy.status }}</el-tag>
                      </div>
                    </template>
                    <div class="strategy-content">
                      <p><strong>类型:</strong> {{ strategy.strategyType }}</p>
                      <p><strong>适用场景:</strong> {{ strategy.applicableScenario }}</p>
                      <p><strong>执行规则:</strong> {{ strategy.executionRules }}</p>
                      <p><strong>目标指标:</strong> {{ strategy.targetMetrics }}</p>
                    </div>
                    <div class="strategy-actions">
                      <el-button type="primary" size="small" @click="applyStrategy(strategy.id)">应用</el-button>
                      <el-button size="small" @click="viewStrategyDetail(strategy.id)">详情</el-button>
                    </div>
                  </el-card>
                </el-timeline-item>
              </el-timeline>
              <el-empty v-else description="暂无运营策略推荐" />
            </el-card>
          </el-col>

          <!-- 数据洞察与建议 -->
          <el-col :span="8">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>数据洞察与建议</span>
                </div>
              </template>
              <el-list>
                <el-list-item v-for="insight in insights" :key="insight.id" :prefix="getInsightPrefix(insight.type)">
                  <el-card class="insight-card">
                    <div class="insight-content">
                      <h4>{{ insight.title }}</h4>
                      <p>{{ insight.description }}</p>
                      <div class="insight-actions">
                        <el-button type="text" @click="viewInsightDetail(insight.id)">查看详情</el-button>
                      </div>
                    </div>
                  </el-card>
                </el-list-item>
              </el-list>
            </el-card>
          </el-col>
        </el-row>

        <el-row :gutter="20" style="margin-top: 20px;">
          <!-- 运营任务中心 -->
          <el-col :span="24">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>运营任务中心</span>
                  <el-button type="primary" size="small" @click="createTask">创建任务</el-button>
                </div>
              </template>
              <el-table :data="tasks" style="width: 100%">
                <el-table-column prop="title" label="任务标题" width="300" />
                <el-table-column prop="type" label="任务类型" width="120" />
                <el-table-column prop="status" label="状态" width="120">
                  <template #default="scope">
                    <el-tag :type="getTaskStatusColor(scope.row.status)">{{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="priority" label="优先级" width="120">
                  <template #default="scope">
                    <el-tag :type="getPriorityColor(scope.row.priority)">{{ scope.row.priority }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="startTime" label="开始时间" width="180" />
                <el-table-column prop="endTime" label="结束时间" width="180" />
                <el-table-column prop="progress" label="进度" width="150">
                  <template #default="scope">
                    <el-progress :percentage="scope.row.progress" :status="scope.row.progress === 100 ? 'success' : ''" />
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button type="text" @click="viewTaskDetail(scope.row.id)">详情</el-button>
                    <el-button type="text" @click="executeTask(scope.row.id)" v-if="scope.row.status === '待执行'">执行</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.operation-assistant {
  height: 100%;
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.strategy-card {
  width: 100%;
}

.strategy-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.strategy-title {
  font-size: 16px;
  font-weight: bold;
}

.strategy-content {
  margin-bottom: 15px;
}

.strategy-actions {
  text-align: right;
}

.insight-card {
  width: 100%;
  margin-bottom: 10px;
}

.insight-content h4 {
  margin: 0 0 10px 0;
  font-size: 14px;
  font-weight: bold;
}

.insight-content p {
  margin: 0 0 10px 0;
  font-size: 13px;
  line-height: 1.5;
}

.insight-actions {
  text-align: right;
}
</style>

<script>
import {getRequest} from '../utils/api'

export default {
  data() {
    return {
      strategies: [],
      insights: [],
      tasks: []
    }
  },
  mounted() {
    this.loadStrategies();
    this.loadInsights();
    this.loadTasks();
  },
  methods: {
    loadStrategies() {
      // 获取运营策略推荐
      getRequest('/data/operation/strategies').then(resp => {
        if (resp.status === 200) {
          this.strategies = resp.data;
        }
      });
    },
    loadInsights() {
      // 获取数据洞察与建议
      // 这里使用模拟数据，实际应该从API获取
      this.insights = [
        {
          id: 1,
          title: '阅读量下降警告',
          description: '最近7天，您的文章阅读量下降了15%，建议检查文章标题和内容质量。',
          type: 'warning',
          createTime: '2023-05-20 14:30:00'
        },
        {
          id: 2,
          title: '点赞量增长趋势',
          description: '您的文章《Vue.js入门指南》点赞量最近3天增长了30%，建议继续保持优质内容输出。',
          type: 'success',
          createTime: '2023-05-19 09:45:00'
        },
        {
          id: 3,
          title: '用户停留时长分析',
          description: '用户在您的文章详情页的平均停留时长为2分30秒，建议增加更多互动元素。',
          type: 'info',
          createTime: '2023-05-18 16:20:00'
        }
      ];
    },
    loadTasks() {
      // 获取运营任务
      // 这里使用模拟数据，实际应该从API获取
      this.tasks = [
        {
          id: 1,
          title: '发布新文章',
          type: '内容创作',
          status: '待执行',
          priority: '高',
          startTime: '2023-05-20',
          endTime: '2023-05-22',
          progress: 0
        },
        {
          id: 2,
          title: '推广热门文章',
          type: '推广运营',
          status: '执行中',
          priority: '中',
          startTime: '2023-05-18',
          endTime: '2023-05-25',
          progress: 50
        },
        {
          id: 3,
          title: '回复用户评论',
          type: '用户互动',
          status: '已完成',
          priority: '低',
          startTime: '2023-05-15',
          endTime: '2023-05-17',
          progress: 100
        }
      ];
    },
    refreshStrategies() {
      this.loadStrategies();
      this.$message.success('策略推荐已刷新');
    },
    applyStrategy(strategyId) {
      // 应用运营策略
      this.$message.success(`策略 ${strategyId} 已应用`);
    },
    viewStrategyDetail(strategyId) {
      // 查看策略详情
      this.$message.info(`查看策略 ${strategyId} 详情`);
    },
    viewInsightDetail(insightId) {
      // 查看洞察详情
      this.$message.info(`查看洞察 ${insightId} 详情`);
    },
    createTask() {
      // 创建新任务
      this.$message.success('任务创建功能开发中');
    },
    viewTaskDetail(taskId) {
      // 查看任务详情
      this.$message.info(`查看任务 ${taskId} 详情`);
    },
    executeTask(taskId) {
      // 执行任务
      this.$message.success(`任务 ${taskId} 已执行`);
    },
    getStrategyTypeColor(type) {
      switch (type) {
        case '内容优化': return 'primary';
        case '推广运营': return 'success';
        case '用户互动': return 'warning';
        default: return 'info';
      }
    },
    getStrategyStatusColor(status) {
      switch (status) {
        case '启用': return 'success';
        case '禁用': return 'danger';
        default: return 'info';
      }
    },
    getInsightPrefix(type) {
      switch (type) {
        case 'warning': return <el-icon><warning /></el-icon>;
        case 'success': return <el-icon><check /></el-icon>;
        default: return <el-icon><info /></el-icon>;
      }
    },
    getTaskStatusColor(status) {
      switch (status) {
        case '待执行': return 'warning';
        case '执行中': return 'primary';
        case '已完成': return 'success';
        case '失败': return 'danger';
        default: return 'info';
      }
    },
    getPriorityColor(priority) {
      switch (priority) {
        case '高': return 'danger';
        case '中': return 'warning';
        case '低': return 'success';
        default: return 'info';
      }
    },
    formatDate(dateStr) {
      if (!dateStr) return '';
      const date = new Date(dateStr);
      return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')}`;
    }
  }
}
</script>