import request from '@/utils/request'

export interface User {
  id?: number
  username: string
  password?: string
  realName?: string
  email?: string
  phone?: string
  deptId?: number
  postId?: number
  status?: number
  createTime?: string
  updateTime?: string
}

export interface UserQueryParams {
  pageNum?: number
  pageSize?: number
  username?: string
  realName?: string
  email?: string
  phone?: string
  status?: number
  deptId?: number
  postId?: number
}

export interface UserCreateRequest {
  username: string
  password: string
  realName?: string
  email?: string
  phone?: string
  deptId?: number
  postId?: number
  status?: number
}

export interface UserUpdateRequest {
  id: number
  username?: string
  realName?: string
  email?: string
  phone?: string
  deptId?: number
  postId?: number
  status?: number
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

export const getUserList = (params: UserQueryParams) => {
  return request.get<PageResult<User>>('/api/system/user/list', { params })
}

export const getUserById = (id: number) => {
  return request.get<User>(`/api/system/user/${id}`)
}

export const createUser = (data: UserCreateRequest) => {
  return request.post<User>('/api/system/user', data)
}

export const updateUser = (data: UserUpdateRequest) => {
  return request.put<User>('/api/system/user', data)
}

export const deleteUser = (id: number) => {
  return request.delete(`/api/system/user/${id}`)
}

export const updateUserStatus = (id: number, status: number) => {
  return request.put(`/api/system/user/${id}/status`, null, { params: { status } })
}

export const resetUserPassword = (id: number, password: string) => {
  return request.put(`/api/system/user/${id}/password`, null, { params: { password } })
}
