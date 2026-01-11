import request from '@/utils/request'

export interface MaterialInbound {
  id?: number
  inboundNo?: string
  materialId: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  inboundQuantity: number
  unitPrice: number
  totalPrice?: number
  supplier?: string
  inboundDate?: string
  inboundType?: string
  operator?: string
  status?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface MaterialInboundCreateRequest {
  materialId: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  inboundQuantity: number
  unitPrice: number
  supplier?: string
  inboundDate?: string
  inboundType?: string
  operator?: string
  remark?: string
}

export interface MaterialInboundUpdateRequest {
  id: number
  materialName?: string
  materialType?: string
  specification?: string
  unit?: string
  inboundQuantity?: number
  unitPrice?: number
  supplier?: string
  inboundDate?: string
  inboundType?: string
  operator?: string
  remark?: string
}

export interface MaterialInboundQueryParams {
  pageNum?: number
  pageSize?: number
  materialCode?: string
  materialName?: string
  inboundNo?: string
  status?: number
}

export const getInboundList = (params: MaterialInboundQueryParams) => {
  return request.get<PageResult<MaterialInbound>>('/api/mes/inbound/list', { params })
}

export const getInboundById = (id: number) => {
  return request.get<MaterialInbound>(`/api/mes/inbound/${id}`)
}

export const getInboundByNo = (inboundNo: string) => {
  return request.get<MaterialInbound>(`/api/mes/inbound/no/${inboundNo}`)
}

export const createInbound = (data: MaterialInboundCreateRequest) => {
  return request.post<MaterialInbound>('/api/mes/inbound', data)
}

export const updateInbound = (data: MaterialInboundUpdateRequest) => {
  return request.put<MaterialInbound>('/api/mes/inbound', data)
}

export const deleteInbound = (id: number) => {
  return request.delete(`/api/mes/inbound/${id}`)
}

export const cancelInbound = (id: number) => {
  return request.put(`/api/mes/inbound/cancel/${id}`)
}
