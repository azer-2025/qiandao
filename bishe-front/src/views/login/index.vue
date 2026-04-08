<template>
  <div class="login-wrapper">
    <!-- Abstract background -->
    <div class="bg-pattern"></div>
    <div class="bg-circles">
      <div class="circle c1"></div>
      <div class="circle c2"></div>
    </div>

    <div class="login-card animate__animated animate__zoomIn">
      <div class="login-inner">
        <!-- Logo & Title Area -->
        <header class="login-header">
          <div class="brand-badge">Campus+</div>
          <h1 class="main-title">{{ authMode === 'login' ? '账号登录' : '注册新用户' }}</h1>
          <p class="sub-title">让校园活动更有序，让积分更有价值</p>
        </header>

        <!-- Mode Switcher -->
        <div class="mode-tabs">
          <div 
            :class="['tab-btn', { active: authMode === 'login' }]" 
            @click="authMode = 'login'"
          >
            <span>登录系统</span>
          </div>
          <div 
            :class="['tab-btn', { active: authMode === 'register' }]" 
            @click="authMode = 'register'"
          >
            <span>加入我们</span>
          </div>
        </div>

        <main class="form-body">
          <transition name="fade-transform" mode="out-in">
            <!-- Login Form -->
            <el-form 
              v-if="authMode === 'login'" 
              key="login"
              :model="loginForm"
              class="active-form"
            >
              <el-form-item>
                <el-input 
                  v-model="loginForm.username" 
                  placeholder="请输入学工号" 
                  size="large"
                  prefix-icon="User"
                />
              </el-form-item>
              <el-form-item>
                <el-input 
                  v-model="loginForm.password" 
                  type="password" 
                  placeholder="请输入密码" 
                  size="large"
                  prefix-icon="Lock" 
                  show-password 
                />
              </el-form-item>
              <el-form-item>
                <div class="captcha-box">
                  <el-input 
                    v-model="loginForm.code" 
                    placeholder="图形验证码" 
                    size="large"
                    prefix-icon="Key" 
                  />
                  <div class="captcha-img-wrapper" @click="getCaptcha">
                    <img :src="captchaImg" alt="code" />
                  </div>
                </div>
              </el-form-item>
              <el-button type="primary" class="submit-btn" :loading="loading" @click="handleLogin">
                进入系统
              </el-button>
            </el-form>

            <!-- Register Form -->
            <el-form 
              v-else 
              key="register"
              :model="registerForm"
              class="active-form"
            >
              <el-form-item>
                <el-input 
                  v-model="registerForm.username" 
                  placeholder="学工号" 
                  size="large"
                  prefix-icon="User"
                />
              </el-form-item>
              <el-form-item>
                <el-input 
                  v-model="registerForm.password" 
                  type="password" 
                  placeholder="设置登录密码" 
                  size="large"
                  prefix-icon="Lock" 
                  show-password
                />
              </el-form-item>
              <el-form-item>
                <el-input 
                  v-model="registerForm.confirm" 
                  type="password" 
                  placeholder="再次确认密码" 
                  size="large"
                  prefix-icon="CircleCheck" 
                  show-password
                />
              </el-form-item>
              <el-form-item>
                <div class="captcha-box">
                  <el-input 
                    v-model="registerForm.code" 
                    placeholder="验证码" 
                    size="large"
                    prefix-icon="Key" 
                  />
                  <div class="captcha-img-wrapper" @click="getCaptcha">
                    <img :src="captchaImg" alt="code" />
                  </div>
                </div>
              </el-form-item>
              <el-button type="primary" class="submit-btn register-btn" :loading="loading" @click="handleRegister">
                完成注册
              </el-button>
            </el-form>
          </transition>
        </main>

        <footer class="login-footer">
          <p>© 2026 智慧校园活动系统 版权所有</p>
        </footer>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getCodeImg, register } from '@/api/login'
import useUserStore from '@/store/user'
import { ElMessage } from 'element-plus'
import { User, Lock, Key, CircleCheck } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const authMode = ref('login')
const loading = ref(false)
const captchaImg = ref('')

const loginForm = reactive({
  username: '',
  password: '',
  code: '',
  uuid: ''
})

const registerForm = reactive({
  username: '',
  password: '',
  confirm: '',
  code: '',
  uuid: ''
})

function getCaptcha() {
  getCodeImg().then(res => {
    captchaImg.value = "data:image/gif;base64," + res.img
    loginForm.uuid = res.uuid
    registerForm.uuid = res.uuid
  })
}

function handleLogin() {
  if (!loginForm.username || !loginForm.password || !loginForm.code) {
    ElMessage.warning('请填写完整信息')
    return
  }
  loading.value = true
  userStore.login(loginForm).then(() => {
    const redirect = typeof route.query.redirect === 'string' && route.query.redirect
      ? decodeURIComponent(route.query.redirect)
      : '/'
    router.push(redirect)
    ElMessage.success('登录成功')
  }).catch(() => {
    loading.value = false
    getCaptcha()
  })
}

function handleRegister() {
  if (!registerForm.username || !registerForm.password || !registerForm.code) {
    ElMessage.warning('请填写完整信息')
    return
  }
  if (registerForm.password !== registerForm.confirm) {
    ElMessage.warning('两次输入的密码不一致')
    return
  }
  loading.value = true
  register(registerForm).then(() => {
    ElMessage.success('注册成功，请登录')
    authMode.value = 'login'
    loading.value = false
    getCaptcha()
  }).catch(() => {
    loading.value = false
    getCaptcha()
  })
}

onMounted(() => {
  getCaptcha()
})
</script>

<style scoped>
/* Main Layout */
.login-wrapper {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f0f4f8;
  position: relative;
  padding: 20px;
  overflow: hidden;
}

/* Dynamic Background */
.bg-pattern {
  position: absolute;
  inset: 0;
  background-image: radial-gradient(#d1d5db 1px, transparent 1px);
  background-size: 40px 40px;
  opacity: 0.3;
}

.bg-circles {
  position: absolute;
  inset: 0;
  filter: blur(100px);
}

.circle {
  position: absolute;
  border-radius: 50%;
  opacity: 0.4;
}

.c1 { width: 600px; height: 600px; background: #409eff; top: -200px; left: -100px; }
.c2 { width: 500px; height: 500px; background: #67c23a; bottom: -100px; right: -100px; }

/* Login Card */
.login-card {
  width: 100%;
  max-width: 480px;
  background: #ffffff;
  border-radius: 24px;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.1);
  border: 1px solid rgba(255, 255, 255, 0.8);
  position: relative;
  z-index: 10;
  overflow: hidden;
}

.login-inner {
  padding: 50px 40px;
}

/* Header */
.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.brand-badge {
  display: inline-block;
  background: #409eff;
  color: #fff;
  font-weight: 800;
  font-size: 14px;
  padding: 4px 16px;
  border-radius: 99px;
  margin-bottom: 16px;
  box-shadow: 0 4px 10px rgba(64, 158, 255, 0.3);
}

.main-title {
  font-size: 32px;
  color: #1f2937;
  margin: 0 0 10px;
  font-weight: 800;
}

.sub-title {
  font-size: 14px;
  color: #6b7280;
  margin: 0;
}

/* Custom Tab Switcher */
.mode-tabs {
  display: flex;
  background: #f3f4f6;
  border-radius: 12px;
  padding: 4px;
  margin-bottom: 30px;
}

.tab-btn {
  flex: 1;
  text-align: center;
  padding: 12px 0;
  cursor: pointer;
  border-radius: 8px;
  font-size: 15px;
  font-weight: 600;
  color: #6b7280;
  transition: all 0.3s;
}

.tab-btn.active {
  background: #fff;
  color: #409eff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

/* Form Styles */
.active-form {
  margin-top: 10px;
}

:deep(.el-input__wrapper) {
  border-radius: 12px;
  box-shadow: 0 0 0 1px #e5e7eb inset;
  padding: 0 15px;
  transition: all 0.2s;
}

:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 2px #409eff inset !important;
}

:deep(.el-input__inner) {
  height: 50px;
  color: #1f2937;
  font-weight: 500;
}

:deep(.el-input__prefix-icon) {
  font-size: 18px;
  color: #9ca3af;
}

/* Captcha Area */
.captcha-box {
  display: flex;
  gap: 15px;
  width: 100%;
}

.captcha-img-wrapper {
  width: 130px;
  height: 52px;
  background: #f9fafb;
  border-radius: 12px;
  overflow: hidden;
  cursor: pointer;
  border: 1px solid #e5e7eb;
  flex-shrink: 0;
}

.captcha-img-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* Submit Button */
.submit-btn {
  width: 100%;
  height: 54px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 700;
  background: #409eff;
  border: none;
  margin-top: 10px;
  transition: all 0.3s;
}

.submit-btn:hover {
  background: #3b82f6;
  transform: translateY(-1px);
  box-shadow: 0 10px 20px rgba(64, 158, 255, 0.3);
}

.register-btn {
  background: #10b981;
}

.register-btn:hover {
  background: #059669;
  box-shadow: 0 10px 20px rgba(16, 185, 129, 0.3);
}

/* Footer */
.login-footer {
  text-align: center;
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #f3f4f6;
}

.login-footer p {
  font-size: 12px;
  color: #9ca3af;
}

/* Transitions */
.fade-transform-enter-active,
.fade-transform-leave-active {
  transition: all 0.3s;
}

.fade-transform-enter-from {
  opacity: 0;
  transform: translateY(10px);
}

.fade-transform-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}

@media (max-width: 480px) {
  .login-card {
    border-radius: 0;
    min-height: 100vh;
    display: flex;
    align-items: center;
  }
}
</style>
