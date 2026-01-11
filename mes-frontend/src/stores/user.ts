import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, type LoginData, type LoginResponse } from '@/api/auth'

export const useUserStore = defineStore('user', () => {
  const token = ref<string>(localStorage.getItem('token') || '')
  const username = ref<string>(localStorage.getItem('username') || '')
  const realName = ref<string>(localStorage.getItem('realName') || '')

  const userLogin = async (loginData: LoginData) => {
    try {
      const res = await login(loginData)
      token.value = res.data.token
      username.value = res.data.username
      realName.value = res.data.realName
      
      localStorage.setItem('token', res.data.token)
      localStorage.setItem('username', res.data.username)
      localStorage.setItem('realName', res.data.realName)
      
      return true
    } catch (error) {
      return false
    }
  }

  const logout = () => {
    token.value = ''
    username.value = ''
    realName.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('username')
    localStorage.removeItem('realName')
  }

  return {
    token,
    username,
    realName,
    userLogin,
    logout
  }
})
