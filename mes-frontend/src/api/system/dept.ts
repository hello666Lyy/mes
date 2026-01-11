import request from '@/utils/request'

export interface Dept {
  id?: number
  parentId?: number
  deptName: string
  deptCode: string
  leader?: string
  phone?: string
  email?: string
  sort?: number
  status?: number
  createTime?: string
  updateTime?: string
  children?: Dept[]
}

export interface DeptQueryParams {
  pageNum?: number
  pageSize?: number
  deptName?: string
  deptCode?: string
  status?: number
  parentId?: number
}

export interface DeptCreateRequest {
  parentId?: number
  deptName: string
  deptCode: string
  leader?: string
  phone?: string
  email?: string
  sort?: number
  status?: number
}

export interface DeptUpdateRequest {
  id: number
  parentId?: number
  deptName?: string
  deptCode?: string
  leader?: string
  phone?: string
  email?: string
  sort?: number
  status?: number
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

export const getDeptList = (params: DeptQueryParams) => {
  return request.get<PageResult<Dept>>('/api/system/dept/list', { params })
}

export const getDeptTree = () => {
  return request.get<Dept[]>('/api/system/dept/tree')
}

export const getDeptById = (id: number) => {
  return request.get<Dept>(`/api/system/dept/${id}`)
}

export const createDept = (data: DeptCreateRequest) => {
  return request.post<Dept>('/api/system/dept', data)
}

export const updateDept = (data: DeptUpdateRequest) => {
  return request.put<Dept>('/api/system/dept', data)
}

export const deleteDept = (id: number) => {
  return request.delete(`/api/system/dept/${id}`)
}

export const updateDeptStatus = (id: number, status: number) => {
  return request.put(`/api/system/dept/${id}/status`, null, { params: { status } })
}
