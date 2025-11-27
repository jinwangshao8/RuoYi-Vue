import request from '@/utils/request'

// 查询PDF管理列表
export function listPdf(query) {
  return request({
    url: '/system/pdf/list',
    method: 'get',
    params: query
  })
}

// 查询PDF管理详细
export function getPdf(pdfId) {
  return request({
    url: '/system/pdf/' + pdfId,
    method: 'get'
  })
}

// 根据PDF主键查询图片列表
export function getImages(pdfId) {
  return request({
    url: '/system/pdf/images/' + pdfId,
    method: 'get'
  })
}

// 新增PDF管理
export function addPdf(data) {
  return request({
    url: '/system/pdf',
    method: 'post',
    data: data
  })
}

// 修改PDF管理
export function updatePdf(data) {
  return request({
    url: '/system/pdf',
    method: 'put',
    data: data
  })
}

// 删除PDF管理
export function delPdf(pdfId) {
  return request({
    url: '/system/pdf/' + pdfId,
    method: 'delete'
  })
}

// 导出PDF管理
export function exportPdf(query) {
  return request({
    url: '/system/pdf/export',
    method: 'post',
    params: query
  })
}
