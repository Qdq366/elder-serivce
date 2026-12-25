import request from '@/utils/request'

// 查询老人家属联系人信息列表
export function listContact(query) {
  return request({
    url: '/manage/contact/list',
    method: 'get',
    params: query
  })
}

// 查询老人家属联系人信息详细
export function getContact(id) {
  return request({
    url: '/manage/contact/' + id,
    method: 'get'
  })
}

// 新增老人家属联系人信息
export function addContact(data) {
  return request({
    url: '/manage/contact',
    method: 'post',
    data: data
  })
}

// 修改老人家属联系人信息
export function updateContact(data) {
  return request({
    url: '/manage/contact',
    method: 'put',
    data: data
  })
}

// 删除老人家属联系人信息
export function delContact(id) {
  return request({
    url: '/manage/contact/' + id,
    method: 'delete'
  })
}
