<template>
  <div class="content-comparison">
    <el-container>
      <el-header>内容效果对比</el-header>
      <el-main>
        <el-row :gutter="20">
          <!-- 文章选择区域 -->
          <el-col :span="24">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>选择文章</span>
                  <el-button type="primary" size="small" @click="addArticle">添加文章</el-button>
                </div>
              </template>
              <el-tag
                v-for="article in selectedArticles"
                :key="article.id"
                :closable="true"
                :disable-transitions="false"
                class="article-tag"
                @close="removeArticle(article.id)"
              >
                {{ article.title }}
              </el-tag>
              <el-empty v-if="selectedArticles.length === 0" description="请添加要对比的文章" />
            </el-card>
          </el-col>
        </el-row>

        <el-row :gutter="20" style="margin-top: 20px;">
          <!-- 对比图表区域 -->
          <el-col :span="24">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>文章数据对比</span>
                  <el-select v-model="compareMetric" placeholder="选择对比指标" size="small" @change="handleMetricChange">
                    <el-option label="阅读量" value="pageView" />
                    <el-option label="点赞量" value="likeCount" />
                    <el-option label="评论量" value="commentCount" />
                    <el-option label="分享量" value="shareCount" />
                  </el-select>
                </div>
              </template>
              <chart ref="comparisonChart" :options="comparisonChartOptions" style="height: 400px;"></chart>
            </el-card>
          </el-col>
        </el-row>

        <el-row :gutter="20" style="margin-top: 20px;">
          <!-- 详细数据表格 -->
          <el-col :span="24">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>详细数据</span>
                </div>
              </template>
              <el-table :data="detailData" style="width: 100%">
                <el-table-column prop="title" label="文章标题" width="300" />
                <el-table-column prop="pageView" label="阅读量" sortable />
                <el-table-column prop="likeCount" label="点赞量" sortable />
                <el-table-column prop="commentCount" label="评论量" sortable />
                <el-table-column prop="shareCount" label="分享量" sortable />
                <el-table-column prop="likeRate" label="点赞率" sortable :formatter="formatPercent">
                  <template #default="scope">
                    {{ (scope.row.likeCount / scope.row.pageView * 100).toFixed(2) }}%
                  </template>
                </el-table-column>
                <el-table-column prop="commentRate" label="评论率" sortable :formatter="formatPercent">
                  <template #default="scope">
                    {{ (scope.row.commentCount / scope.row.pageView * 100).toFixed(2) }}%
                  </template>
                </el-table-column>
                <el-table-column prop="shareRate" label="分享率" sortable :formatter="formatPercent">
                  <template #default="scope">
                    {{ (scope.row.shareCount / scope.row.pageView * 100).toFixed(2) }}%
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>

    <!-- 添加文章对话框 -->
    <el-dialog
      title="添加文章"
      :visible.sync="addArticleDialogVisible"
      width="80%"
    >
      <el-table
        :data="articleList"
        style="width: 100%"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="id" label="ID" width="80" sortable />
        <el-table-column prop="title" label="文章标题" />
        <el-table-column prop="publishDate" label="发布日期" width="180" sortable>
          <template #default="scope">
            {{ formatDate(scope.row.publishDate) }}
          </template>
        </el-table-column>
        <el-table-column prop="pageView" label="阅读量" width="100" sortable />
      </el-table>
      <div class="dialog-footer">
        <el-button @click="addArticleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAddArticles">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<style scoped>
.content-comparison {
  height: 100%;
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.article-tag {
  margin: 5px;
  max-width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
</style>

<script>
import ECharts from 'vue-echarts/components/ECharts.vue'
import 'echarts/lib/chart/bar'
import 'echarts/lib/chart/line'
import 'echarts/lib/component/tooltip'
import 'echarts/lib/component/legend'
import 'echarts/lib/component/title'
import 'echarts/lib/component/toolbox'

import {getRequest} from '../utils/api'

export default {
  components: {
    'chart': ECharts
  },
  data() {
    return {
      addArticleDialogVisible: false,
      articleList: [],
      selectedArticles: [],
      selectedRows: [],
      compareMetric: 'pageView',
      detailData: [],
      comparisonChartOptions: {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        legend: {
          data: []
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        toolbox: {
          feature: {
            saveAsImage: {}
          }
        },
        xAxis: {
          type: 'category',
          data: [],
          axisLabel: {
            interval: 0,
            rotate: 30
          }
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '',
            type: 'bar',
            data: []
          }
        ]
      }
    }
  },
  mounted() {
    this.loadArticles();
  },
  methods: {
    loadArticles() {
      // 获取文章列表
      getRequest('/article/list?state=1&page=1&count=100').then(resp => {
        if (resp.status === 200) {
          this.articleList = resp.data;
        }
      });
    },
    addArticle() {
      this.addArticleDialogVisible = true;
    },
    removeArticle(articleId) {
      this.selectedArticles = this.selectedArticles.filter(article => article.id !== articleId);
      this.updateComparisonData();
    },
    handleSelectionChange(selection) {
      this.selectedRows = selection;
    },
    confirmAddArticles() {
      // 将选中的文章添加到对比列表中
      this.selectedRows.forEach(row => {
        if (!this.selectedArticles.find(article => article.id === row.id)) {
          this.selectedArticles.push(row);
        }
      });
      this.addArticleDialogVisible = false;
      this.updateComparisonData();
    },
    handleMetricChange() {
      this.updateComparisonChart();
    },
    updateComparisonData() {
      this.updateDetailData();
      this.updateComparisonChart();
    },
    updateDetailData() {
      // 准备详细数据
      this.detailData = this.selectedArticles.map(article => ({
        id: article.id,
        title: article.title,
        pageView: article.pageView || 0,
        likeCount: article.likeCount || 0,
        commentCount: article.commentCount || 0,
        shareCount: article.shareCount || 0,
        likeRate: article.pageView > 0 ? article.likeCount / article.pageView : 0,
        commentRate: article.pageView > 0 ? article.commentCount / article.pageView : 0,
        shareRate: article.pageView > 0 ? article.shareCount / article.pageView : 0
      }));
    },
    updateComparisonChart() {
      if (this.selectedArticles.length === 0) {
        return;
      }

      // 准备图表数据
      const articleTitles = this.selectedArticles.map(article => article.title);
      const metricData = this.selectedArticles.map(article => article[this.compareMetric] || 0);

      // 更新图表配置
      this.comparisonChartOptions.xAxis.data = articleTitles;
      this.comparisonChartOptions.series[0].name = this.getMetricName(this.compareMetric);
      this.comparisonChartOptions.series[0].data = metricData;
      this.$refs.comparisonChart.refresh();
    },
    getMetricName(metric) {
      switch (metric) {
        case 'pageView': return '阅读量';
        case 'likeCount': return '点赞量';
        case 'commentCount': return '评论量';
        case 'shareCount': return '分享量';
        default: return metric;
      }
    },
    formatDate(dateStr) {
      if (!dateStr) return '';
      const date = new Date(dateStr);
      return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')}`;
    },
    formatPercent(row, column) {
      const value = row[column.property];
      return value ? (value * 100).toFixed(2) + '%' : '0%';
    }
  }
}
</script>