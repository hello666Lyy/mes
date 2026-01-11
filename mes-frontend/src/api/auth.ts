import request from '@/utils/request'

export interface LoginData {
  username: string
  password: string
}

export interface LoginResponse {
  token: string
  username: string
  realName: string
}

export const login = (data: LoginData) => {
  return request.post<LoginResponse>('/api/auth/login', data)
}
