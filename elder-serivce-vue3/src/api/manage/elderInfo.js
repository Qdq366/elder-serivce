import request from '@/utils/request'


// 查询老人基本信息档案列表
export function listElderInfo(query) {
  return request({
    url: '/manage/elderInfo/list',
    method: 'get',
    params: query
  })
}

// 查询老人基本信息档案详细
export function getElderInfo(id) {
  return request({
    url: '/manage/elderInfo/' + id,
    method: 'get'
  })
}

// 新增老人基本信息档案
export function addElderInfo(data) {
  return request({
    url: '/manage/elderInfo',
    method: 'post',
    data: data
  })
}

// 修改老人基本信息档案
export function updateElderInfo(data) {
  return request({
    url: '/manage/elderInfo',
    method: 'put',
    data: data
  })
}

// 删除老人基本信息档案
export function delElderInfo(id) {
  return request({
    url: '/manage/elderInfo/' + id,
    method: 'delete'
  })
}

export function getElderList() {
  return request({
    url: '/manage/elderInfo/elderList',
    method: 'get'
  })
}

export function getRelationList() {
  return request({
    url: '/manage/elderInfo/relationList',
    method: 'get'
  })
}
