import request from '@/utils/request'

// 查询服务人员填写的服务执行详情列表
export function listExecution(query) {
  return request({
    url: '/manage/execution/list',
    method: 'get',
    params: query
  })
}

// 查询服务人员填写的服务执行详情详细
export function getExecution(id) {
  return request({
    url: '/manage/execution/' + id,
    method: 'get'
  })
}

// 新增服务人员填写的服务执行详情
export function addExecution(data) {
  return request({
    url: '/manage/execution',
    method: 'post',
    data: data
  })
}

// 修改服务人员填写的服务执行详情
export function updateExecution(data) {
  return request({
    url: '/manage/execution',
    method: 'put',
    data: data
  })
}

// 删除服务人员填写的服务执行详情
export function delExecution(id) {
  return request({
    url: '/manage/execution/' + id,
    method: 'delete'
  })
}
