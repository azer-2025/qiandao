import { createWebHistory, createRouter } from 'vue-router'
import Layout from '@/layout/index.vue'

export const constantRoutes = [
  {
    path: '/login',
    component: () => import('@/views/login/index.vue'),
    hidden: true
  },
  {
    path: '',
    component: Layout,
    redirect: '/index',
    children: [
      {
        path: '/index',
        component: () => import('@/views/index.vue'),
        name: 'Index',
        meta: { title: '首页', icon: 'dashboard', affix: true }
      },
      {
        path: '/activity',
        component: () => import('@/views/activity/index.vue'),
        name: 'Activity',
        meta: { title: '活动', icon: 'activity' }
      },
      {
        path: '/signin',
        component: () => import('@/views/signin/index.vue'),
        name: 'Signin',
        meta: { title: '签到', icon: 'signin' }
      },
      {
        path: '/leaderboard',
        component: () => import('@/views/leaderboard/index.vue'),
        name: 'Leaderboard',
        meta: { title: '排行榜', icon: 'leaderboard' }
      },
      {
        path: '/user/profile',
        component: () => import('@/views/profile/index.vue'),
        name: 'Profile',
        meta: { title: '个人中心', icon: 'user' }
      },
      {
        path: '/notice/:noticeId',
        component: () => import('@/views/notice/index.vue'),
        name: 'NoticeDetail',
        meta: { title: '公告详情' },
        hidden: true
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes: constantRoutes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  }
})

export default router
