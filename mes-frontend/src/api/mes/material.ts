import request from '@/utils/request'

export interface Material {
  id?: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  status?: number
  stockQuantity?: number
  safetyStock?: number
  unitPrice?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface MaterialQueryParams {
  pageNum?: number
  pageSize?: number
  materialCode?: string
  materialName?: string
  materialType?: string
  status?: number
}

export interface MaterialCreateRequest {
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  status?: number
  stockQuantity?: number
  safetyStock?: number
  unitPrice?: number
  remark?: string
}

export interface MaterialUpdateRequest {
  id: number
  materialCode?: string
  materialName?: string
  materialType?: string
  specification?: string
  unit?: string
  status?: number
  stockQuantity?: number
  safetyStock?: number
  unitPrice?: number
  remark?: string
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

export const getMaterialList = (params: MaterialQueryParams) => {
  return request.get<PageResult<Material>>('/api/mes/material/list', { params })
}

export const getMaterialById = (id: number) => {
  return request.get<Material>(`/api/mes/material/${id}`)
}

export const getMaterialByCode = (materialCode: string) => {
  return request.get<Material>(`/api/mes/material/code/${materialCode}`)
}

export const createMaterial = (data: MaterialCreateRequest) => {
  return request.post<Material>('/api/mes/material', data)
}

export const updateMaterial = (data: MaterialUpdateRequest) => {
  return request.put<Material>('/api/mes/material', data)
}

export const deleteMaterial = (id: number) => {
  return request.delete(`/api/mes/material/${id}`)
}