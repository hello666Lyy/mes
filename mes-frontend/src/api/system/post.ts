import request from '@/utils/request'

export interface Post {
  id?: number
  postName: string
  postCode: string
  description?: string
  sort?: number
  status?: number
  createTime?: string
  updateTime?: string
}

export interface PostQueryParams {
  pageNum?: number
  pageSize?: number
  postName?: string
  postCode?: string
  status?: number
}

export interface PostCreateRequest {
  postName: string
  postCode: string
  description?: string
  sort?: number
  status?: number
}

export interface PostUpdateRequest {
  id: number
  postName?: string
  postCode?: string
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

export const getPostList = (params: PostQueryParams) => {
  return request.get<PageResult<Post>>('/api/system/post/list', { params })
}

export const getPostById = (id: number) => {
  return request.get<Post>(`/api/system/post/${id}`)
}

export const createPost = (data: PostCreateRequest) => {
  return request.post<Post>('/api/system/post', data)
}

export const updatePost = (data: PostUpdateRequest) => {
  return request.put<Post>('/api/system/post', data)
}

export const deletePost = (id: number) => {
  return request.delete(`/api/system/post/${id}`)
}

export const updatePostStatus = (id: number, status: number) => {
  return request.put(`/api/system/post/${id}/status`, null, { params: { status } })
}
