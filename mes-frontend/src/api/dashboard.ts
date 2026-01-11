import request from '@/utils/request'

export interface DashboardStats {
  totalEquipment: number
  runningEquipment: number
  faultEquipment: number
  maintenanceEquipment: number
  totalProductionOrders: number
  inProgressOrders: number
  completedOrders: number
  delayedOrders: number
  totalMaterials: number
  lowStockMaterials: number
  todayInbound: number
  todayOutbound: number
  totalInspections: number
  qualifiedInspections: number
  unqualifiedInspections: number
  qualificationRate: number
}

export const getDashboardStats = () => {
  return request.get<DashboardStats>('/api/dashboard/stats')
}
