import request from '@/utils/request'

export interface ProductionOrder {
  id?: number
  orderNo: string
  productName: string
  productCode?: string
  productType?: string
  specification?: string
  planQuantity: number
  completedQuantity?: number
  unitPrice?: number
  totalAmount?: number
  planStartDate?: string
  planEndDate?: string
  actualStartDate?: string
  actualEndDate?: string
  customerId?: string
  customerName?: string
  priority?: string
  status?: string
  operator?: string
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface OrderQueryParams {
  pageNum?: number
  pageSize?: number
  orderNo?: string
  productName?: string
  productCode?: string
  status?: string
}

export interface OrderCreateRequest {
  orderNo: string
  productName: string
  productCode?: string
  productType?: string
  specification?: string
  planQuantity: number
  unitPrice?: number
  planStartDate?: string
  planEndDate?: string
  customerId?: string
  customerName?: string
  priority?: string
  operator?: string
  remark?: string
}

export interface OrderUpdateRequest {
  id: number
  orderNo?: string
  productName?: string
  productCode?: string
  productType?: string
  specification?: string
  planQuantity?: number
  completedQuantity?: number
  unitPrice?: number
  totalAmount?: number
  planStartDate?: string
  planEndDate?: string
  actualStartDate?: string
  actualEndDate?: string
  customerId?: string
  customerName?: string
  priority?: string
  status?: string
  operator?: string
  remark?: string
}

export const getOrderList = (params: OrderQueryParams) => {
  return request.get('/api/mes/production/order/list', { params })
}

export const getOrderById = (id: number) => {
  return request.get(`/api/mes/production/order/${id}`)
}

export const getOrderByNo = (orderNo: string) => {
  return request.get(`/api/mes/production/order/no/${orderNo}`)
}

export const createOrder = (data: OrderCreateRequest) => {
  return request.post('/api/mes/production/order', data)
}

export const updateOrder = (data: OrderUpdateRequest) => {
  return request.put('/api/mes/production/order', data)
}

export const deleteOrder = (id: number) => {
  return request.delete(`/api/mes/production/order/${id}`)
}

export const startOrder = (id: number) => {
  return request.put(`/api/mes/production/order/start/${id}`)
}

export const completeOrder = (id: number) => {
  return request.put(`/api/mes/production/order/complete/${id}`)
}

export const cancelOrder = (id: number) => {
  return request.put(`/api/mes/production/order/cancel/${id}`)
}
