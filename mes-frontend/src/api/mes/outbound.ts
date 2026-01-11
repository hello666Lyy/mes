import request from '@/utils/request'

export interface MaterialOutbound {
  id?: number
  outboundNo?: string
  materialId: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  outboundQuantity: number
  unitPrice: number
  totalPrice?: number
  receiver?: string
  outboundDate?: string
  outboundType?: string
  operator?: string
  status?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface MaterialOutboundCreateRequest {
  materialId: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  outboundQuantity: number
  unitPrice: number
  receiver?: string
  outboundDate?: string
  outboundType?: string
  operator?: string
  remark?: string
}

export interface MaterialOutboundUpdateRequest {
  id: number
  materialName?: string
  materialType?: string
  specification?: string
  unit?: string
  outboundQuantity?: number
  unitPrice?: number
  receiver?: string
  outboundDate?: string
  outboundType?: string
  operator?: string
  remark?: string
}

export interface MaterialOutboundQueryParams {
  pageNum?: number
  pageSize?: number
  materialCode?: string
  materialName?: string
  outboundNo?: string
  status?: number
}

export const getOutboundList = (params: MaterialOutboundQueryParams) => {
  return request.get<PageResult<MaterialOutbound>>('/api/mes/outbound/list', { params })
}

export const getOutboundById = (id: number) => {
  return request.get<MaterialOutbound>(`/api/mes/outbound/${id}`)
}

export const getOutboundByNo = (outboundNo: string) => {
  return request.get<MaterialOutbound>(`/api/mes/outbound/no/${outboundNo}`)
}

export const createOutbound = (data: MaterialOutboundCreateRequest) => {
  return request.post<MaterialOutbound>('/api/mes/outbound', data)
}

export const updateOutbound = (data: MaterialOutboundUpdateRequest) => {
  return request.put<MaterialOutbound>('/api/mes/outbound', data)
}

export const deleteOutbound = (id: number) => {
  return request.delete(`/api/mes/outbound/${id}`)
}

export const cancelOutbound = (id: number) => {
  return request.put(`/api/mes/outbound/cancel/${id}`)
}
