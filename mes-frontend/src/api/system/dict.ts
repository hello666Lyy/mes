import request from '@/utils/request'

export interface DictType {
  id?: number
  dictName: string
  dictCode: string
  description?: string
  sort?: number
  status?: number
  createTime?: string
  updateTime?: string
}

export interface DictData {
  id?: number
  dictType: string
  dictLabel: string
  dictValue: string
  sort?: number
  status?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface DictTypeQueryParams {
  pageNum?: number
  pageSize?: number
  dictName?: string
  dictCode?: string
  status?: number
}

export interface DictDataQueryParams {
  pageNum?: number
  pageSize?: number
  dictType?: string
  dictLabel?: string
  dictValue?: string
  status?: number
}

export interface DictTypeCreateRequest {
  dictName: string
  dictCode: string
  description?: string
  sort?: number
  status?: number
}

export interface DictTypeUpdateRequest {
  id: number
  dictName?: string
  dictCode?: string
  description?: string
  sort?: number
  status?: number
}

export interface DictDataCreateRequest {
  dictType: string
  dictLabel: string
  dictValue: string
  sort?: number
  status?: number
  remark?: string
}

export interface DictDataUpdateRequest {
  id: number
  dictType?: string
  dictLabel?: string
  dictValue?: string
  sort?: number
  status?: number
  remark?: string
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

export const getDictTypeList = (params: DictTypeQueryParams) => {
  return request.get<PageResult<DictType>>('/api/system/dict/type/list', { params })
}

export const getDictTypeById = (id: number) => {
  return request.get<DictType>(`/api/system/dict/type/${id}`)
}

export const createDictType = (data: DictTypeCreateRequest) => {
  return request.post<DictType>('/api/system/dict/type', data)
}

export const updateDictType = (data: DictTypeUpdateRequest) => {
  return request.put<DictType>('/api/system/dict/type', data)
}

export const deleteDictType = (id: number) => {
  return request.delete(`/api/system/dict/type/${id}`)
}

export const updateDictTypeStatus = (id: number, status: number) => {
  return request.put(`/api/system/dict/type/${id}/status`, null, { params: { status } })
}

export const getDictDataList = (params: DictDataQueryParams) => {
  return request.get<PageResult<DictData>>('/api/system/dict/data/list', { params })
}

export const getDictDataById = (id: number) => {
  return request.get<DictData>(`/api/system/dict/data/${id}`)
}

export const createDictData = (data: DictDataCreateRequest) => {
  return request.post<DictData>('/api/system/dict/data', data)
}

export const updateDictData = (data: DictDataUpdateRequest) => {
  return request.put<DictData>('/api/system/dict/data', data)
}

export const deleteDictData = (id: number) => {
  return request.delete(`/api/system/dict/data/${id}`)
}

export const updateDictDataStatus = (id: number, status: number) => {
  return request.put(`/api/system/dict/data/${id}/status`, null, { params: { status } })
}
