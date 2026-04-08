import request from '@/utils/request'

// 查询活动列表
export function listActivity(query) {
  return request({
    url: '/study/activity/list',
    method: 'get',
    params: query
  })
}

// 查询活动详细
export function getActivity(activityId) {
  return request({
    url: '/study/activity/' + activityId,
    method: 'get'
  })
}

// 新增活动
export function addActivity(data) {
  return request({
    url: '/study/activity',
    method: 'post',
    data: data
  })
}

// 修改活动
export function updateActivity(data) {
  return request({
    url: '/study/activity',
    method: 'put',
    data: data
  })
}

// 删除活动
export function delActivity(activityId) {
  return request({
    url: '/study/activity/' + activityId,
    method: 'delete'
  })
}

// 审核活动
export function auditActivity(data) {
  return request({
    url: '/study/activity/audit',
    method: 'put',
    data: data
  })
}

// 推荐活动
export function recommendActivity(activityId, recommend) {
  return request({
    url: '/study/activity/' + activityId + '/recommend/' + recommend,
    method: 'put'
  })
}
