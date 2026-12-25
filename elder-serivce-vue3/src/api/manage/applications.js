import request from '@/utils/request'

// 查询应聘记录列表
export function listApplications(query) {
  return request({
    url: '/manage/applications/list',
    method: 'get',
    params: query
  })
}

// 查询应聘记录详细
export function getApplications(id) {
  return request({
    url: '/manage/applications/' + id,
    method: 'get'
  })
}

// 新增应聘记录
export function addApplications(data) {
  return request({
    url: '/manage/applications',
    method: 'post',
    data: data
  })
}

// 修改应聘记录
export function updateApplications(data) {
  return request({
    url: '/manage/applications',
    method: 'put',
    data: data
  })
}

// 删除应聘记录
export function delApplications(id) {
  return request({
    url: '/manage/applications/' + id,
    method: 'delete'
  })
}
