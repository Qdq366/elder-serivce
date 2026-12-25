import request from '@/utils/request'

// 查询招聘信息列表
export function listRecruitments(query) {
  return request({
    url: '/manage/recruitments/list',
    method: 'get',
    params: query
  })
}

// 查询招聘信息详细
export function getRecruitments(id) {
  return request({
    url: '/manage/recruitments/' + id,
    method: 'get'
  })
}

// 新增招聘信息
export function addRecruitments(data) {
  return request({
    url: '/manage/recruitments',
    method: 'post',
    data: data
  })
}

// 修改招聘信息
export function updateRecruitments(data) {
  return request({
    url: '/manage/recruitments',
    method: 'put',
    data: data
  })
}

// 删除招聘信息
export function delRecruitments(id) {
  return request({
    url: '/manage/recruitments/' + id,
    method: 'delete'
  })
}
