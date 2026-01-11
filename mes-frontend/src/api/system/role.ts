import request from '@/utils/request'

export interface Role {
  id?: number
  roleName: string
  roleCode: string
  description?: string
  sort?: number
  status?: number
  createTime?: string
  updateTime?: string
}

export interface RoleQueryParams {
  pageNum?: number
  pageSize?: number
  roleName?: string
  roleCode?: string
  status?: number
}

export interface RoleCreateRequest {
  roleName: string
  roleCode: string
  description?: string
  sort?: number
  status?: number
}

export interface RoleUpdateRequest {
  id: number
  roleName?: string
  roleCode?: string
  description?: string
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

export const getRoleList = (params: RoleQueryParams) => {
  return request.get<PageResult<Role>>('/api/system/role/list', { params })
}

export const getRoleById = (id: number) => {
  return request.get<Role>(`/api/system/role/${id}`)
}

export const createRole = (data: RoleCreateRequest) => {
  return request.post<Role>('/api/system/role', data)
}

export const updateRole = (data: RoleUpdateRequest) => {
  return request.put<Role>('/api/system/role', data)
}

export const deleteRole = (id: number) => {
  return request.delete(`/api/system/role/${id}`)
}

export const updateRoleStatus = (id: number, status: number) => {
  return request.put(`/api/system/role/${id}/status`, null, { params: { status } })
}
