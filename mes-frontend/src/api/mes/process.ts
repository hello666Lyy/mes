import request from '@/utils/request'

export interface ProductionProcess {
  id?: number
  processCode: string
  processName: string
  processType?: string
  productType?: string
  sequence?: number
  equipmentId?: string
  equipmentName?: string
  standardTime?: number
  standardCost?: number
  qualityStandard?: string
  operationGuide?: string
  status?: string
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface ProcessQueryParams {
  pageNum?: number
  pageSize?: number
  processCode?: string
  processName?: string
  processType?: string
  status?: string
}

export interface ProcessCreateRequest {
  processCode: string
  processName: string
  processType?: string
  productType?: string
  sequence?: number
  equipmentId?: string
  equipmentName?: string
  standardTime?: number
  standardCost?: number
  qualityStandard?: string
  operationGuide?: string
  remark?: string
}

export interface ProcessUpdateRequest {
  id: number
  processCode?: string
  processName?: string
  processType?: string
  productType?: string
  sequence?: number
  equipmentId?: string
  equipmentName?: string
  standardTime?: number
  standardCost?: number
  qualityStandard?: string
  operationGuide?: string
  status?: string
  remark?: string
}

export const getProcessList = (params: ProcessQueryParams) => {
  return request.get('/api/mes/production/process/list', { params })
}

export const getProcessById = (id: number) => {
  return request.get(`/api/mes/production/process/${id}`)
}

export const getProcessByCode = (processCode: string) => {
  return request.get(`/api/mes/production/process/code/${processCode}`)
}

export const createProcess = (data: ProcessCreateRequest) => {
  return request.post('/api/mes/production/process', data)
}

export const updateProcess = (data: ProcessUpdateRequest) => {
  return request.put('/api/mes/production/process', data)
}

export const deleteProcess = (id: number) => {
  return request.delete(`/api/mes/production/process/${id}`)
}
