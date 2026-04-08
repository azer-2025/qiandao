import request from '@/utils/request'

// 查询活动分类列表
export function listCategory(query) {
  return request({
    url: '/study/category/list',
    method: 'get',
    params: query
  })
}

// 查询活动分类详细
export function getCategory(categoryId) {
  return request({
    url: '/study/category/' + categoryId,
    method: 'get'
  })
}

// 新增活动分类
export function addCategory(data) {
  return request({
    url: '/study/category',
    method: 'post',
    data: data
  })
}

// 修改活动分类
export function updateCategory(data) {
  return request({
    url: '/study/category',
    method: 'put',
    data: data
  })
}

// 删除活动分类
export function delCategory(categoryId) {
  return request({
    url: '/study/category/' + categoryId,
    method: 'delete'
  })
}
