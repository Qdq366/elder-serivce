import request from '@/utils/request'

// 查询老人健康状况登记列表
export function listElderhealth(query) {
  return request({
    url: '/manage/elderhealth/list',
    method: 'get',
    params: query
  })
}

// 查询老人健康状况登记详细
export function getElderhealth(id) {
  return request({
    url: '/manage/elderhealth/' + id,
    method: 'get'
  })
}

// 新增老人健康状况登记
export function addElderhealth(data) {
  return request({
    url: '/manage/elderhealth',
    method: 'post',
    data: data
  })
}

// 修改老人健康状况登记
export function updateElderhealth(data) {
  return request({
    url: '/manage/elderhealth',
    method: 'put',
    data: data
  })
}

// 删除老人健康状况登记
export function delElderhealth(id) {
  return request({
    url: '/manage/elderhealth/' + id,
    method: 'delete'
  })
}
