import request from '@/utils/request'

// 查询服务预约申请与记录列表
export function listReservation(query) {
  return request({
    url: '/manage/reservation/list',
    method: 'get',
    params: query
  })
}

// 查询服务预约申请与记录详细
export function getReservation(id) {
  return request({
    url: '/manage/reservation/' + id,
    method: 'get'
  })
}

// 新增服务预约申请与记录
export function addReservation(data) {
  return request({
    url: '/manage/reservation',
    method: 'post',
    data: data
  })
}

// 修改服务预约申请与记录
export function updateReservation(data) {
  return request({
    url: '/manage/reservation',
    method: 'put',
    data: data
  })
}

// 删除服务预约申请与记录
export function delReservation(id) {
  return request({
    url: '/manage/reservation/' + id,
    method: 'delete'
  })
}

export function insertReserveAudit(data) {
  return request({
    url: '/manage/reservation/insertReserveAudit',
    method: 'post',
    data: data
  })
}
