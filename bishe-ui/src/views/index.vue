<template>
  <div class="dashboard-container">
    <el-row :gutter="20" class="top-stats">
      <el-col :span="6" v-for="item in statCards" :key="item.title">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" :style="{ background: item.color }">
              <el-icon><component :is="item.icon" /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-title">{{ item.title }}</div>
              <div class="stat-value">{{ item.value }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="14">
        <el-card shadow="hover" header="近7天签到趋势">
          <div ref="lineChart" style="height: 350px;"></div>
        </el-card>
      </el-col>
      <el-col :span="10">
        <el-card shadow="hover" header="活动分类分布">
          <div ref="pieChart" style="height: 350px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="bottom-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>系统运行环境</span>
              <el-tag type="success">运行中</el-tag>
            </div>
          </template>
          <div class="system-info">
            <el-descriptions :column="3" border>
              <el-descriptions-item label="核心框架">Spring Boot 3.x</el-descriptions-item>
              <el-descriptions-item label="前端技术">Vue 3.x / Element Plus</el-descriptions-item>
              <el-descriptions-item label="数据层">MyBatis / MySQL 8.0</el-descriptions-item>
              <el-descriptions-item label="可视化">ECharts 5.x</el-descriptions-item>
              <el-descriptions-item label="安全方案">Spring Security + JWT</el-descriptions-item>
              <el-descriptions-item label="缓存方案">Redis 7.x</el-descriptions-item>
            </el-descriptions>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Index">
import * as echarts from 'echarts'
import { ref, onMounted, nextTick } from 'vue'
import { getStatistics } from '@/api/system/dashboard'
import { User, Calendar, Edit, Checked } from '@element-plus/icons-vue'

const lineChart = ref(null)
const pieChart = ref(null)
const statistics = ref({})

const statCards = ref([
  { title: '总用户数', value: 0, icon: 'User', color: '#409EFF' },
  { title: '活动总数', value: 0, icon: 'Calendar', color: '#67C23A' },
  { title: '累计报名', value: 0, icon: 'Edit', color: '#E6A23C' },
  { title: '成功签到', value: 0, icon: 'Checked', color: '#F56C6C' }
])

function initCharts(data) {
  // Line Chart
  const lineInstance = echarts.init(lineChart.value)
  const lineOption = {
    tooltip: { trigger: 'axis' },
    grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: data.signinTrend.map(item => item.day)
    },
    yAxis: { type: 'value' },
    series: [{
      name: '签到次数',
      type: 'line',
      smooth: true,
      data: data.signinTrend.map(item => item.count),
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(64, 158, 255, 0.5)' },
          { offset: 1, color: 'rgba(64, 158, 255, 0)' }
        ])
      },
      itemStyle: { color: '#409EFF' }
    }]
  }
  lineInstance.setOption(lineOption)

  // Pie Chart
  const pieInstance = echarts.init(pieChart.value)
  const pieOption = {
    tooltip: { trigger: 'item' },
    legend: { bottom: '5%', left: 'center' },
    series: [{
      name: '活动分布',
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
      label: { show: false, position: 'center' },
      emphasis: { label: { show: true, fontSize: 20, fontWeight: 'bold' } },
      labelLine: { show: false },
      data: data.categoryStats
    }]
  }
  pieInstance.setOption(pieOption)

  window.addEventListener('resize', () => {
    lineInstance.resize()
    pieInstance.resize()
  })
}

onMounted(() => {
  getStatistics().then(res => {
    statistics.value = res.data
    statCards.value[0].value = res.data.userCount
    statCards.value[1].value = res.data.activityCount
    statCards.value[2].value = res.data.signupCount
    statCards.value[3].value = res.data.signinCount
    
    nextTick(() => {
      initCharts(res.data)
    })
  })
})
</script>

<style scoped lang="scss">
.dashboard-container {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: calc(100vh - 84px);

  .top-stats {
    margin-bottom: 20px;
  }

  .stat-card {
    .stat-content {
      display: flex;
      align-items: center;
      padding: 10px;
    }

    .stat-icon {
      width: 60px;
      height: 60px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 30px;
      color: #fff;
      margin-right: 20px;
    }

    .stat-title {
      font-size: 14px;
      color: #909399;
      margin-bottom: 8px;
    }

    .stat-value {
      font-size: 24px;
      font-weight: bold;
      color: #303133;
    }
  }

  .chart-row {
    margin-bottom: 20px;
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .system-info {
    padding: 10px 0;
  }
}
</style>