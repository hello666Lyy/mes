import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import Home from '@/views/Home.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/Login.vue'),
      meta: { title: '登录' }
    },
    {
      path: '/',
      component: Home,
      meta: { requiresAuth: true },
      redirect: '/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'Dashboard',
          component: () => import('@/views/Dashboard.vue'),
          meta: { title: '工作台', requiresAuth: true }
        },
        {
          path: 'system/user',
          name: 'UserManagement',
          component: () => import('@/views/system/UserManagement.vue'),
          meta: { title: '用户管理', requiresAuth: true }
        },
        {
          path: 'system/role',
          name: 'RoleManagement',
          component: () => import('@/views/system/RoleManagement.vue'),
          meta: { title: '角色管理', requiresAuth: true }
        },
        {
          path: 'system/menu',
          name: 'MenuManagement',
          component: () => import('@/views/system/MenuManagement.vue'),
          meta: { title: '菜单管理', requiresAuth: true }
        },
        {
          path: 'system/dept',
          name: 'DeptManagement',
          component: () => import('@/views/system/DeptManagement.vue'),
          meta: { title: '部门管理', requiresAuth: true }
        },
        {
          path: 'system/post',
          name: 'PostManagement',
          component: () => import('@/views/system/PostManagement.vue'),
          meta: { title: '岗位管理', requiresAuth: true }
        },
        {
          path: 'system/dict',
          name: 'DictManagement',
          component: () => import('@/views/system/DictManagement.vue'),
          meta: { title: '字典管理', requiresAuth: true }
        },
        {
          path: 'mes/material',
          name: 'MaterialManagement',
          component: () => import('@/views/mes/MaterialManagement.vue'),
          meta: { title: '物料管理', requiresAuth: true }
        },
        {
          path: 'mes/stock',
          name: 'MaterialStock',
          component: () => import('@/views/mes/MaterialStock.vue'),
          meta: { title: '库存管理', requiresAuth: true }
        },
        {
          path: 'mes/inbound',
          name: 'MaterialInbound',
          component: () => import('@/views/mes/MaterialInbound.vue'),
          meta: { title: '入库管理', requiresAuth: true }
        },
        {
          path: 'mes/outbound',
          name: 'MaterialOutbound',
          component: () => import('@/views/mes/MaterialOutbound.vue'),
          meta: { title: '出库管理', requiresAuth: true }
        },
        {
          path: 'production/order',
          name: 'ProductionOrder',
          component: () => import('@/views/mes/ProductionOrder.vue'),
          meta: { title: '生产订单管理', requiresAuth: true }
        },
        {
          path: 'production/process',
          name: 'ProductionProcess',
          component: () => import('@/views/mes/ProductionProcess.vue'),
          meta: { title: '工序管理', requiresAuth: true }
        },
        {
          path: 'production/record',
          name: 'ProductionRecord',
          component: () => import('@/views/mes/ProductionRecord.vue'),
          meta: { title: '生产记录管理', requiresAuth: true }
        },
        {
          path: 'equipment/equipment',
          name: 'EquipmentManagement',
          component: () => import('@/views/mes/EquipmentManagement.vue'),
          meta: { title: '设备档案管理', requiresAuth: true }
        },
        {
          path: 'equipment/maintenance',
          name: 'MaintenanceManagement',
          component: () => import('@/views/mes/MaintenanceManagement.vue'),
          meta: { title: '设备维护保养管理', requiresAuth: true }
        },
        {
          path: 'equipment/fault',
          name: 'FaultManagement',
          component: () => import('@/views/mes/FaultManagement.vue'),
          meta: { title: '设备故障管理', requiresAuth: true }
        },
        {
          path: 'equipment/inspection',
          name: 'InspectionManagement',
          component: () => import('@/views/mes/InspectionManagement.vue'),
          meta: { title: '设备点检管理', requiresAuth: true }
        },
        {
          path: 'equipment/run-record',
          name: 'RunRecordManagement',
          component: () => import('@/views/mes/RunRecordManagement.vue'),
          meta: { title: '设备运行记录管理', requiresAuth: true }
        },
        {
          path: 'quality/inspection',
          name: 'QualityInspection',
          component: () => import('@/views/mes/QualityInspection.vue'),
          meta: { title: '质量检验管理', requiresAuth: true }
        },
        {
          path: 'quality/record',
          name: 'QualityRecord',
          component: () => import('@/views/mes/QualityRecord.vue'),
          meta: { title: '质量记录管理', requiresAuth: true }
        },
        {
          path: 'quality/analysis',
          name: 'QualityAnalysis',
          component: () => import('@/views/mes/QualityAnalysis.vue'),
          meta: { title: '质量分析', requiresAuth: true }
        },
        {
          path: 'report/statistics',
          name: 'ReportStatistics',
          component: () => import('@/views/mes/ReportStatistics.vue'),
          meta: { title: '报表统计', requiresAuth: true }
        }
      ]
    }
  ]
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  const token = userStore.token
  
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router
