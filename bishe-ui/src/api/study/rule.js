import request from '@/utils/request'

// 查询积分规则列表
export function listRule(query) {
  return request({
    url: '/study/rule/list',
    method: 'get',
    params: query
  })
}

// 查询积分规则详细
export function getRule(ruleId) {
  return request({
    url: '/study/rule/' + ruleId,
    method: 'get'
  })
}

// 新增积分规则
export function addRule(data) {
  return request({
    url: '/study/rule',
    method: 'post',
    data: data
  })
}

// 修改积分规则
export function updateRule(data) {
  return request({
    url: '/study/rule',
    method: 'put',
    data: data
  })
}

// 删除积分规则
export function delRule(ruleId) {
  return request({
    url: '/study/rule/' + ruleId,
    method: 'delete'
  })
}
