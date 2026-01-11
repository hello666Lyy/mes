import request from '@/utils/request'

export interface EquipmentRunRecord {
  id?: number
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  runDate: string
  startTime?: string
  endTime?: string
  runDuration?: number
  runStatus?: string
  productionQuantity?: number
  energyConsumption?: number
  operator?: string
  abnormalDescription?: string
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface RunRecordQueryParams {
  pageNum?: number
  pageSize?: number
  equipmentId?: number
  runDate?: string
  runStatus?: string
}

export interface RunRecordCreateRequest {
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  runDate: string
  startTime?: string
  endTime?: string
  runDuration?: number
  runStatus?: string
  productionQuantity?: number
  energyConsumption?: number
  operator?: string
  abnormalDescription?: string
  remark?: string
}

export interface RunRecordUpdateRequest {
  id: number
  equipmentId?: number
  equipmentCode?: string
  equipmentName?: string
  runDate?: string
  startTime?: string
  endTime?: string
  runDuration?: number
  runStatus?: string
  productionQuantity?: number
  energyConsumption?: number
  operator?: string
  abnormalDescription?: string
  remark?: string
}

export const getRunRecordList = (params: RunRecordQueryParams) => {
  return request.get('/api/mes/equipment/run-record/list', { params })
}

export const getRunRecordById = (id: number) => {
  return request.get(`/api/mes/equipment/run-record/${id}`)
}

export const createRunRecord = (data: RunRecordCreateRequest) => {
  return request.post('/api/mes/equipment/run-record', data)
}

export const updateRunRecord = (data: RunRecordUpdateRequest) => {
  return request.put('/api/mes/equipment/run-record', data)
}

export const deleteRunRecord = (id: number) => {
  return request.delete(`/api/mes/equipment/run-record/${id}`)
}
