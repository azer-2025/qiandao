import request from '@/utils/request'

// 获取仪表盘统计数据
export function getStatistics() {
  return request({
    url: '/system/dashboard/statistics',
    method: 'get'
  })
}
