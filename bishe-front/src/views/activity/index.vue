<template>
  <div class="activity-container">
    <!-- Header Hero -->
    <section class="activity-hero animate__animated animate__fadeIn">
      <div class="container hero-inner">
        <div class="hero-content">
          <div class="hero-badge">EXPLORE ACTIVITIES</div>
          <h1 class="hero-title">发现精彩校园活动</h1>
          <p class="hero-subtitle">在这里，连接志同道合的朋友，开启一段全新的成长旅程。</p>
        </div>
        
        <div class="filter-glass-bar">
          <div class="search-box">
            <el-input 
              v-model="queryParams.title" 
              placeholder="搜索感兴趣的活动名称..." 
              @keyup.enter="handleQuery"
              clearable
            >
              <template #prefix><el-icon><Search /></el-icon></template>
            </el-input>
          </div>
          <div class="category-pills">
            <div 
              v-for="cat in categories" 
              :key="cat.id" 
              :class="['pill', queryParams.categoryId === cat.id ? 'active' : '']"
              @click="handleCategoryChange(cat.id)"
            >
              {{ cat.name }}
            </div>
          </div>
          <el-button type="primary" class="query-btn" @click="handleQuery">开始搜索</el-button>
        </div>
      </div>
    </section>

    <div class="container main-content">
      <!-- Activity Grid -->
      <div class="activity-grid">
        <div 
          v-for="(item, i) in activities" 
          :key="item.activityId" 
          class="activity-card-wrapper animate__animated animate__fadeInUp"
          :style="{ animationDelay: `${i * 0.1}s` }"
        >
          <div class="activity-card">
            <div class="card-visual">
              <div class="category-tag">{{ item.categoryName || '综合' }}</div>
              <div class="recommend-tag" v-if="item.recommend === 'Y'"><el-icon><StarFilled /></el-icon> 推荐</div>
              <!-- Simulated Image with Gradient -->
              <div class="visual-placeholder" :style="{ background: getGradient(i) }">
                <el-icon class="v-icon"><Calendar /></el-icon>
              </div>
              <div class="points-badge">+{{ item.creditPoints || 0 }} 积分</div>
            </div>
            
            <div class="card-body">
              <h3 class="title" :title="item.title">{{ item.title }}</h3>
              
              <div class="meta-info">
                <div class="meta-item">
                  <el-icon><Timer /></el-icon>
                  <span>{{ formatTime(item.startTime) }}</span>
                </div>
                <div class="meta-item">
                  <el-icon><Location /></el-icon>
                  <span>{{ item.location || '全校范围' }}</span>
                </div>
              </div>

              <p class="description">{{ item.content || '该活动暂无详细描述，点击报名了解更多详情。' }}</p>

              <div class="card-footer">
                <div class="progress-info">
                  <div class="progress-text">
                    <span>已报名 {{ item.signupCount || 0 }}</span>
                    <span>容量 {{ item.capacity || '不限' }}</span>
                  </div>
                  <el-progress 
                    :percentage="getPercentage(item)" 
                    :show-text="false" 
                    :stroke-width="6"
                    :color="item.signupCount >= item.capacity && item.capacity > 0 ? '#F56C6C' : '#409EFF'"
                  />
                </div>
                
                <el-button 
                  :type="isFull(item) ? 'info' : 'primary'" 
                  class="signup-btn"
                  round
                  :disabled="!token || isFull(item)"
                  @click="handleSignup(item.activityId)"
                >
                  {{ isFull(item) ? '名额已满' : '立即报名' }}
                </el-button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Empty State -->
      <div v-if="activities.length === 0" class="empty-state">
        <el-empty description="暂无符合条件的活动" :image-size="200" />
      </div>

      <!-- Pagination -->
      <div class="pagination-box" v-if="total > 0">
        <el-pagination
          v-model:current-page="queryParams.pageNum"
          v-model:page-size="queryParams.pageSize"
          :total="total"
          layout="total, prev, pager, next"
          background
          @current-change="loadActivities"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { listActivities, signupActivity } from '@/api/app'
import useUserStore from '@/store/user'
import { ElMessage } from 'element-plus'
import { Search, Calendar, Timer, Location, StarFilled } from '@element-plus/icons-vue'

const userStore = useUserStore()
const token = computed(() => userStore.token)

const activities = ref([])
const total = ref(0)
const queryParams = reactive({
  pageNum: 1,
  pageSize: 9,
  title: '',
  categoryId: null
})

const categories = [
  { id: null, name: '全部活动' },
  { id: 1, name: '学术讲座' },
  { id: 2, name: '文体竞赛' },
  { id: 3, name: '志愿服务' },
  { id: 4, name: '社团活动' },
  { id: 5, name: '科技创新' }
]

function loadActivities() {
  listActivities(queryParams).then(res => {
    activities.value = res.rows || []
    total.value = res.total || 0
  })
}

function handleQuery() {
  queryParams.pageNum = 1
  loadActivities()
}

function handleCategoryChange(id) {
  queryParams.categoryId = id
  handleQuery()
}

function handleSignup(id) {
  signupActivity(id).then(() => {
    ElMessage.success({
      message: '活动报名成功，请准时参加！',
      type: 'success'
    })
    loadActivities()
  })
}

function isFull(item) {
  const capacity = Number(item.capacity || 0)
  if (!capacity) return false
  return Number(item.signupCount || 0) >= capacity
}

function getPercentage(item) {
  if (!item.capacity || item.capacity === 0) return 0
  const p = Math.floor((item.signupCount / item.capacity) * 100)
  return Math.min(p, 100)
}

function formatTime(value) {
  if (!value) return '暂无时间'
  return String(value).replace('T', ' ').slice(5, 16) // simplified time display
}

function getGradient(i) {
  const gradients = [
    'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
    'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)',
    'linear-gradient(135deg, #5ee7df 0%, #b490ca 100%)',
    'linear-gradient(135deg, #c3cfe2 0%, #c3cfe2 100%)',
    'linear-gradient(135deg, #f6d365 0%, #fda085 100%)',
    'linear-gradient(135deg, #a1c4fd 0%, #c2e9fb 100%)'
  ]
  return gradients[i % gradients.length]
}

onMounted(() => {
  loadActivities()
})
</script>

<style scoped>
.activity-container {
  min-height: calc(100vh - 72px);
  background-color: #f6f8fb;
  padding-bottom: 80px;
}

.container {
  max-width: 1280px;
  margin: 0 auto;
  padding: 0 20px;
}

/* Hero Section */
.activity-hero {
  background: linear-gradient(135deg, #1e293b 0%, #334155 100%);
  padding: 80px 0 120px;
  position: relative;
  overflow: hidden;
}

.activity-hero::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-image: url("data:image/svg+xml,%3Csvg width='100' height='100' viewBox='0 0 100 100' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath d='M11 18c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm48 25c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm-43-7c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm63 31c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zM34 90c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm56-76c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM12 86c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm76-52c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-33-8c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-4-46c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM42 38c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-3-2c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-31 20c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm75-13c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-38 13c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zm-38 13c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2z' fill='%23ffffff' fill-opacity='0.05' fill-rule='evenodd'/%3E%3C/svg%3E");
  opacity: 1;
}

.hero-inner {
  position: relative;
  z-index: 1;
}

.hero-badge {
  display: inline-block;
  color: #38bdf8;
  letter-spacing: 2px;
  font-size: 14px;
  font-weight: 700;
  margin-bottom: 16px;
}

.hero-title {
  color: #fff;
  font-size: 48px;
  font-weight: 800;
  margin: 0 0 16px;
}

.hero-subtitle {
  color: #94a3b8;
  font-size: 18px;
  max-width: 600px;
}

.filter-glass-bar {
  position: absolute;
  bottom: -160px;
  left: 20px;
  right: 20px;
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(10px);
  border-radius: 24px;
  padding: 30px;
  box-shadow: 0 20px 50px rgba(0,0,0,0.1);
  display: flex;
  align-items: center;
  gap: 20px;
  z-index: 2;
}

.search-box { flex: 1; }

.search-box :deep(.el-input__wrapper) {
  height: 54px;
  border-radius: 12px;
  background: #f1f5f9;
  box-shadow: none !important;
  border: 1px solid #e2e8f0;
}

.category-pills {
  display: flex;
  gap: 10px;
}

.pill {
  padding: 8px 16px;
  background: #f1f5f9;
  color: #64748b;
  border-radius: 99px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
  transition: all 0.3s;
  white-space: nowrap;
}

.pill:hover { background: #e2e8f0; color: #1e293b; }
.pill.active { background: #409EFF; color: #fff; box-shadow: 0 4px 12px rgba(64,158,255,0.3); }

.query-btn { height: 54px; border-radius: 12px; padding: 0 32px; font-weight: 700; }

/* Activity Grid */
.main-content {
  padding-top: 100px;
}

.activity-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(380px, 1fr));
  gap: 30px;
}

.activity-card {
  background: #fff;
  border-radius: 24px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0,0,0,0.03);
  transition: all 0.3s;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.activity-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 20px 40px rgba(0,0,0,0.08);
}

.card-visual {
  height: 200px;
  position: relative;
  overflow: hidden;
}

.visual-placeholder {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: rgba(255,255,255,0.4);
}

.v-icon { font-size: 64px; }

.category-tag {
  position: absolute;
  top: 15px;
  left: 15px;
  background: rgba(0,0,0,0.3);
  backdrop-filter: blur(4px);
  color: #fff;
  padding: 4px 12px;
  border-radius: 8px;
  font-size: 12px;
  font-weight: 700;
  z-index: 1;
}

.recommend-tag {
  position: absolute;
  top: 15px;
  right: 15px;
  background: #fbbf24;
  color: #fff;
  padding: 4px 12px;
  border-radius: 8px;
  font-size: 12px;
  font-weight: 700;
  display: flex;
  align-items: center;
  gap: 4px;
  z-index: 1;
}

.points-badge {
  position: absolute;
  bottom: 0;
  right: 0;
  background: #fff;
  padding: 8px 16px;
  border-radius: 20px 0 0 0;
  font-weight: 800;
  color: #f59e0b;
  font-size: 14px;
}

.card-body {
  padding: 24px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.title {
  font-size: 20px;
  font-weight: 800;
  color: #1e293b;
  margin: 0 0 16px;
  line-height: 1.3;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  height: 52px;
}

.meta-info {
  display: grid;
  grid-template-columns: 1fr;
  gap: 8px;
  margin-bottom: 20px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #64748b;
  font-size: 14px;
}

.description {
  font-size: 14px;
  color: #94a3b8;
  line-height: 1.6;
  margin: 0 0 24px;
  flex: 1;
}

.card-footer {
  padding-top: 20px;
  border-top: 1px solid #f1f5f9;
  display: flex;
  align-items: center;
  gap: 20px;
}

.progress-info { flex: 1; }

.progress-text {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  font-weight: 700;
  color: #64748b;
  margin-bottom: 6px;
}

.signup-btn {
  padding: 0 24px;
  height: 40px;
  font-weight: 700;
}

.pagination-box {
  margin-top: 60px;
  display: flex;
  justify-content: center;
}

@media (max-width: 1024px) {
  .filter-glass-bar { flex-direction: column; position: relative; bottom: 0; left: 0; right: 0; margin-top: -60px; }
  .search-box { width: 100%; }
  .category-pills { overflow-x: auto; width: 100%; padding-bottom: 10px; }
  .query-btn { width: 100%; }
  .main-content { padding-top: 40px; }
  .activity-hero { padding: 60px 0 80px; }
}

@media (max-width: 768px) {
  .hero-title { font-size: 32px; }
  .activity-grid { grid-template-columns: 1fr; }
}
</style>