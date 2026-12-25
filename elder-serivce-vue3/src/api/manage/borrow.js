import request from '@/utils/request'

// 查询物资借还列表
export function listBorrow(query) {
  return request({
    url: '/manage/borrow/list',
    method: 'get',
    params: query
  })
}

// 查询物资借还详细
export function getBorrow(id) {
  return request({
    url: '/manage/borrow/' + id,
    method: 'get'
  })
}

// 新增物资借还
export function addBorrow(data) {
  return request({
    url: '/manage/borrow',
    method: 'post',
    data: data
  })
}

// 修改物资借还
export function updateBorrow(data) {
  return request({
    url: '/manage/borrow',
    method: 'put',
    data: data
  })
}

// 删除物资借还
export function delBorrow(id) {
  return request({
    url: '/manage/borrow/' + id,
    method: 'delete'
  })
}
