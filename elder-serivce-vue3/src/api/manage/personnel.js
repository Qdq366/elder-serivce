import request from '@/utils/request'

// 查询服务人员登记列表
export function listPersonnel(query) {
  return request({
    url: '/manage/personnel/list',
    method: 'get',
    params: query
  })
}

// 查询服务人员登记详细
export function getPersonnel(id) {
  return request({
    url: '/manage/personnel/' + id,
    method: 'get'
  })
}

// 新增服务人员登记
export function addPersonnel(data) {
  return request({
    url: '/manage/personnel',
    method: 'post',
    data: data
  })
}

// 修改服务人员登记
export function updatePersonnel(data) {
  return request({
    url: '/manage/personnel',
    method: 'put',
    data: data
  })
}

// 删除服务人员登记
export function delPersonnel(id) {
  return request({
    url: '/manage/personnel/' + id,
    method: 'delete'
  })
}
