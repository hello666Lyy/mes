import request from '@/utils/request'

export interface EquipmentInspection {
  id?: number
  inspectionNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  inspectionDate: string
  inspectionType: string
  inspectionPerson?: string
  inspectionItems?: string
  inspectionResult?: string
  abnormalItems?: string
  handlingMeasures?: string
  nextInspectionDate?: string
  remark?: string
  createTime?: string
  updateTime?: string
  createBy?: string
  updateBy?: string
}

export interface InspectionQueryParams {
  pageNum?: number
  pageSize?: number
  inspectionNo?: string
  equipmentId?: number
  inspectionType?: string
  inspectionResult?: string
}

export interface InspectionCreateRequest {
  inspectionNo: string
  equipmentId: number
  equipmentCode?: string
  equipmentName?: string
  inspectionDate: string
  inspectionType: string
  inspectionPerson?: string
  inspectionItems?: string
  inspectionResult?: string
  abnormalItems?: string
  handlingMeasures?: string
  nextInspectionDate?: string
  remark?: string
}

export interface InspectionUpdateRequest {
  id: number
  inspectionNo?: string
  equipmentId?: number
  equipmentCode?: string
  equipmentName?: string
  inspectionDate?: string
  inspectionType?: string
  inspectionPerson?: string
  inspectionItems?: string
  inspectionResult?: string
  abnormalItems?: string
  handlingMeasures?: string
  nextInspectionDate?: string
  remark?: string
}

export const getInspectionList = (params: InspectionQueryParams) => {
  return request.get('/api/mes/equipment/inspection/list', { params })
}

export const getInspectionById = (id: number) => {
  return request.get(`/api/mes/equipment/inspection/${id}`)
}

export const getInspectionByNo = (inspectionNo: string) => {
  return request.get(`/api/mes/equipment/inspection/no/${inspectionNo}`)
}

export const createInspection = (data: InspectionCreateRequest) => {
  return request.post('/api/mes/equipment/inspection', data)
}

export const updateInspection = (data: InspectionUpdateRequest) => {
  return request.put('/api/mes/equipment/inspection', data)
}

export const deleteInspection = (id: number) => {
  return request.delete(`/api/mes/equipment/inspection/${id}`)
}
