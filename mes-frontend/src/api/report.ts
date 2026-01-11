import request from '@/utils/request'

export function getProductionReport() {
  return request({
    url: '/api/mes/report/production',
    method: 'get'
  })
}

export function getQualityReport() {
  return request({
    url: '/api/mes/report/quality',
    method: 'get'
  })
}

export function getEquipmentReport() {
  return request({
    url: '/api/mes/report/equipment',
    method: 'get'
  })
}

export function getInspectionTypeStats() {
  return request({
    url: '/api/mes/report/inspection-type',
    method: 'get'
  })
}

export function getMonthlyQualifiedRate() {
  return request({
    url: '/api/mes/report/monthly-qualified-rate',
    method: 'get'
  })
}
