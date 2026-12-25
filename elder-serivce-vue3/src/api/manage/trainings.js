import request from '@/utils/request'

// 查询培训记录列表
export function listTrainings(query) {
  return request({
    url: '/manage/trainings/list',
    method: 'get',
    params: query
  })
}

// 查询培训记录详细
export function getTrainings(id) {
  return request({
    url: '/manage/trainings/' + id,
    method: 'get'
  })
}

// 新增培训记录
export function addTrainings(data) {
  return request({
    url: '/manage/trainings',
    method: 'post',
    data: data
  })
}

// 修改培训记录
export function updateTrainings(data) {
  return request({
    url: '/manage/trainings',
    method: 'put',
    data: data
  })
}

// 删除培训记录
export function delTrainings(id) {
  return request({
    url: '/manage/trainings/' + id,
    method: 'delete'
  })
}
