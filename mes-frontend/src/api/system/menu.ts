import request from '@/utils/request'

export interface Menu {
  id?: number
  parentId?: number
  menuName: string
  menuType: string
  path?: string
  component?: string
  icon?: string
  sort?: number
  status?: number
  createTime?: string
  updateTime?: string
  children?: Menu[]
}

export interface MenuQueryParams {
  pageNum?: number
  pageSize?: number
  menuName?: string
  menuType?: string
  status?: number
  parentId?: number
}

export interface MenuCreateRequest {
  parentId?: number
  menuName: string
  menuType: string
  path?: string
  component?: string
  icon?: string
  sort?: number
  status?: number
}

export interface MenuUpdateRequest {
  id: number
  parentId?: number
  menuName?: string
  menuType?: string
  path?: string
  component?: string
  icon?: string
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

export const getMenuList = (params: MenuQueryParams) => {
  return request.get<PageResult<Menu>>('/api/system/menu/list', { params })
}

export const getMenuTree = () => {
  return request.get<Menu[]>('/api/system/menu/tree')
}

export const getMenuById = (id: number) => {
  return request.get<Menu>(`/api/system/menu/${id}`)
}

export const createMenu = (data: MenuCreateRequest) => {
  return request.post<Menu>('/api/system/menu', data)
}

export const updateMenu = (data: MenuUpdateRequest) => {
  return request.put<Menu>('/api/system/menu', data)
}

export const deleteMenu = (id: number) => {
  return request.delete(`/api/system/menu/${id}`)
}

export const updateMenuStatus = (id: number, status: number) => {
  return request.put(`/api/system/menu/${id}/status`, null, { params: { status } })
}
