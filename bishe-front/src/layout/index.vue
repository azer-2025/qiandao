<template>
  <div class="app-wrapper">
    <header class="topbar">
      <div class="brand" @click="$router.push('/')">
        <div class="brand-mark">Campus+</div>
        <div class="brand-text">
          <span class="brand-title">校园活动无纸化签到</span>
          <span class="brand-sub">Spring Boot · 积分 · 扫码</span>
        </div>
      </div>
      <nav class="nav">
        <router-link to="/index" class="nav-item">首页</router-link>
        <router-link to="/activity" class="nav-item">活动</router-link>
        <router-link to="/signin" class="nav-item">签到</router-link>
        <router-link to="/leaderboard" class="nav-item">排行榜</router-link>
        <router-link to="/user/profile" class="nav-item">个人中心</router-link>
      </nav>
      <div class="topbar-actions">
        <el-button v-if="token" type="danger" @click="handleLogout">退出登录</el-button>
        <el-button v-else type="primary" @click="$router.push('/login')">登录 / 注册</el-button>
      </div>
    </header>

    <main class="main-container">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import useUserStore from '@/store/user'
import { ElMessageBox } from 'element-plus'

const userStore = useUserStore()
const router = useRouter()
const token = computed(() => userStore.token)

function handleLogout() {
  ElMessageBox.confirm('确定注销并退出系统吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.logOut().then(() => {
      router.push('/login')
    })
  }).catch(() => {})
}
</script>

<style scoped>
.app-wrapper {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.topbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 40px;
  height: 72px;
  background: #fff;
  box-shadow: 0 2px 12px rgba(0,0,0,0.05);
  position: sticky;
  top: 0;
  z-index: 100;
}

.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
}

.brand-mark {
  background: #409EFF;
  color: #fff;
  padding: 4px 8px;
  border-radius: 6px;
  font-weight: 700;
  font-size: 18px;
}

.brand-text {
  display: flex;
  flex-direction: column;
}

.brand-title {
  font-weight: 600;
  font-size: 15px;
  color: #303133;
}

.brand-sub {
  font-size: 11px;
  color: #909399;
}

.nav {
  display: flex;
  gap: 30px;
}

.nav-item {
  text-decoration: none;
  color: #606266;
  font-size: 15px;
  font-weight: 500;
  transition: color 0.3s;
}

.nav-item:hover, .nav-item.router-link-active {
  color: #409EFF;
}

.main-container {
  flex: 1;
  background: #f5f7fa;
}
</style>
