import request from '@/utils/request'

// 查询签到积分记录列表
export function listSignin(query) {
  return request({
    url: '/study/signin/list',
    method: 'get',
    params: query
  })
}

// 查询签到积分记录详细
export function getSignin(signinId) {
  return request({
    url: '/study/signin/' + signinId,
    method: 'get'
  })
}

// 积分调整
export function adjustSignin(data) {
  return request({
    url: '/study/signin/adjust',
    method: 'put',
    data: data
  })
}
