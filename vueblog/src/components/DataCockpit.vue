<template>
  <div class="data-cockpit">
    <el-container>
      <el-header>数据驾驶舱</el-header>
      <el-main>
        <el-row :gutter="20">
          <!-- 概览卡片 -->
          <el-col :span="6">
            <el-card shadow="hover" class="overview-card">
              <div class="card-content">
                <div class="card-title">总阅读量</div>
                <div class="card-value">{{ overviewData.totalPageView }}</div>
                <div class="card-trend" :class="overviewData.pageViewTrend > 0 ? 'trend-up' : 'trend-down'">
                  {{ Math.abs(overviewData.pageViewTrend) }}%
                  <i :class="overviewData.pageViewTrend > 0 ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="overview-card">
              <div class="card-content">
                <div class="card-title">总点赞量</div>
                <div class="card-value">{{ overviewData.totalLikeCount }}</div>
                <div class="card-trend" :class="overviewData.likeCountTrend > 0 ? 'trend-up' : 'trend-down'">
                  {{ Math.abs(overviewData.likeCountTrend) }}%
                  <i :class="overviewData.likeCountTrend > 0 ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="overview-card">
              <div class="card-content">
                <div class="card-title">总评论量</div>
                <div class="card-value">{{ overviewData.totalCommentCount }}</div>
                <div class="card-trend" :class="overviewData.commentCountTrend > 0 ? 'trend-up' : 'trend-down'">
                  {{ Math.abs(overviewData.commentCountTrend) }}%
                  <i :class="overviewData.commentCountTrend > 0 ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="overview-card">
              <div class="card-content">
                <div class="card-title">总分享量</div>
                <div class="card-value">{{ overviewData.totalShareCount }}</div>
                <div class="card-trend" :class="overviewData.shareCountTrend > 0 ? 'trend-up' : 'trend-down'">
                  {{ Math.abs(overviewData.shareCountTrend) }}%
                  <i :class="overviewData.shareCountTrend > 0 ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>

        <el-row :gutter="20" style="margin-top: 20px;">
          <!-- 趋势图 -->
          <el-col :span="12">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>文章互动趋势</span>
                  <el-date-picker
                    v-model="dateRange"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                    size="small"
                    @change="handleDateChange"
                  ></el-date-picker>
                </div>
              </template>
              <chart ref="trendChart" :options="trendChartOptions" style="height: 300px;"></chart>
            </el-card>
          </el-col>

          <!-- 文章排名 -->
          <el-col :span="12">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>文章阅读量排名</span>
                </div>
              </template>
              <el-table :data="topArticles" style="width: 100%">
                <el-table-column prop="rank" label="排名" width="80" />
                <el-table-column prop="title" label="文章标题" />
                <el-table-column prop="pageView" label="阅读量" width="120" sortable />
              </el-table>
            </el-card>
          </el-col>
        </el-row>

        <el-row :gutter="20" style="margin-top: 20px;">
          <!-- 来源渠道分析 -->
          <el-col :span="12">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>流量来源渠道</span>
                </div>
              </template>
              <chart ref="sourceChart" :options="sourceChartOptions" style="height: 300px;"></chart>
            </el-card>
          </el-col>

          <!-- 用户行为分析 -->
          <el-col :span="12">
            <el-card shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>用户行为分析</span>
                </div>
              </template>
              <chart ref="behaviorChart" :options="behaviorChartOptions" style="height: 300px;"></chart>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.data-cockpit {
  height: 100%;
  width: 100%;
}

.overview-card {
  height: 150px;
}

.card-content {
  text-align: center;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.card-title {
  font-size: 16px;
  color: #909399;
  margin-bottom: 10px;
}

.card-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.card-trend {
  font-size: 14px;
  font-weight: bold;
}

.trend-up {
  color: #67C23A;
}

.trend-down {
  color: #F56C6C;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>

<script>
import ECharts from 'vue-echarts/components/ECharts.vue'
import 'echarts/lib/chart/line'
import 'echarts/lib/chart/pie'
import 'echarts/lib/chart/bar'
import 'echarts/lib/component/tooltip'
import 'echarts/lib/component/legend'
import 'echarts/lib/component/title'
import 'echarts/lib/component/dataZoom'
import 'echarts/lib/component/toolbox'

import {getRequest} from '../utils/api'

export default {
  components: {
    'chart': ECharts
  },
  data() {
    return {
      dateRange: '',
      overviewData: {
        totalPageView: 0,
        totalLikeCount: 0,
        totalCommentCount: 0,
        totalShareCount: 0,
        pageViewTrend: 0,
        likeCountTrend: 0,
        commentCountTrend: 0,
        shareCountTrend: 0
      },
      topArticles: [],
      trendChartOptions: {
        tooltip: {
          trigger: 'axis',
          formatter: function(params) {
            let result = params[0].name + '<br/>';
            params.forEach(param => {
              result += param.marker + ' ' + param.seriesName + ': ' + param.value + '<br/>';
            });
            return result;
          }
        },
        legend: {
          data: ['阅读量', '点赞量', '评论量', '分享量']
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
          boundaryGap: false,
          data: []
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '阅读量',
            type: 'line',
            stack: '总量',
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: []
          },
          {
            name: '点赞量',
            type: 'line',
            stack: '总量',
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: []
          },
          {
            name: '评论量',
            type: 'line',
            stack: '总量',
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: []
          },
          {
            name: '分享量',
            type: 'line',
            stack: '总量',
            areaStyle: {},
            emphasis: {
              focus: 'series'
            },
            data: []
          }
        ]
      },
      sourceChartOptions: {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          right: 10,
          top: 'center',
          data: []
        },
        series: [
          {
            name: '访问来源',
            type: 'pie',
            radius: ['50%', '70%'],
            avoidLabelOverlap: false,
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              label: {
                show: true,
                fontSize: '18',
                fontWeight: 'bold'
              }
            },
            labelLine: {
              show: false
            },
            data: []
          }
        ]
      },
      behaviorChartOptions: {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: []
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '访问量',
            type: 'bar',
            data: []
          }
        ]
      }
    }
  },
  mounted() {
    this.initDateRange();
    this.loadOverviewData();
    this.loadTrendData();
    this.loadTopArticles();
    this.loadSourceData();
    this.loadBehaviorData();
  },
  methods: {
    initDateRange() {
      // 默认显示最近7天的数据
      const end = new Date();
      const start = new Date();
      start.setDate(start.getDate() - 6);
      this.dateRange = [start, end];
    },
    handleDateChange() {
      this.loadOverviewData();
      this.loadTrendData();
      this.loadTopArticles();
      this.loadSourceData();
      this.loadBehaviorData();
    },
    loadOverviewData() {
      const startDate = this.dateRange[0];
      const endDate = this.dateRange[1];
      getRequest(`/data/content/range?startDate=${startDate}&endDate=${endDate}`).then(resp => {
        if (resp.status === 200) {
          const dataList = resp.data;
          if (dataList && dataList.length > 0) {
            // 计算总览数据
            let totalPageView = 0;
            let totalLikeCount = 0;
            let totalCommentCount = 0;
            let totalShareCount = 0;

            dataList.forEach(data => {
              totalPageView += data.pageView || 0;
              totalLikeCount += data.likeCount || 0;
              totalCommentCount += data.commentCount || 0;
              totalShareCount += data.shareCount || 0;
            });

            // 计算趋势（与前7天相比）
            const prevStartDate = new Date(startDate);
            prevStartDate.setDate(prevStartDate.getDate() - 7);
            const prevEndDate = new Date(endDate);
            prevEndDate.setDate(prevEndDate.getDate() - 7);

            getRequest(`/data/content/range?startDate=${prevStartDate}&endDate=${prevEndDate}`).then(prevResp => {
              if (prevResp.status === 200) {
                const prevDataList = prevResp.data;
                let prevTotalPageView = 0;
                let prevTotalLikeCount = 0;
                let prevTotalCommentCount = 0;
                let prevTotalShareCount = 0;

                prevDataList.forEach(data => {
                  prevTotalPageView += data.pageView || 0;
                  prevTotalLikeCount += data.likeCount || 0;
                  prevTotalCommentCount += data.commentCount || 0;
                  prevTotalShareCount += data.shareCount || 0;
                });

                // 计算趋势百分比
                this.overviewData = {
                  totalPageView,
                  totalLikeCount,
                  totalCommentCount,
                  totalShareCount,
                  pageViewTrend: prevTotalPageView > 0 ? Math.round((totalPageView - prevTotalPageView) / prevTotalPageView * 100) : 0,
                  likeCountTrend: prevTotalLikeCount > 0 ? Math.round((totalLikeCount - prevTotalLikeCount) / prevTotalLikeCount * 100) : 0,
                  commentCountTrend: prevTotalCommentCount > 0 ? Math.round((totalCommentCount - prevTotalCommentCount) / prevTotalCommentCount * 100) : 0,
                  shareCountTrend: prevTotalShareCount > 0 ? Math.round((totalShareCount - prevTotalShareCount) / prevTotalShareCount * 100) : 0
                };
              }
            });
          }
        }
      });
    },
    loadTrendData() {
      const startDate = this.dateRange[0];
      const endDate = this.dateRange[1];
      getRequest(`/data/content/range?startDate=${startDate}&endDate=${endDate}`).then(resp => {
        if (resp.status === 200) {
          const dataList = resp.data;
          if (dataList && dataList.length > 0) {
            const dates = dataList.map(data => {
              const date = new Date(data.dataDate);
              return `${date.getMonth() + 1}/${date.getDate()}`;
            });
            const pageViewData = dataList.map(data => data.pageView || 0);
            const likeCountData = dataList.map(data => data.likeCount || 0);
            const commentCountData = dataList.map(data => data.commentCount || 0);
            const shareCountData = dataList.map(data => data.shareCount || 0);

            this.trendChartOptions.xAxis.data = dates;
            this.trendChartOptions.series[0].data = pageViewData;
            this.trendChartOptions.series[1].data = likeCountData;
            this.trendChartOptions.series[2].data = commentCountData;
            this.trendChartOptions.series[3].data = shareCountData;
            this.$refs.trendChart.refresh();
          }
        }
      });
    },
    loadTopArticles() {
      // 这里需要实现获取热门文章的逻辑
      // 目前使用模拟数据
      this.topArticles = [
        { rank: 1, title: 'Vue.js入门指南', pageView: 12345 },
        { rank: 2, title: 'Spring Boot实战', pageView: 9876 },
        { rank: 3, title: '前端性能优化技巧', pageView: 8765 },
        { rank: 4, title: '微服务架构设计', pageView: 7654 },
        { rank: 5, title: '数据库优化实战', pageView: 6543 }
      ];
    },
    loadSourceData() {
      // 这里需要实现获取来源渠道数据的逻辑
      // 目前使用模拟数据
      const sourceData = [
        { name: '搜索引擎', value: 45 },
        { name: '社交媒体', value: 25 },
        { name: '直接访问', value: 15 },
        { name: '外部链接', value: 10 },
        { name: '其他', value: 5 }
      ];

      this.sourceChartOptions.legend.data = sourceData.map(item => item.name);
      this.sourceChartOptions.series[0].data = sourceData;
      this.$refs.sourceChart.refresh();
    },
    loadBehaviorData() {
      // 这里需要实现获取用户行为数据的逻辑
      // 目前使用模拟数据
      const behaviorData = [
        { name: '首页', value: 12345 },
        { name: '文章列表', value: 8765 },
        { name: '文章详情', value: 6543 },
        { name: '用户中心', value: 3210 },
        { name: '其他页面', value: 1234 }
      ];

      this.behaviorChartOptions.xAxis.data = behaviorData.map(item => item.name);
      this.behaviorChartOptions.series[0].data = behaviorData.map(item => item.value);
      this.$refs.behaviorChart.refresh();
    }
  }
}
</script>