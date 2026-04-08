<template>
  <div class="signin-container">
    <div class="page-bg">
      <div class="circle c1"></div>
      <div class="circle c2"></div>
    </div>

    <div class="container main-content">
      <div class="header-area animate__animated animate__fadeInDown">
        <h2 class="title">无纸化扫码签到</h2>
        <p class="subtitle">支持 3 分钟动态二维码，手机扫码后自动完成签到并即时更新状态。</p>
      </div>

      <div class="signin-wrapper">
        <div class="signin-card animate__animated animate__fadeInLeft">
          <div class="card-header">
            <el-icon class="header-icon"><Cpu /></el-icon>
            <div class="header-text">
              <h3>签到终端</h3>
              <span>SIGN-IN TERMINAL</span>
            </div>
          </div>

          <div v-if="scanMode" :class="['scan-banner', scanStateClass]">
            <el-icon>
              <SuccessFilled v-if="scanState === 'success'" />
              <Warning v-else-if="scanState === 'error'" />
              <Connection v-else />
            </el-icon>
            <span>{{ scanMessage }}</span>
          </div>

          <el-form class="styled-form" label-position="top">
            <el-form-item label="活动 ID">
              <el-input
                v-model="signinForm.activityId"
                placeholder="请输入活动 ID"
                prefix-icon="Collection"
              />
            </el-form-item>

            <el-form-item label="手工签到码（可选）">
              <el-input
                v-model="signinForm.signCode"
                placeholder="扫码失败时可输入手工签到码"
                prefix-icon="Key"
              />
            </el-form-item>

            <el-form-item label="地理位置校验">
              <div class="location-box">
                <div class="location-inputs">
                  <el-input v-model="signinForm.latitude" placeholder="纬度" readonly>
                    <template #prefix>LAT</template>
                  </el-input>
                  <el-input v-model="signinForm.longitude" placeholder="经度" readonly>
                    <template #prefix>LNG</template>
                  </el-input>
                </div>
                <el-button
                  type="success"
                  class="loc-btn"
                  @click="handleGetLocation(false)"
                  :loading="locLoading"
                >
                  <el-icon><LocationInformation /></el-icon>
                  <span>{{ signinForm.latitude ? '更新位置' : '获取精准定位' }}</span>
                </el-button>
              </div>
            </el-form-item>

            <div class="action-area">
              <el-button
                type="primary"
                class="submit-btn"
                @click="handleSignin"
                :disabled="!token"
                :loading="submitting"
              >
                <el-icon><CircleCheckFilled /></el-icon>
                <span>立即提交签到</span>
              </el-button>
              <el-button
                class="scan-btn"
                @click="openCameraScanner"
                :disabled="!token || submitting"
              >
                <el-icon><Camera /></el-icon>
                <span>相机扫码签到</span>
              </el-button>
              <p v-if="!token" class="login-warning">
                <el-icon><Warning /></el-icon> 您尚未登录，请先登录系统
              </p>
            </div>
          </el-form>
        </div>

        <div class="info-side animate__animated animate__fadeInRight">
          <div class="scanner-visual qr-board">
            <div class="qr-header">
              <h4>动态二维码</h4>
              <el-button
                text
                type="primary"
                class="refresh-btn"
                @click="refreshTicketNow"
                :disabled="!canRenderQr || qrLoading"
              >
                <el-icon><Refresh /></el-icon>
                <span>立即刷新</span>
              </el-button>
            </div>

            <p v-if="isLocalQrOrigin" class="qr-origin-warning">
              当前扫码地址为 localhost，手机无法访问。请用电脑通过局域网 IP 打开前端，或配置 `VITE_QR_BASE_URL`。
            </p>
            <p v-else class="qr-origin-text">扫码地址：{{ qrBaseOrigin }}</p>

            <div v-if="!canRenderQr" class="qr-placeholder">
              <el-icon class="qr-icon"><FullScreen /></el-icon>
              <p>{{ qrPlaceholderText }}</p>
            </div>

            <div v-else class="qr-body" v-loading="qrLoading">
              <img v-if="qrDataUrl" :src="qrDataUrl" class="qr-image" alt="签到二维码" />
              <div v-else class="qr-empty">二维码生成中...</div>

              <div class="qr-meta">
                <p class="ticket-text">票据：{{ maskedTicket }}</p>
                <p class="countdown">
                  <el-icon><Timer /></el-icon>
                  <span>{{ qrCountdown }}s 后自动刷新</span>
                </p>
              </div>
            </div>
          </div>

          <div class="tips-container">
            <h3>签到指南</h3>
            <div class="tip-item">
              <div class="tip-num">01</div>
              <div class="tip-content">
                <h4>确认报名状态</h4>
                <p>只有已完成报名的用户，扫码后才能签到成功。</p>
              </div>
            </div>
            <div class="tip-item">
              <div class="tip-num">02</div>
              <div class="tip-content">
                <h4>3 分钟动态刷新</h4>
                <p>二维码每 3 分钟更新一次，过期票据会自动失效。</p>
              </div>
            </div>
            <div class="tip-item">
              <div class="tip-num">03</div>
              <div class="tip-content">
                <h4>扫码即签到</h4>
                <p>手机扫码打开页面后会自动提交签到并立刻更新状态。</p>
              </div>
            </div>
          </div>

          <div class="recent-stats">
            <div class="stat-box">
              <span class="val">3m</span>
              <span class="lab">动态刷新周期</span>
            </div>
            <div class="stat-box">
              <span class="val">&lt;2s</span>
              <span class="lab">扫码提交耗时</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <el-dialog
    v-model="scanDialogVisible"
    width="92%"
    class="scan-dialog"
    title="相机扫码签到"
    append-to-body
    @closed="closeCameraScanner"
  >
    <div class="scan-dialog-body">
      <p class="scan-dialog-tip">将活动现场二维码放入取景框，识别后会自动签到。</p>
      <div id="mobile-qr-reader" class="scan-reader"></div>
      <p v-if="scannerError" class="scan-error">{{ scannerError }}</p>
    </div>
  </el-dialog>
</template>

<script setup>
import { reactive, computed, ref, watch, onBeforeUnmount, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import QRCode from 'qrcode'
import { Html5Qrcode } from 'html5-qrcode'
import { signinActivity, getSigninTicket } from '@/api/app'
import useUserStore from '@/store/user'
import { ElMessage } from 'element-plus'
import {
  Cpu,
  Collection,
  Key,
  LocationInformation,
  CircleCheckFilled,
  FullScreen,
  Warning,
  Connection,
  SuccessFilled,
  Refresh,
  Timer,
  Camera
} from '@element-plus/icons-vue'

const SIGNIN_TICKET_INTERVAL_SECONDS = 180

const userStore = useUserStore()
const route = useRoute()
const router = useRouter()
const defaultOrigin = typeof window !== 'undefined' ? window.location.origin : ''
const configuredQrBaseUrl = String(import.meta.env.VITE_QR_BASE_URL || '').trim()

const token = computed(() => userStore.token)
const locLoading = ref(false)
const submitting = ref(false)
const qrLoading = ref(false)

const qrDataUrl = ref('')
const qrCountdown = ref(0)
const qrExpiresAt = ref(0)
const currentTicket = ref('')

let qrRefreshTimer = null
let qrCountdownTimer = null
let qrExpireRefreshPending = false
let html5QrScanner = null

const signinForm = reactive({
  activityId: '',
  signCode: '',
  latitude: '',
  longitude: ''
})

const scanState = ref('pending')
const scanMessage = ref('已识别二维码，正在准备自动签到...')
const autoSigninRunning = ref(false)
const autoSigninDone = ref(false)
const scanDialogVisible = ref(false)
const scannerError = ref('')
const scannerRunning = ref(false)

const scanActivityId = computed(() => getQueryText(route.query.activityId))
const scanTicket = computed(() => getQueryText(route.query.ticket))
const scanMode = computed(() => !!scanActivityId.value && !!scanTicket.value)

const canGenerateQr = computed(() => !!token.value && !!String(signinForm.activityId || '').trim())
const qrBaseOrigin = computed(() => resolveQrBaseOrigin(configuredQrBaseUrl || defaultOrigin))
const isLocalQrOrigin = computed(() => isLoopbackOrigin(qrBaseOrigin.value))
const canRenderQr = computed(() => canGenerateQr.value && !isLocalQrOrigin.value)

const qrPlaceholderText = computed(() => {
  if (!token.value) {
    return '请先登录后生成动态二维码'
  }
  if (isLocalQrOrigin.value) {
    return '当前页面是 localhost，手机无法访问。请改用局域网 IP 打开前端。'
  }
  return '请输入活动 ID，系统会每 3 分钟自动刷新二维码'
})

const maskedTicket = computed(() => {
  if (!currentTicket.value) {
    return '-'
  }
  if (currentTicket.value.length <= 10) {
    return currentTicket.value
  }
  return `${currentTicket.value.slice(0, 10)}...`
})

const scanStateClass = computed(() => {
  if (scanState.value === 'success') {
    return 'is-success'
  }
  if (scanState.value === 'error') {
    return 'is-error'
  }
  return 'is-pending'
})

watch(
  () => [scanActivityId.value, scanTicket.value],
  () => {
    if (scanActivityId.value && !signinForm.activityId) {
      signinForm.activityId = scanActivityId.value
    }
    if (scanMode.value) {
      triggerAutoSignin()
    }
  },
  { immediate: true }
)

watch(
  () => canRenderQr.value,
  (ready) => {
    if (ready) {
      startQrLoop()
    } else {
      stopQrLoop(true)
    }
  },
  { immediate: true }
)

watch(
  () => signinForm.activityId,
  (val, oldVal) => {
    if (val !== oldVal && canRenderQr.value) {
      refreshTicketNow()
    }
  }
)

onBeforeUnmount(() => {
  closeCameraScanner()
  stopQrLoop(false)
})

function getQueryText(value) {
  if (Array.isArray(value)) {
    return value[0] ? String(value[0]) : ''
  }
  return value ? String(value) : ''
}

function resolveQrBaseOrigin(raw) {
  const text = String(raw || '').trim()
  if (!text) {
    return ''
  }
  const source = /^https?:\/\//i.test(text) ? text : `http://${text}`
  try {
    const url = new URL(source)
    return `${url.protocol}//${url.host}`
  } catch (error) {
    return ''
  }
}

function isLoopbackOrigin(origin) {
  if (!origin) {
    return true
  }
  try {
    const host = new URL(origin).hostname
    return host === 'localhost' || host === '127.0.0.1' || host === '::1'
  } catch (error) {
    return true
  }
}

function getSecondsToExpire() {
  if (!qrExpiresAt.value) {
    return 0
  }
  const leftMs = qrExpiresAt.value - Date.now()
  return leftMs > 0 ? Math.ceil(leftMs / 1000) : 0
}

function startQrLoop() {
  stopQrLoop(false)
  refreshTicketNow()

  qrRefreshTimer = window.setInterval(() => {
    refreshTicketNow()
  }, SIGNIN_TICKET_INTERVAL_SECONDS * 1000)

  qrCountdownTimer = window.setInterval(() => {
    const seconds = getSecondsToExpire()
    qrCountdown.value = seconds
    if (seconds <= 0 && qrExpiresAt.value > 0 && !qrLoading.value && !qrExpireRefreshPending) {
      qrExpireRefreshPending = true
      refreshTicketNow().finally(() => {
        qrExpireRefreshPending = false
      })
    }
  }, 1000)
}

function stopQrLoop(resetView) {
  if (qrRefreshTimer) {
    clearInterval(qrRefreshTimer)
    qrRefreshTimer = null
  }
  if (qrCountdownTimer) {
    clearInterval(qrCountdownTimer)
    qrCountdownTimer = null
  }
  if (resetView) {
    qrDataUrl.value = ''
    qrExpiresAt.value = 0
    qrCountdown.value = 0
    currentTicket.value = ''
  }
  qrExpireRefreshPending = false
}

async function refreshTicketNow() {
  if (!canRenderQr.value || qrLoading.value) {
    return
  }

  const activityId = String(signinForm.activityId || '').trim()
  if (!activityId) {
    return
  }

  qrLoading.value = true
  try {
    const res = await getSigninTicket(activityId)
    const data = res.data || {}
    if (!data.ticket) {
      throw new Error('未获取到动态票据')
    }

    currentTicket.value = String(data.ticket)
    qrExpiresAt.value = Number(data.expiresAt || 0)
    qrCountdown.value = getSecondsToExpire()

    const href = router.resolve({
      path: '/signin',
      query: {
        activityId,
        ticket: currentTicket.value
      }
    }).href
    const qrText = `${qrBaseOrigin.value}${href}`

    qrDataUrl.value = await QRCode.toDataURL(qrText, {
      width: 220,
      margin: 1,
      errorCorrectionLevel: 'M',
      color: {
        dark: '#0f172a',
        light: '#ffffff'
      }
    })
  } catch (error) {
    qrDataUrl.value = ''
  } finally {
    qrLoading.value = false
  }
}

function parseScannedResult(text) {
  const raw = String(text || '').trim()
  if (!raw) {
    return null
  }
  try {
    const url = new URL(raw)
    const activityId = (url.searchParams.get('activityId') || '').trim()
    const ticket = (url.searchParams.get('ticket') || '').trim()
    if (activityId && ticket) {
      return { activityId, ticket }
    }
  } catch (error) {
    // ignore url parse error
  }
  if (raw.startsWith('SIGNIN|')) {
    const parts = raw.split('|')
    if (parts.length >= 3) {
      const activityId = String(parts[1] || '').trim()
      const ticket = String(parts[2] || '').trim()
      if (activityId && ticket) {
        return { activityId, ticket }
      }
    }
  }
  return null
}

function openCameraScanner() {
  scanDialogVisible.value = true
  nextTick(() => {
    startCameraScanner()
  })
}

async function closeCameraScanner() {
  if (!html5QrScanner) {
    scannerRunning.value = false
    return
  }
  try {
    if (scannerRunning.value) {
      await html5QrScanner.stop()
    }
  } catch (error) {
    // ignore stop error
  }
  try {
    await html5QrScanner.clear()
  } catch (error) {
    // ignore clear error
  }
  html5QrScanner = null
  scannerRunning.value = false
}

async function onScannerDecoded(decodedText) {
  const parsed = parseScannedResult(decodedText)
  if (!parsed) {
    scannerError.value = '二维码内容无法识别，请扫描活动动态二维码'
    return
  }
  signinForm.activityId = parsed.activityId
  scanDialogVisible.value = false
  await closeCameraScanner()
  await handleGetLocation(true)
  submitSigninWithTicket(parsed.ticket).catch(() => {})
}

async function startCameraScanner() {
  if (scannerRunning.value || !scanDialogVisible.value) {
    return
  }
  scannerError.value = ''
  try {
    html5QrScanner = new Html5Qrcode('mobile-qr-reader')
    await html5QrScanner.start(
      { facingMode: 'environment' },
      { fps: 10, qrbox: { width: 240, height: 240 } },
      (decodedText) => {
        onScannerDecoded(decodedText)
      },
      () => {}
    )
    scannerRunning.value = true
  } catch (error) {
    scannerError.value = '无法打开摄像头，请检查浏览器摄像头权限'
    scannerRunning.value = false
  }
}

async function submitSigninWithTicket(dynamicTicket = '') {
  const activityId = String(signinForm.activityId || '').trim()
  if (!activityId) {
    ElMessage.warning('请输入活动 ID')
    throw new Error('activityId empty')
  }

  const useTicket = String(dynamicTicket || '').trim()
  if (!useTicket && !signinForm.signCode) {
    ElMessage.warning('请输入签到码或扫码获取动态票据')
    throw new Error('signin code empty')
  }

  submitting.value = true
  try {
    await signinActivity(activityId, {
      signCode: useTicket ? undefined : signinForm.signCode,
      dynamicTicket: useTicket || undefined,
      latitude: signinForm.latitude ? Number(signinForm.latitude) : null,
      longitude: signinForm.longitude ? Number(signinForm.longitude) : null
    })

    ElMessage.success('签到成功，状态已更新')
    if (!useTicket) {
      signinForm.signCode = ''
    }
  } finally {
    submitting.value = false
  }
}

function handleSignin() {
  const ticketFromScan = signinForm.signCode ? '' : scanTicket.value
  submitSigninWithTicket(ticketFromScan).catch(() => {})
}

function handleGetLocation(silent) {
  if (!navigator.geolocation) {
    if (!silent) {
      ElMessage.error('当前浏览器不支持地理定位')
    }
    return Promise.resolve(false)
  }

  locLoading.value = true
  return new Promise((resolve) => {
    navigator.geolocation.getCurrentPosition(
      (pos) => {
        signinForm.latitude = pos.coords.latitude.toFixed(6)
        signinForm.longitude = pos.coords.longitude.toFixed(6)
        if (!silent) {
          ElMessage.success('已获取当前位置')
        }
        locLoading.value = false
        resolve(true)
      },
      () => {
        if (!silent) {
          ElMessage.error('无法获取位置，请检查浏览器定位权限')
        }
        locLoading.value = false
        resolve(false)
      },
      { enableHighAccuracy: true, timeout: 5000 }
    )
  })
}

async function triggerAutoSignin() {
  if (!scanMode.value || !token.value || autoSigninRunning.value || autoSigninDone.value) {
    return
  }

  autoSigninRunning.value = true
  scanState.value = 'pending'
  scanMessage.value = '已识别二维码，正在定位并提交签到...'

  if (!signinForm.activityId) {
    signinForm.activityId = scanActivityId.value
  }

  try {
    await handleGetLocation(true)
    await submitSigninWithTicket(scanTicket.value)
    scanState.value = 'success'
    scanMessage.value = '扫码签到成功，状态已更新'
    autoSigninDone.value = true

    router.replace({
      path: '/signin',
      query: {
        activityId: signinForm.activityId
      }
    })
  } catch (error) {
    scanState.value = 'error'
    scanMessage.value = '扫码签到失败，请重试或手工输入签到码'
  } finally {
    autoSigninRunning.value = false
  }
}
</script>

<style scoped>
.signin-container {
  position: relative;
  min-height: calc(100vh - 72px);
  background: #f0f4f8;
  overflow: hidden;
  padding: 60px 0;
}

.page-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

.circle {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  opacity: 0.4;
}

.c1 {
  width: 400px;
  height: 400px;
  background: #409eff;
  top: -100px;
  right: -100px;
}

.c2 {
  width: 300px;
  height: 300px;
  background: #67c23a;
  bottom: -50px;
  left: -50px;
}

.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 0 20px;
  position: relative;
  z-index: 1;
}

.header-area {
  text-align: center;
  margin-bottom: 50px;
}

.title {
  font-size: 36px;
  font-weight: 800;
  color: #2c3e50;
  margin-bottom: 12px;
}

.subtitle {
  font-size: 16px;
  color: #7f8c8d;
  max-width: 680px;
  margin: 0 auto;
}

.signin-wrapper {
  display: grid;
  grid-template-columns: 1.2fr 0.8fr;
  gap: 40px;
  align-items: stretch;
}

.signin-card {
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(10px);
  border-radius: 24px;
  padding: 40px;
  box-shadow: 0 20px 50px rgba(0, 0, 0, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.card-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 20px;
}

.header-icon {
  font-size: 32px;
  color: #409eff;
  background: rgba(64, 158, 255, 0.1);
  padding: 12px;
  border-radius: 12px;
}

.header-text h3 {
  font-size: 20px;
  margin: 0;
  color: #2c3e50;
}

.header-text span {
  font-size: 12px;
  color: #bdc3c7;
  letter-spacing: 2px;
}

.scan-banner {
  display: flex;
  align-items: center;
  gap: 8px;
  border-radius: 12px;
  padding: 10px 12px;
  margin-bottom: 18px;
  font-size: 13px;
  font-weight: 600;
}

.scan-banner.is-pending {
  background: #ecf5ff;
  color: #409eff;
}

.scan-banner.is-success {
  background: #f0f9eb;
  color: #67c23a;
}

.scan-banner.is-error {
  background: #fef0f0;
  color: #f56c6c;
}

.styled-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: #34495e;
  padding-bottom: 8px;
}

.styled-form :deep(.el-input__wrapper) {
  padding: 8px 15px;
  border-radius: 12px;
  background: #f8fafc;
  box-shadow: none !important;
  border: 1px solid #e2e8f0;
}

.styled-form :deep(.el-input__wrapper.is-focus) {
  border-color: #409eff;
  background: #fff;
}

.location-box {
  display: flex;
  flex-direction: column;
  gap: 12px;
  width: 100%;
}

.location-inputs {
  display: flex;
  gap: 12px;
}

.loc-btn {
  height: 44px;
  border-radius: 12px;
  font-weight: 600;
}

.action-area {
  margin-top: 40px;
}

.submit-btn {
  width: 100%;
  height: 56px;
  border-radius: 16px;
  font-size: 18px;
  font-weight: 700;
  letter-spacing: 1px;
  box-shadow: 0 10px 20px rgba(64, 158, 255, 0.3);
  transition: all 0.3s;
}

.submit-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 15px 30px rgba(64, 158, 255, 0.4);
}

.scan-btn {
  width: 100%;
  margin-top: 10px;
  height: 48px;
  border-radius: 14px;
  font-size: 16px;
  font-weight: 700;
  color: #0f766e;
  border: 1px solid #99f6e4;
  background: #f0fdfa;
}

.scan-btn:hover {
  border-color: #2dd4bf;
  color: #0f766e;
}

.login-warning {
  text-align: center;
  color: #e67e22;
  font-size: 14px;
  margin-top: 15px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
}

.info-side {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.scanner-visual {
  min-height: 300px;
  background: #ffffff;
  border-radius: 24px;
  box-shadow: 0 15px 30px rgba(0, 0, 0, 0.08);
  padding: 18px;
}

.qr-board {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.qr-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.qr-header h4 {
  margin: 0;
  font-size: 17px;
  color: #1f2937;
}

.refresh-btn {
  display: inline-flex;
  gap: 6px;
  align-items: center;
}

.qr-origin-text {
  margin: 0;
  font-size: 12px;
  color: #64748b;
  word-break: break-all;
}

.qr-origin-warning {
  margin: 0;
  font-size: 12px;
  color: #f56c6c;
  line-height: 1.5;
}

:deep(.scan-dialog .el-dialog__body) {
  padding-top: 8px;
}

.scan-dialog-body {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.scan-dialog-tip {
  margin: 0;
  font-size: 13px;
  color: #64748b;
}

.scan-reader {
  min-height: 280px;
  border-radius: 12px;
  overflow: hidden;
  border: 1px solid #e2e8f0;
}

.scan-error {
  margin: 0;
  font-size: 13px;
  color: #f56c6c;
}

.qr-placeholder {
  flex: 1;
  min-height: 230px;
  border: 1px dashed #d1d5db;
  border-radius: 16px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #94a3b8;
  padding: 20px;
  text-align: center;
}

.qr-icon {
  font-size: 52px;
  color: rgba(148, 163, 184, 0.7);
}

.qr-body {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
  min-height: 230px;
  justify-content: center;
}

.qr-image {
  width: 220px;
  height: 220px;
  border-radius: 10px;
  border: 1px solid #e2e8f0;
  background: #fff;
}

.qr-empty {
  min-height: 220px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #94a3b8;
}

.qr-meta {
  width: 100%;
  text-align: center;
}

.ticket-text {
  margin: 4px 0;
  font-size: 12px;
  color: #64748b;
  word-break: break-all;
}

.countdown {
  margin: 0;
  font-size: 12px;
  color: #2563eb;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}

.tips-container {
  background: #fff;
  padding: 30px;
  border-radius: 24px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.03);
}

.tips-container h3 {
  font-size: 20px;
  margin-bottom: 24px;
  color: #2c3e50;
}

.tip-item {
  display: flex;
  gap: 20px;
  margin-bottom: 24px;
}

.tip-item:last-child {
  margin-bottom: 0;
}

.tip-num {
  font-size: 24px;
  font-weight: 900;
  color: rgba(64, 158, 255, 0.25);
  line-height: 1;
}

.tip-content h4 {
  font-size: 16px;
  margin: 0 0 4px 0;
  color: #34495e;
}

.tip-content p {
  font-size: 13px;
  color: #95a5a6;
  margin: 0;
  line-height: 1.5;
}

.recent-stats {
  display: flex;
  gap: 20px;
}

.stat-box {
  flex: 1;
  background: #fff;
  padding: 20px;
  border-radius: 20px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.03);
}

.stat-box .val {
  display: block;
  font-size: 24px;
  font-weight: 800;
  color: #409eff;
}

.stat-box .lab {
  font-size: 12px;
  color: #95a5a6;
}

@media (max-width: 900px) {
  .signin-wrapper {
    grid-template-columns: 1fr;
  }

  .signin-container {
    padding: 40px 0;
  }

  .signin-card {
    padding: 28px;
  }

  .scanner-visual {
    min-height: 280px;
  }
}
</style>
