<template>
  <div class="profile-container">
    <!-- Immersive Header Banner -->
    <div class="profile-banner">
      <div class="banner-overlay"></div>
      <div class="container header-content animate__animated animate__fadeIn">
        <div class="user-main-info">
          <div class="avatar-wrapper">
            <el-avatar 
              :size="120" 
              :src="avatarUrl" 
              class="main-avatar" 
              @click="$refs.avatarInput.click()"
            >
              {{ profile.nickName ? profile.nickName.slice(0, 1) : "U" }}
            </el-avatar>
            <div class="avatar-edit-icon"><el-icon><CameraFilled /></el-icon></div>
            <input type="file" ref="avatarInput" style="display: none" accept="image/*" @change="onAvatarFileChange" />
          </div>
          <div class="user-text">
            <h1 class="user-name">{{ profile.nickName || profile.userName }}</h1>
            <div class="user-badges">
              <span class="badge id-badge"><el-icon><Postcard /></el-icon> {{ profile.userName }}</span>
              <span class="badge dept-badge"><el-icon><School /></el-icon> {{ profile.deptName || '在校学生' }}</span>
            </div>
          </div>
        </div>
        
        <div class="header-stats">
          <div class="stat-card animate__animated animate__fadeInUp" style="animation-delay: 0.1s">
            <div class="s-icon purple"><el-icon><Calendar /></el-icon></div>
            <div class="s-info">
              <span class="s-val">{{ profile.signupCount || 0 }}</span>
              <span class="s-lab">已报名</span>
            </div>
          </div>
          <div class="stat-card animate__animated animate__fadeInUp" style="animation-delay: 0.2s">
            <div class="s-icon green"><el-icon><CircleCheck /></el-icon></div>
            <div class="s-info">
              <span class="s-val">{{ profile.signinCount || 0 }}</span>
              <span class="s-lab">已签到</span>
            </div>
          </div>
          <div class="stat-card animate__animated animate__fadeInUp" style="animation-delay: 0.3s">
            <div class="s-icon gold"><el-icon><Trophy /></el-icon></div>
            <div class="s-info">
              <span class="s-val">{{ profile.totalPoints || 0 }}</span>
              <span class="s-lab">当前积分</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="container main-layout">
      <!-- Tabs Section -->
      <div class="tabs-wrapper animate__animated animate__fadeInUp">
        <el-tabs v-model="activeTab" class="custom-tabs">
          <!-- 1. Signups Tab -->
          <el-tab-pane name="signups">
            <template #label>
              <span class="tab-label"><el-icon><List /></el-icon> 报名计划</span>
            </template>
            <div class="tab-pane-content">
              <div class="filter-row">
                <el-input 
                  v-model="signupsQuery.activityTitle" 
                  placeholder="搜索活动标题..." 
                  prefix-icon="Search"
                  class="search-input"
                  clearable
                  @change="handleQuery"
                />
                <el-select v-model="signupsQuery.status" placeholder="状态筛选" class="status-select" @change="handleQuery">
                  <el-option label="全部状态" value="" />
                  <el-option label="已报名" value="0" />
                  <el-option label="已取消" value="1" />
                </el-select>
                <el-button type="primary" @click="handleQuery" icon="Search">立即查询</el-button>
              </div>

              <el-table :data="signups" class="styled-table" v-loading="loadingSignups">
                <el-table-column prop="activityId" label="活动ID" width="100">
                  <template #default="scope">
                    <span class="activity-id-text">{{ scope.row.activityId }}</span>
                  </template>
                </el-table-column>
                <el-table-column prop="activityTitle" label="活动主题" min-width="220">
                  <template #default="scope">
                    <span class="table-title">{{ scope.row.activityTitle }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="举办时间" width="280">
                  <template #default="scope">
                    <div class="time-col">
                      <el-icon><Timer /></el-icon>
                      <span>{{ formatTime(scope.row.activityStartTime) }}</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="activityLocation" label="地点" width="160" />
                <el-table-column prop="signCode" label="签到码" width="120">
                  <template #default="scope">
                    <span class="sign-code-text">{{ scope.row.signCode || '-' }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="当前状态" width="120">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === '1' ? 'info' : 'success'" effect="light" round>
                      {{ scope.row.status === '1' ? '已取消' : '已报名' }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="快捷操作" width="120" fixed="right" align="center">
                  <template #default="scope">
                    <el-button 
                      v-if="scope.row.status !== '1'" 
                      type="danger" 
                      link 
                      icon="Delete"
                      @click="handleCancel(scope.row.signupId)"
                    >取消</el-button>
                  </template>
                </el-table-column>
              </el-table>
              
              <div class="pagination-area">
                <el-pagination
                  background
                  layout="prev, pager, next"
                  :total="signupsTotal"
                  :page-size="signupsQuery.pageSize"
                  v-model:current-page="signupsQuery.pageNum"
                  @current-change="loadSignups"
                />
              </div>
            </div>
          </el-tab-pane>

          <!-- 2. Warnings Tab -->
          <el-tab-pane name="warnings">
            <template #label>
              <span class="tab-label"><el-icon><Warning /></el-icon> 预警历史</span>
            </template>
            <div class="tab-pane-content">
              <div class="warning-alert">
                <el-alert 
                  title="信用积分提醒" 
                  type="warning" 
                  description="系统会自动记录迟到或异常签到情况。良好的签到习惯将为您赢得更多校园荣誉积分。" 
                  show-icon 
                  :closable="false" 
                />
              </div>
              <el-table :data="warnings" class="styled-table">
                <el-table-column prop="activityTitle" label="涉及活动" />
                <el-table-column label="发生时间" width="220">
                  <template #default="scope">{{ formatTime(scope.row.signinTime) }}</template>
                </el-table-column>
                <el-table-column label="异常类型" width="150">
                  <template #default="scope">
                    <el-tag type="danger" effect="dark">{{ scope.row.status === '1' ? '活动迟到' : '异常签到' }}</el-tag>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </el-tab-pane>

          <!-- 3. Settings Tab -->
          <el-tab-pane name="settings">
            <template #label>
              <span class="tab-label"><el-icon><Setting /></el-icon> 资料设置</span>
            </template>
            <div class="tab-pane-content settings-layout">
              <div class="settings-card info-edit">
                <h3><el-icon><User /></el-icon> 基本资料</h3>
                <el-form :model="profileDetail" label-position="top" class="compact-form">
                  <el-row :gutter="24">
                    <el-col :span="12">
                      <el-form-item label="显示昵称">
                        <el-input v-model="profileDetail.nickName" placeholder="给自己起个好听的名字" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="性别">
                        <el-radio-group v-model="profileDetail.sex">
                          <el-radio label="0">男生</el-radio>
                          <el-radio label="1">女生</el-radio>
                          <el-radio label="2">保密</el-radio>
                        </el-radio-group>
                      </el-form-item>
                    </el-col>
                  </el-row>
                  <el-row :gutter="24">
                    <el-col :span="12">
                      <el-form-item label="绑定手机">
                        <el-input v-model="profileDetail.phonenumber" placeholder="请输入 11 位手机号" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="电子邮箱">
                        <el-input v-model="profileDetail.email" placeholder="example@edu.com" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                  <el-button type="primary" size="large" @click="handleUpdateProfile" class="save-btn">同步更新资料</el-button>
                </el-form>
              </div>

              <div class="settings-card security-edit">
                <h3><el-icon><Lock /></el-icon> 安全验证</h3>
                <el-form :model="passwordForm" label-position="top" class="compact-form">
                  <el-form-item label="原登录密码">
                    <el-input type="password" v-model="passwordForm.oldPassword" show-password />
                  </el-form-item>
                  <el-form-item label="设置新密码">
                    <el-input type="password" v-model="passwordForm.newPassword" show-password />
                  </el-form-item>
                  <el-form-item label="确认新密码">
                    <el-input type="password" v-model="passwordForm.confirm" show-password />
                  </el-form-item>
                  <el-button type="warning" size="large" @click="handleUpdatePassword" class="save-btn">修改安全密码</el-button>
                </el-form>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { getProfile, getSignups, cancelSignup, getWarnings } from '@/api/app'
import { getUserProfile, updateUserProfile, updateUserPassword, uploadAvatar } from '@/api/user'
import { ElMessage, ElMessageBox } from 'element-plus'
import useUserStore from '@/store/user'
import { 
  CameraFilled, Postcard, School, Calendar, CircleCheck, Trophy, 
  List, Warning, Setting, Search, Timer, User, Lock, Delete 
} from '@element-plus/icons-vue'

const userStore = useUserStore()
const activeTab = ref('signups')
const profile = ref({})
const profileDetail = reactive({
  nickName: '',
  phonenumber: '',
  email: '',
  sex: '2',
  avatar: ''
})

const signups = ref([])
const signupsTotal = ref(0)
const loadingSignups = ref(false)
const signupsQuery = reactive({
  pageNum: 1,
  pageSize: 10,
  status: '',
  activityTitle: ''
})

const warnings = ref([])
const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirm: ''
})

const selectedAvatar = ref(null)
const avatarUrl = computed(() => {
  if (!profileDetail.avatar) return ''
  if (profileDetail.avatar.startsWith('http')) return profileDetail.avatar
  return (import.meta.env.VITE_APP_BASE_API || '') + profileDetail.avatar
})

function loadProfile() {
  getProfile().then(res => {
    profile.value = res.data
  })
}

function loadProfileDetail() {
  getUserProfile().then(res => {
    const user = res.data
    profileDetail.nickName = user.nickName
    profileDetail.phonenumber = user.phonenumber
    profileDetail.email = user.email
    profileDetail.sex = user.sex
    profileDetail.avatar = user.avatar
  })
}

function loadSignups() {
  loadingSignups.value = true
  getSignups(signupsQuery).then(res => {
    signups.value = res.rows || []
    signupsTotal.value = res.total || 0
    loadingSignups.value = false
  })
}

function handleQuery() {
  signupsQuery.pageNum = 1
  loadSignups()
}

function handleCancel(id) {
  ElMessageBox.confirm('确定要取消报名吗？此操作不可逆。', '系统提示', { 
    type: 'warning',
    confirmButtonText: '确定取消',
    cancelButtonText: '点错了'
  }).then(() => {
    cancelSignup(id).then(() => {
      ElMessage.success('已取消该活动的报名')
      loadSignups()
      loadProfile()
    })
  })
}

function loadWarnings() {
  getWarnings().then(res => {
    warnings.value = res.data || []
  })
}

function handleUpdateProfile() {
  updateUserProfile(profileDetail).then(() => {
    ElMessage.success('个人资料同步成功')
    loadProfileDetail()
    loadProfile()
  })
}

function handleUpdatePassword() {
  if (!passwordForm.oldPassword || !passwordForm.newPassword) {
    ElMessage.warning('请输入完整的密码项')
    return
  }
  if (passwordForm.newPassword !== passwordForm.confirm) {
    ElMessage.warning('两次输入的新密码不匹配')
    return
  }
  updateUserPassword(passwordForm.oldPassword, passwordForm.newPassword).then(() => {
    ElMessage.success('登录密码已更新')
    passwordForm.oldPassword = ''
    passwordForm.newPassword = ''
    passwordForm.confirm = ''
  })
}

function onAvatarFileChange(e) {
  selectedAvatar.value = e.target.files[0]
  if (selectedAvatar.value) {
    handleUploadAvatar()
  }
}

function handleUploadAvatar() {
  if (!selectedAvatar.value) return
  const formData = new FormData()
  formData.append('avatarfile', selectedAvatar.value)
  uploadAvatar(formData).then(res => {
    ElMessage.success('新头像上传成功')
    profileDetail.avatar = res.imgUrl
    userStore.avatar = res.imgUrl
    selectedAvatar.value = null
  })
}

function formatTime(value) {
  if (!value) return '暂无'
  return String(value).replace('T', ' ').slice(0, 16)
}

onMounted(() => {
  loadProfile()
  loadProfileDetail()
  loadSignups()
  loadWarnings()
})
</script>

<style scoped>
.profile-container {
  min-height: calc(100vh - 72px);
  background: #f8fafc;
  padding-bottom: 60px;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

/* Header Banner */
.profile-banner {
  height: 320px;
  background: linear-gradient(135deg, #4f46e5 0%, #0ea5e9 100%);
  position: relative;
  display: flex;
  align-items: flex-end;
  padding-bottom: 40px;
  margin-bottom: 120px;
}

.banner-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-image: radial-gradient(circle at 20% 50%, rgba(255,255,255,0.1) 0%, transparent 40%);
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  width: 100%;
}

.user-main-info {
  display: flex;
  align-items: center;
  gap: 24px;
  z-index: 1;
}

.avatar-wrapper {
  position: relative;
  width: 120px;
  height: 120px;
  margin-bottom: -100px;
}

.main-avatar {
  border: 4px solid #fff;
  box-shadow: 0 10px 25px rgba(0,0,0,0.1);
  cursor: pointer;
  transition: transform 0.3s;
}

.main-avatar:hover {
  transform: scale(1.05);
}

.avatar-edit-icon {
  position: absolute;
  bottom: 5px;
  right: 5px;
  background: #409EFF;
  color: #fff;
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 2px solid #fff;
  pointer-events: none;
}

.user-text {
  color: #fff;
}

.user-name {
  font-size: 32px;
  font-weight: 800;
  margin: 0 0 10px;
  text-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.user-badges {
  display: flex;
  gap: 12px;
}

.badge {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 4px 12px;
  background: rgba(255,255,255,0.2);
  backdrop-filter: blur(4px);
  border-radius: 99px;
  font-size: 13px;
}

.header-stats {
  display: flex;
  gap: 20px;
  margin-bottom: -80px;
}

.stat-card {
  background: #fff;
  padding: 20px 24px;
  border-radius: 20px;
  box-shadow: 0 10px 25px rgba(0,0,0,0.05);
  display: flex;
  align-items: center;
  gap: 16px;
  min-width: 160px;
}

.s-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
}

.purple { background: #f3e8ff; color: #a855f7; }
.green { background: #dcfce7; color: #22c55e; }
.gold { background: #fef3c7; color: #f59e0b; }

.s-info {
  display: flex;
  flex-direction: column;
}

.s-val {
  font-size: 24px;
  font-weight: 800;
  color: #1e293b;
}

.s-lab {
  font-size: 12px;
  color: #94a3b8;
}

/* Layout */
.main-layout {
  position: relative;
  z-index: 1;
}

.tabs-wrapper {
  background: #fff;
  border-radius: 24px;
  padding: 30px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.02);
}

.tab-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
}

.tab-pane-content {
  padding: 24px 0;
}

/* Table Style */
.filter-row {
  display: flex;
  gap: 15px;
  margin-bottom: 25px;
}

.search-input { width: 300px; }
.status-select { width: 140px; }

.styled-table :deep(.el-table__header-wrapper) th {
  background: #f8fafc;
  color: #64748b;
  font-weight: 700;
}

.table-title {
  font-weight: 700;
  color: #1e293b;
}

.activity-id-text {
  font-family: monospace;
  color: #94a3b8;
  font-weight: 600;
}

.sign-code-text {
  font-family: monospace;
  font-weight: 700;
  color: #409EFF;
  background: rgba(64, 158, 255, 0.1);
  padding: 2px 8px;
  border-radius: 4px;
}

.time-col {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #64748b;
}

.pagination-area {
  margin-top: 30px;
  display: flex;
  justify-content: center;
}

/* Warnings */
.warning-alert {
  margin-bottom: 24px;
}

/* Settings */
.settings-layout {
  display: grid;
  grid-template-columns: 1.2fr 0.8fr;
  gap: 40px;
}

.settings-card {
  background: #f8fafc;
  padding: 30px;
  border-radius: 20px;
  border: 1px solid #f1f5f9;
}

.settings-card h3 {
  display: flex;
  align-items: center;
  gap: 10px;
  margin: 0 0 24px;
  font-size: 18px;
  color: #1e293b;
}

.compact-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: #475569;
}

.save-btn {
  width: 100%;
  margin-top: 10px;
}

@media (max-width: 1024px) {
  .header-content { flex-direction: column; align-items: center; gap: 40px; text-align: center; }
  .user-main-info { flex-direction: column; }
  .avatar-wrapper { margin-bottom: 0; }
  .profile-banner { height: 400px; padding-bottom: 120px; }
  .header-stats { margin-bottom: 0; }
  .settings-layout { grid-template-columns: 1fr; }
}
</style>