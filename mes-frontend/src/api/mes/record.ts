import request from '@/utils/request'

export interface ProductionRecord {
  id?: number
  recordNo: string
  orderId?: number
  orderNo?: string
  productName?: string
  productCode?: string
  processId?: number
  processName?: string
  processCode?: string
  producedQuantity?: number
  qualifiedQuantity?: number
  defectiveQuantity?: number
  qualifiedRate?: number
  equipmentId?: string
  equipmentName?: string
  operatorId?: string
  operatorName?: string
  startTime?: string
  endTime?: string
  actualTime?: number
  status?: string
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface RecordQueryParams {
  pageNum?: number
  pageSize?: number
  recordNo?: string
  orderNo?: string
  productName?: string
  processName?: string
  status?: string
}

export interface RecordCreateRequest {
  recordNo: string
  orderId?: number
  orderNo?: string
  productName?: string
  productCode?: string
  processId?: number
  processName?: string
  processCode?: string
  producedQuantity?: number
  qualifiedQuantity?: number
  defectiveQuantity?: number
  equipmentId?: string
  equipmentName?: string
  operatorId?: string
  operatorName?: string
  startTime?: string
  remark?: string
}

export interface RecordUpdateRequest {
  id: number
  recordNo?: string
  orderId?: number
  orderNo?: string
  productName?: string
  productCode?: string
  processId?: number
  processName?: string
  processCode?: string
  producedQuantity?: number
  qualifiedQuantity?: number
  defectiveQuantity?: number
  equipmentId?: string
  equipmentName?: string
  operatorId?: string
  operatorName?: string
  startTime?: string
  endTime?: string
  actualTime?: number
  status?: string
  remark?: string
}

export const getRecordList = (params: RecordQueryParams) => {
  return request.get('/api/mes/production/record/list', { params })
}

export const getRecordById = (id: number) => {
  return request.get(`/api/mes/production/record/${id}`)
}

export const getRecordByNo = (recordNo: string) => {
  return request.get(`/api/mes/production/record/no/${recordNo}`)
}

export const createRecord = (data: RecordCreateRequest) => {
  return request.post('/api/mes/production/record', data)
}

export const updateRecord = (data: RecordUpdateRequest) => {
  return request.put('/api/mes/production/record', data)
}

export const deleteRecord = (id: number) => {
  return request.delete(`/api/mes/production/record/${id}`)
}

export const completeRecord = (id: number) => {
  return request.put(`/api/mes/production/record/complete/${id}`)
}
