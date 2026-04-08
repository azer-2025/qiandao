<template>
  <div class="index-container">
    <!-- Hero Section -->
    <section class="hero-section">
      <div class="hero-bg">
        <div class="blob blob-1"></div>
        <div class="blob blob-2"></div>
        <div class="blob blob-3"></div>
      </div>
      
      <div class="container hero-content">
        <div class="hero-text-area animate__animated animate__fadeInLeft">
          <div class="hero-badge">
            <el-icon><MagicStick /></el-icon>
            <span>无纸化签到 · 积分激励 · 智慧校园</span>
          </div>
          <h1 class="main-title">
            开启校园活动<br/>
            <span class="gradient-text">智能化管理</span>新篇章
          </h1>
          <p class="hero-desc">
            集成 Spring Boot 高性能后端与 Vue 3 极致前端体验。
            从报名到签到，从积分到排行，为师生提供一站式、数字化的活动全生命周期服务。
          </p>
          <div class="hero-actions">
            <el-button type="primary" size="large" class="action-btn" @click="$router.push('/activity')">
              浏览最新活动 <el-icon class="el-icon--right"><ArrowRight /></el-icon>
            </el-button>
            <el-button size="large" class="action-btn-outline" @click="$router.push('/signin')">
              立即扫码签到
            </el-button>
          </div>
        </div>

        <div class="hero-visual animate__animated animate__fadeInRight">
          <div class="glass-card main-visual">
            <div class="visual-header">
              <div class="dot red"></div>
              <div class="dot yellow"></div>
              <div class="dot green"></div>
            </div>
            <div class="visual-body">
              <div class="stat-circle">
                <svg viewBox="0 0 36 36" class="circular-chart">
                  <path class="circle-bg" d="M18 2.0845 a 15.9155 15.9155 0 0 1 0 31.831 a 15.9155 15.9155 0 0 1 0 -31.831" />
                  <path class="circle" stroke-dasharray="85, 100" d="M18 2.0845 a 15.9155 15.9155 0 0 1 0 31.831 a 15.9155 15.9155 0 0 1 0 -31.831" />
                  <text x="18" y="20.35" class="percentage">85%</text>
                </svg>
                <p>活动参与率</p>
              </div>
              <div class="stat-lines">
                <div class="stat-line" style="width: 100%"></div>
                <div class="stat-line" style="width: 80%"></div>
                <div class="stat-line" style="width: 60%"></div>
              </div>
            </div>
          </div>
          <div class="floating-card c1 animate__animated animate__fadeInUp animate__delay-1s">
            <el-icon color="#409EFF"><UserFilled /></el-icon>
            <span>5,200+ 活跃用户</span>
          </div>
          <div class="floating-card c2 animate__animated animate__fadeInDown animate__delay-1s">
            <el-icon color="#67C23A"><Checked /></el-icon>
            <span>12,000+ 签到记录</span>
          </div>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section class="features-section container">
      <div class="section-header center">
        <h2 class="section-title">核心功能，应有尽有</h2>
        <p class="section-subtitle">为开发者而生，为用户而优化的全功能模块</p>
      </div>
      
      <div class="feature-grid">
        <div class="feature-card animate__animated animate__fadeInUp" v-for="(f, i) in features" :key="i" :style="{animationDelay: `${i*0.1}s`}">
          <div class="f-icon" :style="{background: f.bg}">
            <el-icon><component :is="f.icon" /></el-icon>
          </div>
          <h3>{{ f.title }}</h3>
          <p>{{ f.desc }}</p>
        </div>
      </div>
    </section>

    <!-- Banner & Activity Showcase -->
    <section class="showcase-section">
      <div class="container showcase-grid">
        <div class="banner-area">
          <div class="section-header">
            <h2 class="section-title">精选活动</h2>
            <p>正在进行的精彩活动，不容错过</p>
          </div>
          <el-carousel :interval="4000" type="card" height="300px" class="custom-carousel">
            <el-carousel-item v-for="item in banners" :key="item.bannerId">
              <div class="carousel-content">
                <el-image :src="item.imageUrl" fit="cover" class="carousel-img" />
                <div class="carousel-overlay">
                  <h3>{{ item.title }}</h3>
                  <el-button type="primary" size="small" round @click="$router.push('/activity')">查看详情</el-button>
                </div>
              </div>
            </el-carousel-item>
          </el-carousel>
        </div>

        <div class="notice-area">
          <div class="section-header">
            <h2 class="section-title">官方公告</h2>
            <p>实时掌握系统动态与通知</p>
          </div>
          <div class="notice-glass-box">
            <div 
              v-for="notice in notices.slice(0, 4)" 
              :key="notice.noticeId" 
              class="notice-item-styled clickable"
              @click="$router.push('/notice/' + notice.noticeId)"
            >
              <div class="n-date">
                <span class="day">{{ notice.createTime ? notice.createTime.slice(8, 10) : '05' }}</span>
                <span class="month">{{ notice.createTime ? notice.createTime.slice(5, 7) : '02' }}月</span>
              </div>
              <div class="n-info">
                <h4>{{ notice.noticeTitle }}</h4>
                <p>点击查看公告详情与附件说明...</p>
              </div>
            </div>
            <div v-if="notices.length === 0" class="empty-notices">
              <el-empty description="暂无公告信息" :image-size="60" />
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Footer -->
    <footer class="main-footer">
      <div class="container footer-content">
        <div class="footer-brand">
          <div class="brand-mark-footer">Campus+</div>
          <p>基于 Spring Boot 的智慧校园活动管理平台</p>
        </div>
        <div class="footer-links">
          <div class="link-group">
            <h4>快速链接</h4>
            <router-link to="/index">首页</router-link>
            <router-link to="/activity">活动</router-link>
            <router-link to="/signin">签到</router-link>
          </div>
          <div class="link-group">
            <h4>技术栈</h4>
            <span>Spring Boot 3.x</span>
            <span>Vue 3.x / Vite</span>
            <span>Element Plus</span>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p>© 2026 Campus+ 校园活动管理系统 · All Rights Reserved.</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getHome } from '@/api/app'
import { 
  MagicStick, Calendar, Position, Trophy, 
  ArrowRight, UserFilled, Checked, Connection, 
  ChatDotRound, Histogram 
} from '@element-plus/icons-vue'

const banners = ref([])
const notices = ref([])

const features = [
  { title: '无纸化签到', desc: '动态签到码结合地理位置校验，杜绝代签。', icon: 'Position', bg: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { title: '积分激励', desc: '参与活动即获积分，多种权重算法公平计分。', icon: 'Histogram', bg: 'linear-gradient(135deg, #67C23A 0%, #95E1D3 100%)' },
  { title: '活动分类', desc: '丰富的活动分类，支持多级审核与推荐展示。', icon: 'Calendar', bg: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { title: '实时排行', desc: '全校积分实时排行榜，勋章系统激发荣誉感。', icon: 'Trophy', bg: 'linear-gradient(135deg, #f6d365 0%, #fda085 100%)' },
  { title: '高并发支持', desc: '针对签到高峰优化，保障系统极致稳定流畅。', icon: 'Connection', bg: 'linear-gradient(135deg, #5ee7df 0%, #b490ca 100%)' },
  { title: '消息触达', desc: '系统内建消息通知，预警记录一目了然。', icon: 'ChatDotRound', bg: 'linear-gradient(135deg, #6a11cb 0%, #2575fc 100%)' },
]

function loadHome() {
  getHome().then(res => {
    banners.value = res.data.banners || []
    notices.value = res.data.notices || []
  })
}

onMounted(() => {
  loadHome()
})
</script>

<style scoped>
/* Base */
.index-container {
  overflow-x: hidden;
  background-color: #fcfdfe;
}

.container {
  max-width: 1280px;
  margin: 0 auto;
  padding: 0 40px;
}

/* Hero Section */
.hero-section {
  position: relative;
  min-height: 90vh;
  display: flex;
  align-items: center;
  padding-top: 40px;
  overflow: hidden;
}

.hero-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: -1;
  filter: blur(80px);
  opacity: 0.5;
}

.blob {
  position: absolute;
  border-radius: 50%;
}

.blob-1 { width: 400px; height: 400px; background: #409EFF; top: -100px; right: -50px; }
.blob-2 { width: 300px; height: 300px; background: #67C23A; bottom: -50px; left: 10%; }
.blob-3 { width: 350px; height: 350px; background: #E6A23C; top: 20%; left: -100px; }

.hero-content {
  display: grid;
  grid-template-columns: 1.1fr 0.9fr;
  gap: 60px;
  align-items: center;
}

.hero-badge {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  background: rgba(64, 158, 255, 0.1);
  color: #409EFF;
  padding: 8px 16px;
  border-radius: 99px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.main-title {
  font-size: 56px;
  font-weight: 800;
  line-height: 1.1;
  color: #1a1a1a;
  margin-bottom: 24px;
}

.gradient-text {
  background: linear-gradient(90deg, #409EFF, #67C23A);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.hero-desc {
  font-size: 18px;
  line-height: 1.6;
  color: #606266;
  margin-bottom: 40px;
}

.hero-actions {
  display: flex;
  gap: 20px;
}

.action-btn {
  height: 54px;
  padding: 0 32px;
  font-size: 16px;
  border-radius: 12px;
}

.action-btn-outline {
  height: 54px;
  padding: 0 32px;
  font-size: 16px;
  border-radius: 12px;
  background: #fff;
  border: 2px solid #e4e7ed;
  transition: all 0.3s;
}

.action-btn-outline:hover {
  border-color: #409EFF;
  color: #409EFF;
}

/* Hero Visual */
.hero-visual {
  position: relative;
  display: flex;
  justify-content: center;
  align-items: center;
}

.glass-card {
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.4);
  border-radius: 24px;
  box-shadow: 0 20px 60px rgba(0,0,0,0.1);
}

.main-visual {
  width: 100%;
  max-width: 440px;
  padding: 24px;
}

.visual-header {
  display: flex;
  gap: 8px;
  margin-bottom: 30px;
}

.dot { width: 12px; height: 12px; border-radius: 50%; }
.red { background: #ff5f56; }
.yellow { background: #ffbd2e; }
.green { background: #27c93f; }

.visual-body {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.stat-circle {
  width: 180px;
  text-align: center;
  margin-bottom: 30px;
}

.circular-chart {
  display: block;
  margin: 10px auto;
  max-width: 100%;
  max-height: 250px;
}

.circle-bg { fill: none; stroke: #eee; stroke-width: 2.8; }
.circle {
  fill: none;
  stroke-width: 2.8;
  stroke-linecap: round;
  stroke: #409EFF;
  animation: progress 1s ease-out forwards;
}

@keyframes progress { 0% { stroke-dasharray: 0 100; } }

.percentage { fill: #333; font-size: 0.5em; text-anchor: middle; font-weight: 800; }

.stat-lines {
  width: 100%;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.stat-line {
  height: 8px;
  background: #f0f2f5;
  border-radius: 4px;
  position: relative;
  overflow: hidden;
}

.stat-line::after {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  height: 100%;
  width: 100%;
  background: linear-gradient(90deg, #409EFF, #67C23A);
  opacity: 0.6;
}

.floating-card {
  position: absolute;
  background: #fff;
  padding: 16px 20px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.08);
  font-weight: 700;
  font-size: 14px;
  z-index: 2;
}

.c1 { top: -20px; right: -20px; }
.c2 { bottom: 20px; left: -20px; }

/* Features Section */
.features-section {
  padding: 100px 40px;
}

.section-header.center {
  text-align: center;
  margin-bottom: 60px;
}

.section-title {
  font-size: 32px;
  font-weight: 800;
  color: #1a1a1a;
  margin-bottom: 12px;
}

.section-subtitle {
  color: #909399;
  font-size: 18px;
}

.feature-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.feature-card {
  background: #fff;
  padding: 40px;
  border-radius: 20px;
  border: 1px solid #f0f2f5;
  transition: all 0.4s;
}

.feature-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 20px 40px rgba(0,0,0,0.05);
  border-color: #409EFF;
}

.f-icon {
  width: 56px;
  height: 56px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
  margin-bottom: 24px;
}

.feature-card h3 {
  font-size: 20px;
  font-weight: 700;
  margin-bottom: 16px;
}

.feature-card p {
  color: #909399;
  line-height: 1.6;
}

/* Showcase Section */
.showcase-section {
  padding: 80px 0 120px;
  background: #f8fafc;
}

.showcase-grid {
  display: grid;
  grid-template-columns: 1.4fr 0.6fr;
  gap: 50px;
}

.custom-carousel {
  margin-top: 30px;
}

.carousel-content {
  position: relative;
  width: 100%;
  height: 100%;
  border-radius: 16px;
  overflow: hidden;
}

.carousel-img {
  width: 100%;
  height: 100%;
}

.carousel-overlay {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  padding: 20px;
  background: linear-gradient(0deg, rgba(0,0,0,0.8), transparent);
  color: #fff;
}

.carousel-overlay h3 {
  margin-bottom: 10px;
  font-size: 18px;
}

.notice-glass-box {
  margin-top: 30px;
  background: #fff;
  padding: 24px;
  border-radius: 20px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.02);
}

.notice-item-styled {
  display: flex;
  gap: 20px;
  padding: 16px 0;
  border-bottom: 1px solid #f0f2f5;
  transition: all 0.3s;
}

.notice-item-styled.clickable {
  cursor: pointer;
}

.notice-item-styled.clickable:hover {
  background: #f8fafc;
  padding-left: 10px;
}

.notice-item-styled.clickable:hover h4 {
  color: #409EFF;
}

.notice-item-styled:last-child { border-bottom: none; }

.n-date {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-width: 60px;
  height: 60px;
  background: #f4f6f9;
  border-radius: 12px;
}

.n-date .day { font-size: 20px; font-weight: 800; color: #409EFF; }
.n-date .month { font-size: 12px; color: #909399; }

.n-info h4 { font-size: 16px; margin-bottom: 4px; color: #303133; }
.n-info p { font-size: 13px; color: #909399; }

/* Footer */
.main-footer {
  background: #1a1a1a;
  color: #fff;
  padding: 80px 0 40px;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  margin-bottom: 60px;
}

.brand-mark-footer {
  font-size: 24px;
  font-weight: 800;
  color: #409EFF;
  margin-bottom: 16px;
}

.footer-brand p { color: #909399; }

.footer-links {
  display: flex;
  gap: 80px;
}

.link-group h4 { margin-bottom: 24px; font-size: 16px; }
.link-group a, .link-group span { 
  display: block; 
  color: #909399; 
  text-decoration: none; 
  margin-bottom: 12px; 
  font-size: 14px;
}
.link-group a:hover { color: #409EFF; }

.footer-bottom {
  border-top: 1px solid #333;
  padding-top: 40px;
  text-align: center;
  color: #606266;
  font-size: 14px;
}

/* Mobile Responsive */
@media (max-width: 1024px) {
  .hero-content { grid-template-columns: 1fr; text-align: center; }
  .hero-text-area { display: flex; flex-direction: column; align-items: center; }
  .hero-actions { justify-content: center; }
  .feature-grid { grid-template-columns: repeat(2, 1fr); }
  .showcase-grid { grid-template-columns: 1fr; }
}

@media (max-width: 768px) {
  .main-title { font-size: 40px; }
  .feature-grid { grid-template-columns: 1fr; }
  .container { padding: 0 20px; }
  .footer-content { flex-direction: column; gap: 40px; }
}
</style>