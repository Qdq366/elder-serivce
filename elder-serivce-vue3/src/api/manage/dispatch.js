import request from '@/utils/request'

// 查询服务人员的派单与分发列表
export function listDispatch(query) {
  return request({
    url: '/manage/dispatch/list',
    method: 'get',
    params: query
  })
}

// 查询服务人员的派单与分发详细
export function getDispatch(id) {
  return request({
    url: '/manage/dispatch/' + id,
    method: 'get'
  })
}

// 新增服务人员的派单与分发
export function addDispatch(data) {
  return request({
    url: '/manage/dispatch',
    method: 'post',
    data: data
  })
}

// 修改服务人员的派单与分发
export function updateDispatch(data) {
  return request({
    url: '/manage/dispatch',
    method: 'put',
    data: data
  })
}

// 删除服务人员的派单与分发
export function delDispatch(id) {
  return request({
    url: '/manage/dispatch/' + id,
    method: 'delete'
  })
}

export function getUser101() {
  return request({
    url: '/manage/dispatch/Users101',
    method: 'get'
  })
}
