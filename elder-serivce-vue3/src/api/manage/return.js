import request from '@/utils/request'

// 查询物资借还明细记录列表
export function listReturn(query) {
  return request({
    url: '/manage/return/list',
    method: 'get',
    params: query
  })
}

// 查询物资借还明细记录详细
export function getReturn(id) {
  return request({
    url: '/manage/return/' + id,
    method: 'get'
  })
}

// 新增物资借还明细记录
export function addReturn(data) {
  return request({
    url: '/manage/return',
    method: 'post',
    data: data
  })
}

// 修改物资借还明细记录
export function updateReturn(data) {
  return request({
    url: '/manage/return',
    method: 'put',
    data: data
  })
}

// 删除物资借还明细记录
export function delReturn(id) {
  return request({
    url: '/manage/return/' + id,
    method: 'delete'
  })
}


// 归还物资
export function returnMaterial(id) {
  return request({
    url: '/manage/return/returnMaterial/' + id,
    method: 'put'
  })
}