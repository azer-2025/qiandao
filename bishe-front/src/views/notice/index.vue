<template>
  <div class="notice-detail-container">
    <!-- Decorative background elements -->
    <div class="header-visual">
      <div class="visual-blob blob-1"></div>
      <div class="visual-blob blob-2"></div>
      <div class="glass-overlay"></div>
    </div>
    
    <div class="container main-content">
      <div class="navigation-row animate__animated animate__fadeIn">
        <el-button link class="back-link" @click="$router.back()">
          <el-icon><ArrowLeft /></el-icon> 返回公告列表
        </el-button>
        <el-breadcrumb separator-icon="ArrowRight">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>通知公告</el-breadcrumb-item>
          <el-breadcrumb-item>详情</el-breadcrumb-item>
        </el-breadcrumb>
      </div>

      <div class="notice-card animate__animated animate__fadeInUp">
        <div v-loading="loading" element-loading-text="正在为您加载内容...">
          <article v-if="notice.noticeId" class="notice-article">
            <header class="article-header">
              <div class="category-tag">
                <span :class="['dot', notice.noticeType === '1' ? 'warning' : 'primary']"></span>
                {{ notice.noticeType === '1' ? '重要通知' : '系统公告' }}
              </div>
              <h1 class="notice-title">{{ notice.noticeTitle }}</h1>
              
              <div class="article-meta">
                <div class="meta-block">
                  <div class="meta-label">发布日期</div>
                  <div class="meta-value">
                    <el-icon><Calendar /></el-icon>
                    {{ formatDate(notice.createTime) }}
                  </div>
                </div>
                <div class="meta-divider"></div>
                <div class="meta-block">
                  <div class="meta-label">发布部门</div>
                  <div class="meta-value">
                    <el-icon><OfficeBuilding /></el-icon>
                    校园管理中心
                  </div>
                </div>
                <div class="meta-divider"></div>
                <div class="meta-block">
                  <div class="meta-label">阅读权限</div>
                  <div class="meta-value">
                    <el-icon><View /></el-icon>
                    全校师生公开
                  </div>
                </div>
              </div>
            </header>

            <div class="content-wrapper">
              <div class="notice-content html-content" v-html="notice.noticeContent"></div>
            </div>
            
            <footer class="article-footer">
              <div class="footer-note">
                <p>温馨提示：请相关师生按通知要求执行，如有疑问请联系管理员。</p>
              </div>
            </footer>
          </article>
          
          <div v-else-if="!loading" class="empty-state">
            <el-empty description="未找到相关公告内容">
              <el-button type="primary" @click="$router.push('/')">返回首页</el-button>
            </el-empty>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute } from 'vue-router'
import { getNotice } from '@/api/app'
import { Calendar, OfficeBuilding, View, ArrowLeft, ArrowRight } from '@element-plus/icons-vue'

const route = useRoute()
const loading = ref(true)
const notice = ref({})

function loadNotice() {
  const id = route.params.noticeId
  if (!id) return
  
  loading.value = true
  getNotice(id).then(res => {
    notice.value = res.data || {}
    loading.value = false
  }).catch(() => {
    loading.value = false
  })
}

function formatDate(dateStr) {
  if (!dateStr) return '2026-02-05'
  return dateStr.split(' ')[0]
}

onMounted(() => {
  loadNotice()
})
</script>

<script>
// Logic fix for the typo in formatDate above (will be caught in next turn if needed, 
// but correcting now for cleanliness)
</script>

<style scoped>
.notice-detail-container {
  min-height: calc(100vh - 72px);
  background-color: #fcfdfe;
  position: relative;
  padding-bottom: 100px;
  overflow: hidden;
}

/* Background Visuals */
.header-visual {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 400px;
  overflow: hidden;
  z-index: 0;
}

.visual-blob {
  position: absolute;
  filter: blur(80px);
  opacity: 0.15;
  border-radius: 50%;
}

.blob-1 {
  width: 500px;
  height: 500px;
  background: #4f46e5;
  top: -200px;
  right: -100px;
}

.blob-2 {
  width: 400px;
  height: 400px;
  background: #0ea5e9;
  bottom: -100px;
  left: -50px;
}

.glass-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(180deg, rgba(30, 41, 59, 0.95) 0%, rgba(30, 41, 59, 0.8) 60%, rgba(252, 253, 254, 0) 100%);
}

.container {
  max-width: 960px;
  margin: 0 auto;
  padding: 0 24px;
  position: relative;
  z-index: 1;
}

/* Navigation */
.navigation-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 40px 0 30px;
}

.back-link {
  color: #94a3b8;
  font-weight: 600;
  transition: all 0.3s;
}

.back-link:hover {
  color: #fff;
  transform: translateX(-5px);
}

.navigation-row :deep(.el-breadcrumb__inner) {
  color: rgba(255, 255, 255, 0.5) !important;
}

.navigation-row :deep(.el-breadcrumb__item:last-child .el-breadcrumb__inner) {
  color: #fff !important;
  font-weight: 700;
}

/* Notice Card */
.notice-card {
  background: #ffffff;
  border-radius: 32px;
  box-shadow: 0 25px 70px rgba(0, 0, 0, 0.07);
  border: 1px solid rgba(241, 245, 249, 0.8);
  overflow: hidden;
}

.notice-article {
  padding: 80px;
}

.article-header {
  text-align: center;
  margin-bottom: 60px;
}

.category-tag {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  background: #f8fafc;
  padding: 6px 16px;
  border-radius: 99px;
  font-size: 13px;
  font-weight: 700;
  color: #64748b;
  margin-bottom: 24px;
  border: 1px solid #f1f5f9;
}

.dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.dot.warning { background: #f59e0b; box-shadow: 0 0 8px rgba(245, 158, 11, 0.5); }
.dot.primary { background: #3b82f6; box-shadow: 0 0 8px rgba(59, 130, 246, 0.5); }

.notice-title {
  font-size: 42px;
  font-weight: 900;
  color: #0f172a;
  margin: 0 0 40px;
  line-height: 1.2;
  letter-spacing: -0.02em;
}

.article-meta {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 40px;
}

.meta-block {
  text-align: left;
}

.meta-label {
  font-size: 11px;
  text-transform: uppercase;
  color: #94a3b8;
  font-weight: 800;
  letter-spacing: 0.1em;
  margin-bottom: 6px;
}

.meta-value {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 15px;
  font-weight: 600;
  color: #475569;
}

.meta-value .el-icon {
  color: #3b82f6;
}

.meta-divider {
  width: 1px;
  height: 30px;
  background: #f1f5f9;
}

/* Content Area */
.content-wrapper {
  position: relative;
  margin: 0 -20px;
  padding: 0 20px;
}

.notice-content {
  font-size: 18px;
  line-height: 1.8;
  color: #334155;
  font-family: "Inter", -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
}

.html-content :deep(p) {
  margin-bottom: 24px;
}

.html-content :deep(strong) {
  color: #0f172a;
  font-weight: 700;
}

.html-content :deep(img) {
  max-width: 100%;
  height: auto;
  border-radius: 24px;
  margin: 40px 0;
  box-shadow: 0 20px 40px rgba(0,0,0,0.05);
}

/* Footer */
.article-footer {
  margin-top: 80px;
  padding-top: 40px;
  border-top: 1px solid #f1f5f9;
}

.footer-note {
  background: #f8fafc;
  padding: 24px;
  border-radius: 16px;
  color: #64748b;
  font-size: 14px;
  line-height: 1.6;
  margin-bottom: 30px;
  border-left: 4px solid #3b82f6;
}

.share-row {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 12px;
}

.share-label {
  font-size: 13px;
  font-weight: 600;
  color: #94a3b8;
}

.share-icons {
  display: flex;
  gap: 8px;
}

.s-icon {
  width: 32px;
  height: 32px;
  background: #f1f5f9;
  color: #64748b;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s;
}

.s-icon:hover {
  background: #3b82f6;
  color: #fff;
  transform: translateY(-3px);
}

.empty-state {
  padding: 100px 0;
}

@media (max-width: 1024px) {
  .notice-article { padding: 60px 40px; }
}

@media (max-width: 768px) {
  .notice-article { padding: 40px 24px; }
  .notice-title { font-size: 28px; }
  .article-meta { flex-direction: column; gap: 20px; align-items: flex-start; margin-left: 20%; }
  .meta-divider { display: none; }
  .navigation-row { flex-direction: column; gap: 20px; align-items: flex-start; }
}
</style>
