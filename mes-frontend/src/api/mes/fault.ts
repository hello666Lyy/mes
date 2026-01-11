import request from '@/utils/request'

export interface EquipmentFault {
  id?: number
  faultNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  faultTime: string
  faultDescription?: string
  faultLevel?: string
  faultType?: string
  reportPerson?: string
  reportTime?: string
  repairPerson?: string
  repairStartTime?: string
  repairEndTime?: string
  repairContent?: string
  repairResult?: string
  downtime?: number
  repairCost?: number
  partsUsed?: string
  faultCause?: string
  preventiveMeasures?: string
  remark?: string
  createTime?: string
  updateTime?: string
  createBy?: string
  updateBy?: string
}

export interface FaultQueryParams {
  pageNum?: number
  pageSize?: number
  faultNo?: string
  equipmentId?: number
  faultLevel?: string
  repairResult?: string
}

export interface FaultCreateRequest {
  faultNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  faultTime: string
  faultDescription?: string
  faultLevel?: string
  faultType?: string
  reportPerson?: string
  reportTime?: string
  repairPerson?: string
  repairStartTime?: string
  repairEndTime?: string
  repairContent?: string
  repairResult?: string
  downtime?: number
  repairCost?: number
  partsUsed?: string
  faultCause?: string
  preventiveMeasures?: string
  remark?: string
}

export interface FaultUpdateRequest {
  id: number
  faultNo?: string
  equipmentId?: number
  equipmentCode?: string
  equipmentName?: string
  faultTime?: string
  faultDescription?: string
  faultLevel?: string
  faultType?: string
  reportPerson?: string
  reportTime?: string
  repairPerson?: string
  repairStartTime?: string
  repairEndTime?: string
  repairContent?: string
  repairResult?: string
  downtime?: number
  repairCost?: number
  partsUsed?: string
  faultCause?: string
  preventiveMeasures?: string
  remark?: string
}

export const getFaultList = (params: FaultQueryParams) => {
  return request.get('/api/mes/equipment/fault/list', { params })
}

export const getFaultById = (id: number) => {
  return request.get(`/api/mes/equipment/fault/${id}`)
}

export const getFaultByNo = (faultNo: string) => {
  return request.get(`/api/mes/equipment/fault/no/${faultNo}`)
}

export const createFault = (data: FaultCreateRequest) => {
  return request.post('/api/mes/equipment/fault', data)
}

export const updateFault = (data: FaultUpdateRequest) => {
  return request.put('/api/mes/equipment/fault', data)
}

export const deleteFault = (id: number) => {
  return request.delete(`/api/mes/equipment/fault/${id}`)
}

export const startRepair = (id: number) => {
  return request.put(`/api/mes/equipment/fault/start/${id}`)
}

export const completeRepair = (id: number) => {
  return request.put(`/api/mes/equipment/fault/complete/${id}`)
}
