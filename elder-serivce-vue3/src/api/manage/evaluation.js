import request from '@/utils/request'

// 查询满意度评价提交列表
export function listEvaluation(query) {
  return request({
    url: '/manage/evaluation/list',
    method: 'get',
    params: query
  })
}

// 查询满意度评价提交详细
export function getEvaluation(id) {
  return request({
    url: '/manage/evaluation/' + id,
    method: 'get'
  })
}

// 新增满意度评价提交
export function addEvaluation(data) {
  return request({
    url: '/manage/evaluation',
    method: 'post',
    data: data
  })
}

// 修改满意度评价提交
export function updateEvaluation(data) {
  return request({
    url: '/manage/evaluation',
    method: 'put',
    data: data
  })
}

// 删除满意度评价提交
export function delEvaluation(id) {
  return request({
    url: '/manage/evaluation/' + id,
    method: 'delete'
  })
}
