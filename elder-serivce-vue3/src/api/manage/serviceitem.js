import request from '@/utils/request'

// 查询可预约的服务项目维护列表
export function listServiceitem(query) {
  return request({
    url: '/manage/serviceitem/list',
    method: 'get',
    params: query
  })
}

// 查询可预约的服务项目维护详细
export function getServiceitem(id) {
  return request({
    url: '/manage/serviceitem/' + id,
    method: 'get'
  })
}

// 新增可预约的服务项目维护
export function addServiceitem(data) {
  return request({
    url: '/manage/serviceitem',
    method: 'post',
    data: data
  })
}

// 修改可预约的服务项目维护
export function updateServiceitem(data) {
  return request({
    url: '/manage/serviceitem',
    method: 'put',
    data: data
  })
}

// 删除可预约的服务项目维护
export function delServiceitem(id) {
  return request({
    url: '/manage/serviceitem/' + id,
    method: 'delete'
  })
}
