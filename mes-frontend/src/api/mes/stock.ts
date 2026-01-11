import request from '@/utils/request'

export interface MaterialStock {
  id?: number
  materialId?: number
  materialCode: string
  materialName: string
  materialType: string
  specification?: string
  unit: string
  currentQuantity?: number
  safetyStock?: number
  warehouseLocation?: string
  status?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface MaterialStockQueryParams {
  pageNum?: number
  pageSize?: number
  materialCode?: string
  materialName?: string
  materialType?: string
  status?: number
}

export const getStockList = (params: MaterialStockQueryParams) => {
  return request.get<PageResult<MaterialStock>>('/api/mes/stock/list', { params })
}

export const getStockById = (id: number) => {
  return request.get<MaterialStock>(`/api/mes/stock/${id}`)
}

export const getStockByMaterialId = (materialId: number) => {
  return request.get<MaterialStock>(`/api/mes/stock/material/${materialId}`)
}

export const updateStock = (data: MaterialStock) => {
  return request.put<MaterialStock>('/api/mes/stock', data)
}
