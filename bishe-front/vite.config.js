import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': path.resolve(__dirname, './src')
    }
  },
  server: {
    proxy: {
      // 这里的正则需要小心，不要拦截了页面的 GET /login
      // 我们可以通过限制只代理 /api 开头的，或者具体的 API 路径
      // 由于 RuoYi 默认后端没有 /api 前缀，我们只能尽量精确匹配
      '^/(app|captchaImage|register|logout|system|profile)': {
        target: 'http://localhost:8080',
        changeOrigin: true
      },
      // 登录接口通常是 POST /login，但页面也是 /login
      // 我们通过配置只代理特定的路径，或者在前端统一加前缀
      // 这里我们把 login 挪出来，确保不拦截 GET /login 页面
      '/login': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        bypass: function (req, res, proxyOptions) {
          if (req.method === 'GET' && req.headers.accept.indexOf('text/html') !== -1) {
            return '/index.html';
          }
        }
      }
    }
  }
})
