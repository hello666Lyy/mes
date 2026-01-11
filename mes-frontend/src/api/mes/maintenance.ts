import request from '@/utils/request'

export interface EquipmentMaintenance {
  id?: number
  maintenanceNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  maintenanceType: string
  maintenanceDate: string
  maintenanceContent?: string
  maintenancePerson?: string
  maintenanceResult?: string
  cost?: number
  partsUsed?: string
  nextMaintenanceDate?: string
  remark?: string
  createTime?: string
  updateTime?: string
  createBy?: string
  updateBy?: string
}

export interface MaintenanceQueryParams {
  pageNum?: number
  pageSize?: number
  maintenanceNo?: string
  equipmentId?: number
  maintenanceType?: string
  maintenanceResult?: string
}

export interface MaintenanceCreateRequest {
  maintenanceNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  maintenanceType: string
  maintenanceDate: string
  maintenanceContent?: string
  maintenancePerson?: string
  maintenanceResult?: string
  cost?: number
  partsUsed?: string
  nextMaintenanceDate?: string
  remark?: string
}

export interface MaintenanceUpdateRequest {
  id: number
  maintenanceNo?: string
  equipmentId?: number
  equipmentCode?: string
  equipmentName?: string
  maintenanceType?: string
  maintenanceDate?: string
  maintenanceContent?: string
  maintenancePerson?: string
  maintenanceResult?: string
  cost?: number
  partsUsed?: string
  nextMaintenanceDate?: string
  remark?: string
}

export const getMaintenanceList = (params: MaintenanceQueryParams) => {
  return request.get('/api/mes/equipment/maintenance/list', { params })
}

export const getMaintenanceById = (id: number) => {
  return request.get(`/api/mes/equipment/maintenance/${id}`)
}

export const getMaintenanceByNo = (maintenanceNo: string) => {
  return request.get(`/api/mes/equipment/maintenance/no/${maintenanceNo}`)
}

export const createMaintenance = (data: MaintenanceCreateRequest) => {
  return request.post('/api/mes/equipment/maintenance', data)
}

export const updateMaintenance = (data: MaintenanceUpdateRequest) => {
  return request.put('/api/mes/equipment/maintenance', data)
}

export const deleteMaintenance = (id: number) => {
  return request.delete(`/api/mes/equipment/maintenance/${id}`)
}

export const completeMaintenance = (id: number) => {
  return request.put(`/api/mes/equipment/maintenance/complete/${id}`)
}
