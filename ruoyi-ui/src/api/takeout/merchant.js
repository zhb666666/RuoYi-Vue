import request from '@/utils/request'

// 查询商家管理列表
export function listMerchant(query) {
  return request({
    url: '/takeout/merchant/list',
    method: 'get',
    params: query
  })
}

// 查询商家管理详细
export function getMerchant(merchantId) {
  return request({
    url: '/takeout/merchant/' + merchantId,
    method: 'get'
  })
}

// 新增商家管理
export function addMerchant(data) {
  return request({
    url: '/takeout/merchant',
    method: 'post',
    data: data
  })
}

// 修改商家管理
export function updateMerchant(data) {
  return request({
    url: '/takeout/merchant',
    method: 'put',
    data: data
  })
}

// 删除商家管理
export function delMerchant(merchantId) {
  return request({
    url: '/takeout/merchant/' + merchantId,
    method: 'delete'
  })
}
