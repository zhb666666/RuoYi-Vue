import request from '@/utils/request'

// 查询订单列表
export function listOrder(query) {
  return request({
    url: '/takeout/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrder(id) {
  return request({
    url: '/takeout/order/' + id,
    method: 'get'
  })
}

// 修改订单状态
export function updateOrder(data) {
  return request({
    url: '/takeout/order',
    method: 'put',
    data: data
  })
}
