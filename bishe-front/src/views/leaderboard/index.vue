<template>
  <div class="leaderboard-container">
    <div class="header-bg"></div>
    
    <div class="container main-content">
      <div class="header-section animate__animated animate__fadeInDown">
        <h2 class="page-title">
          <el-icon class="title-icon"><Trophy /></el-icon>
          积分荣誉榜
        </h2>
        <p class="page-subtitle">见证每一次积极参与，向全校积分先锋致敬</p>
      </div>

      <!-- Top 3 Podium -->
      <div class="podium-section animate__animated animate__fadeInUp">
        <div v-for="winner in topThree" :key="winner.userId" :class="['podium-card', `rank-${winner.rank}`]">
          <div class="crown" v-if="winner.rank === 1">
            <svg viewBox="0 0 24 24"><path fill="currentColor" d="M5,16L3,5L8.5,10L12,4L15.5,10L21,5L19,16H5M19,19A1,1 0 0,1 18,20H6A1,1 0 0,1 5,19V18H19V19Z" /></svg>
          </div>
          <div class="avatar-wrapper">
            <el-avatar :size="winner.rank === 1 ? 100 : 80" :src="getAvatar(winner.avatar)" class="winner-avatar">
              {{ winner.nickName ? winner.nickName.slice(0, 1) : 'U' }}
            </el-avatar>
            <div class="rank-badge">{{ winner.rank }}</div>
          </div>
          <div class="winner-info">
            <h3 class="winner-name">{{ winner.nickName || winner.userName }}</h3>
            <span class="winner-dept">{{ winner.deptName || '在校学生' }}</span>
            <div class="winner-score">
              <span class="score-num">{{ winner.totalPoints || 0 }}</span>
              <span class="score-unit">PTS</span>
            </div>
          </div>
          <div class="podium-base"></div>
        </div>
      </div>

      <div class="content-grid">
        <!-- List Side -->
        <div class="list-side animate__animated animate__fadeInLeft">
          <div class="glass-card list-card">
            <div class="list-header">
              <span class="h-rank">排名</span>
              <span class="h-user">先锋信息</span>
              <span class="h-count">签到次数</span>
              <span class="h-pts">当前积分</span>
            </div>
            <div class="list-body">
              <div v-for="(row, index) in restList" :key="row.userId" class="list-row">
                <div class="row-rank">{{ index + 4 }}</div>
                <div class="row-user">
                  <el-avatar :size="40" :src="getAvatar(row.avatar)" class="row-avatar">
                    {{ row.nickName ? row.nickName.slice(0, 1) : 'U' }}
                  </el-avatar>
                  <div class="row-u-info">
                    <span class="row-u-name">{{ row.nickName || row.userName }}</span>
                    <span class="row-u-dept">{{ row.deptName || '在校学生' }}</span>
                  </div>
                </div>
                <div class="row-count">
                  <el-tag size="small" type="success" effect="plain">{{ row.signCount || 0 }} 次签到</el-tag>
                </div>
                <div class="row-pts">{{ row.totalPoints || 0 }}</div>
              </div>
              <div v-if="leaderboard.length === 0" class="empty-state">
                <el-empty description="荣誉榜单准备中..." />
              </div>
            </div>
          </div>
        </div>

        <!-- Rules Side -->
        <div class="rules-side animate__animated animate__fadeInRight">
          <div class="glass-card info-card">
            <h3><el-icon><InfoFilled /></el-icon> 积分获取规则</h3>
            <div class="rule-items">
              <div class="rule-item">
                <div class="r-icon r-blue"><el-icon><EditPen /></el-icon></div>
                <div class="r-text">
                  <h4>活动报名</h4>
                  <p>成功报名并审核通过，单次奖励 <strong>+1</strong> 积分。</p>
                </div>
              </div>
              <div class="rule-item">
                <div class="r-icon r-green"><el-icon><CircleCheck /></el-icon></div>
                <div class="r-text">
                  <h4>准时签到</h4>
                  <p>按时到场并扫码，获得对应活动 <strong>全额</strong> 积分。</p>
                </div>
              </div>
              <div class="rule-item">
                <div class="r-icon r-orange"><el-icon><Star /></el-icon></div>
                <div class="r-text">
                  <h4>勤奋先锋</h4>
                  <p>连续签到 5 次，额外赠送 <strong>+10</strong> 荣誉积分。</p>
                </div>
              </div>
            </div>
          </div>

          <div class="glass-card stat-card">
            <div class="stat-inner">
              <el-icon class="stat-icon"><Histogram /></el-icon>
              <div class="stat-text">
                <span class="stat-lab">全校总积分累计</span>
                <span class="stat-val">{{ totalPoints.toLocaleString() }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { getLeaderboard } from '@/api/app'
import { Trophy, InfoFilled, EditPen, CircleCheck, Star, Histogram } from '@element-plus/icons-vue'

const leaderboard = ref([])
const totalPoints = ref(0)
const API_BASE = import.meta.env.VITE_APP_BASE_API || ''

const topThree = computed(() => {
  const list = [...leaderboard.value]
  const result = [null, null, null] // [index 1(Silver), index 0(Gold), index 2(Bronze)]
  
  if (list[0]) result[1] = { ...list[0], rank: 1 }
  if (list[1]) result[0] = { ...list[1], rank: 2 }
  if (list[2]) result[2] = { ...list[2], rank: 3 }
  
  return result.filter(item => item !== null)
})

const restList = computed(() => {
  return leaderboard.value.slice(3)
})

function loadLeaderboard() {
  getLeaderboard(20).then(res => {
    leaderboard.value = res.data || []
    totalPoints.value = res.totalPoints || 0
  })
}

function getAvatar(path) {
  if (!path) return ''
  if (path.startsWith('http')) return path
  return API_BASE + path
}

onMounted(() => {
  loadLeaderboard()
})
</script>

<style scoped>
.leaderboard-container {
  min-height: calc(100vh - 72px);
  background-color: #f8fafc;
  position: relative;
  overflow-x: hidden;
  padding-bottom: 80px;
}

.header-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 380px;
  background: linear-gradient(135deg, #1e293b 0%, #334155 100%);
  z-index: 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  position: relative;
  z-index: 1;
}

.header-section {
  padding: 60px 0 40px;
  text-align: center;
  color: #fff;
}

.page-title {
  font-size: 42px;
  font-weight: 800;
  margin: 0 0 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 15px;
}

.title-icon {
  color: #fbbf24;
  filter: drop-shadow(0 0 10px rgba(251, 191, 36, 0.4));
}

.page-subtitle {
  font-size: 18px;
  opacity: 0.8;
  letter-spacing: 1px;
}

/* Podium */
.podium-section {
  display: flex;
  align-items: flex-end;
  justify-content: center;
  gap: 30px;
  margin-bottom: 60px;
}

.podium-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  position: relative;
  width: 220px;
}

.rank-2 { order: 1; }
.rank-1 { order: 2; margin-bottom: 40px; }
.rank-3 { order: 3; }

.crown {
  color: #fbbf24;
  width: 40px;
  position: absolute;
  top: -45px;
  filter: drop-shadow(0 0 5px rgba(251, 191, 36, 0.5));
}

.avatar-wrapper {
  position: relative;
  margin-bottom: 20px;
}

.winner-avatar {
  border: 4px solid #fff;
  box-shadow: 0 10px 25px rgba(0,0,0,0.15);
  background: #409EFF;
}

.rank-1 .winner-avatar { border-color: #fbbf24; }
.rank-2 .winner-avatar { border-color: #cbd5e1; }
.rank-3 .winner-avatar { border-color: #d97706; }

.rank-badge {
  position: absolute;
  bottom: -5px;
  right: -5px;
  width: 32px;
  height: 32px;
  background: #fff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 900;
  font-size: 18px;
  box-shadow: 0 4px 10px rgba(0,0,0,0.1);
}

.rank-1 .rank-badge { background: #fbbf24; color: #fff; }
.rank-2 .rank-badge { background: #cbd5e1; color: #475569; }
.rank-3 .rank-badge { background: #d97706; color: #fff; }

.winner-info {
  text-align: center;
  background: #fff;
  padding: 20px;
  border-radius: 20px 20px 0 0;
  width: 100%;
  box-shadow: 0 -10px 20px rgba(0,0,0,0.05);
}

.winner-name {
  margin: 0 0 5px;
  font-size: 18px;
  color: #1e293b;
}

.winner-dept {
  font-size: 12px;
  color: #64748b;
  display: block;
  margin-bottom: 12px;
}

.winner-score {
  display: flex;
  align-items: baseline;
  justify-content: center;
  gap: 4px;
}

.score-num {
  font-size: 24px;
  font-weight: 800;
  color: #409EFF;
}

.rank-1 .score-num { color: #f59e0b; }

.score-unit {
  font-size: 12px;
  font-weight: 700;
  color: #94a3b8;
}

.podium-base {
  width: 100%;
  border-radius: 0 0 12px 12px;
  box-shadow: 0 10px 20px rgba(0,0,0,0.05);
}

.rank-1 .podium-base { height: 120px; background: linear-gradient(180deg, #fff 0%, #fef3c7 100%); }
.rank-2 .podium-base { height: 80px; background: linear-gradient(180deg, #fff 0%, #f1f5f9 100%); }
.rank-3 .podium-base { height: 60px; background: linear-gradient(180deg, #fff 0%, #ffedd5 100%); }

/* Content Grid */
.content-grid {
  display: grid;
  grid-template-columns: 1fr 340px;
  gap: 40px;
}

.glass-card {
  background: #fff;
  border-radius: 24px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.03);
  overflow: hidden;
}

/* List Side */
.list-header {
  display: flex;
  padding: 20px 30px;
  background: #f8fafc;
  border-bottom: 1px solid #f1f5f9;
  color: #64748b;
  font-weight: 700;
  font-size: 14px;
}

.h-rank { width: 80px; text-align: center; }
.h-user { flex: 1; }
.h-count { width: 120px; text-align: center; }
.h-pts { width: 120px; text-align: right; }

.list-row {
  display: flex;
  align-items: center;
  padding: 16px 30px;
  border-bottom: 1px solid #f8fafc;
  transition: all 0.2s;
}

.list-row:hover {
  background: #fdfdfd;
  transform: scale(1.01);
}

.row-rank {
  width: 80px;
  text-align: center;
  font-weight: 800;
  color: #94a3b8;
  font-size: 18px;
}

.row-user {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 15px;
}

.row-u-info {
  display: flex;
  flex-direction: column;
}

.row-u-name {
  font-weight: 700;
  color: #1e293b;
}

.row-u-dept {
  font-size: 12px;
  color: #94a3b8;
}

.row-count {
  width: 120px;
  display: flex;
  justify-content: center;
}

.row-pts {
  width: 120px;
  text-align: right;
  font-weight: 800;
  font-size: 18px;
  color: #334155;
}

/* Rules Side */
.info-card {
  padding: 30px;
  margin-bottom: 30px;
}

.info-card h3 {
  display: flex;
  align-items: center;
  gap: 10px;
  margin: 0 0 25px;
  font-size: 18px;
  color: #1e293b;
}

.rule-items {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.rule-item {
  display: flex;
  gap: 15px;
}

.r-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
}

.r-blue { background: rgba(64,158,255,0.1); color: #409EFF; }
.r-green { background: rgba(103,194,58,0.1); color: #67C23A; }
.r-orange { background: rgba(230,162,60,0.1); color: #E6A23C; }

.r-text h4 {
  margin: 0 0 4px;
  font-size: 15px;
  color: #334155;
}

.r-text p {
  font-size: 13px;
  color: #64748b;
  margin: 0;
  line-height: 1.5;
}

.stat-card {
  padding: 24px;
  background: linear-gradient(135deg, #409EFF 0%, #3a8ee6 100%);
  color: #fff;
}

.stat-inner {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  font-size: 40px;
  opacity: 0.3;
}

.stat-text {
  display: flex;
  flex-direction: column;
}

.stat-lab {
  font-size: 13px;
  opacity: 0.8;
}

.stat-val {
  font-size: 28px;
  font-weight: 800;
}

@media (max-width: 1024px) {
  .content-grid { grid-template-columns: 1fr; }
  .podium-section { transform: scale(0.85); margin-bottom: 20px; }
}

@media (max-width: 768px) {
  .podium-section { flex-direction: column; align-items: center; }
  .rank-1 { order: 1; margin-bottom: 0; }
  .rank-2 { order: 2; }
  .rank-3 { order: 3; }
  .podium-card { width: 100%; max-width: 300px; }
  .podium-base { height: 40px !important; }
}
</style>