import request from '@/utils/request'

export interface Equipment {
  id?: number
  equipmentCode: string
  equipmentName: string
  equipmentType?: string
  model?: string
  manufacturer?: string
  manufactureDate?: string
  purchaseDate?: string
  installationDate?: string
  serialNumber?: string
  location?: string
  departmentId?: number
  departmentName?: string
  responsiblePerson?: string
  status?: string
  maintenanceCycle?: number
  lastMaintenanceDate?: string
  nextMaintenanceDate?: string
  ratedPower?: number
  ratedVoltage?: string
  ratedCurrent?: string
  equipmentValue?: number
  depreciationYears?: number
  remark?: string
  createTime?: string
  updateTime?: string
  createBy?: string
  updateBy?: string
}

export interface EquipmentQueryParams {
  pageNum?: number
  pageSize?: number
  equipmentCode?: string
  equipmentName?: string
  equipmentType?: string
  status?: string
}

export interface EquipmentCreateRequest {
  equipmentCode: string
  equipmentName: string
  equipmentType?: string
  model?: string
  manufacturer?: string
  manufactureDate?: string
  purchaseDate?: string
  installationDate?: string
  serialNumber?: string
  location?: string
  departmentId?: number
  departmentName?: string
  responsiblePerson?: string
  status?: string
  maintenanceCycle?: number
  lastMaintenanceDate?: string
  nextMaintenanceDate?: string
  ratedPower?: number
  ratedVoltage?: string
  ratedCurrent?: string
  equipmentValue?: number
  depreciationYears?: number
  remark?: string
}

export interface EquipmentUpdateRequest {
  id: number
  equipmentCode?: string
  equipmentName?: string
  equipmentType?: string
  model?: string
  manufacturer?: string
  manufactureDate?: string
  purchaseDate?: string
  installationDate?: string
  serialNumber?: string
  location?: string
  departmentId?: number
  departmentName?: string
  responsiblePerson?: string
  status?: string
  maintenanceCycle?: number
  lastMaintenanceDate?: string
  nextMaintenanceDate?: string
  ratedPower?: number
  ratedVoltage?: string
  ratedCurrent?: string
  equipmentValue?: number
  depreciationYears?: number
  remark?: string
}

export const getEquipmentList = (params: EquipmentQueryParams) => {
  return request.get('/api/mes/equipment/list', { params })
}

export const getEquipmentById = (id: number) => {
  return request.get(`/api/mes/equipment/${id}`)
}

export const getEquipmentByCode = (equipmentCode: string) => {
  return request.get(`/api/mes/equipment/code/${equipmentCode}`)
}

export const createEquipment = (data: EquipmentCreateRequest) => {
  return request.post('/api/mes/equipment', data)
}

export const updateEquipment = (data: EquipmentUpdateRequest) => {
  return request.put('/api/mes/equipment', data)
}

export const deleteEquipment = (id: number) => {
  return request.delete(`/api/mes/equipment/${id}`)
}

export const updateEquipmentStatus = (id: number, status: string) => {
  return request.put(`/api/mes/equipment/status/${id}`, null, { params: { status } })
}
