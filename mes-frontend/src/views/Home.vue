<template>
  <div class="home-container">
    <el-container class="layout-container">
      <el-aside width="240px" class="aside">
        <div class="logo">
          <el-icon :size="28"><Setting /></el-icon>
          <span>MES系统</span>
        </div>
        <el-menu
          :default-active="activeMenu"
          class="menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="dashboard">
            <el-icon><Odometer /></el-icon>
            <span>工作台</span>
          </el-menu-item>
          <el-sub-menu index="production">
            <template #title>
              <el-icon><Operation /></el-icon>
              <span>生产管理</span>
            </template>
            <el-menu-item index="/production/order">生产订单</el-menu-item>
            <el-menu-item index="/production/process">工序管理</el-menu-item>
            <el-menu-item index="/production/record">生产记录</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="equipment">
            <template #title>
              <el-icon><Monitor /></el-icon>
              <span>设备管理</span>
            </template>
            <el-menu-item index="/equipment/equipment">设备档案</el-menu-item>
            <el-menu-item index="/equipment/maintenance">设备维护保养</el-menu-item>
            <el-menu-item index="/equipment/fault">设备故障</el-menu-item>
            <el-menu-item index="/equipment/inspection">设备点检</el-menu-item>
            <el-menu-item index="/equipment/run-record">设备运行记录</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="material">
            <template #title>
              <el-icon><Box /></el-icon>
              <span>物料管理</span>
            </template>
            <el-menu-item index="/mes/material">物料信息</el-menu-item>
            <el-menu-item index="/mes/stock">库存管理</el-menu-item>
            <el-menu-item index="/mes/inbound">入库管理</el-menu-item>
            <el-menu-item index="/mes/outbound">出库管理</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="quality">
            <template #title>
              <el-icon><Document /></el-icon>
              <span>质量管理</span>
            </template>
            <el-menu-item index="/quality/inspection">质量检验</el-menu-item>
            <el-menu-item index="/quality/record">检验记录</el-menu-item>
            <el-menu-item index="/quality/analysis">质量分析</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="report">
            <template #title>
              <el-icon><DataLine /></el-icon>
              <span>报表统计</span>
            </template>
            <el-menu-item index="/report/statistics">报表统计</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="system">
            <template #title>
              <el-icon><Setting /></el-icon>
              <span>系统管理</span>
            </template>
            <el-menu-item index="/system/user">用户管理</el-menu-item>
            <el-menu-item index="/system/role">角色管理</el-menu-item>
            <el-menu-item index="/system/menu">菜单管理</el-menu-item>
            <el-menu-item index="/system/dept">部门管理</el-menu-item>
            <el-menu-item index="/system/post">岗位管理</el-menu-item>
            <el-menu-item index="/system/dict">字典管理</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="header">
          <div class="header-left">
            <el-icon :size="20" class="collapse-icon" @click="toggleCollapse">
              <Fold v-if="!isCollapse" />
              <Expand v-else />
            </el-icon>
            <el-breadcrumb separator="/">
              <el-breadcrumb-item>首页</el-breadcrumb-item>
              <el-breadcrumb-item>{{ currentBreadcrumb }}</el-breadcrumb-item>
            </el-breadcrumb>
          </div>
          <div class="header-right">
            <el-dropdown @command="handleCommand">
              <div class="user-info">
                <el-avatar :size="32" :src="userAvatar">
                  {{ userStore.realName?.charAt(0) }}
                </el-avatar>
                <span class="username">{{ userStore.realName }}</span>
                <el-icon><ArrowDown /></el-icon>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">
                    <el-icon><User /></el-icon>
                    个人中心
                  </el-dropdown-item>
                  <el-dropdown-item command="settings">
                    <el-icon><Setting /></el-icon>
                    系统设置
                  </el-dropdown-item>
                  <el-dropdown-item divided command="logout">
                    <el-icon><SwitchButton /></el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>
        <el-main class="main">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Setting, Monitor, Box, Document, DataLine, Odometer, Operation,
  Fold, Expand, ArrowDown, User, SwitchButton
} from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const activeMenu = ref('dashboard')
const isCollapse = ref(false)
const userAvatar = ref('')

const currentBreadcrumb = computed(() => {
  const breadcrumbMap: Record<string, string> = {
    dashboard: '工作台',
    '/system/user': '用户管理',
    '/system/role': '角色管理',
    '/system/menu': '菜单管理',
    '/system/dept': '部门管理',
    '/system/post': '岗位管理',
    '/system/dict': '字典管理',
    '/mes/material': '物料管理',
    '/mes/stock': '库存管理',
    '/mes/inbound': '入库管理',
    '/mes/outbound': '出库管理',
    '/production/order': '生产订单管理',
    '/production/process': '工序管理',
    '/production/record': '生产记录管理',
    '/equipment/equipment': '设备档案管理',
    '/equipment/maintenance': '设备维护保养管理',
    '/equipment/fault': '设备故障管理',
    '/equipment/inspection': '设备点检管理',
    '/equipment/run-record': '设备运行记录管理',
    '/quality/inspection': '质量检验管理',
    '/quality/record': '质量记录管理',
    '/quality/analysis': '质量分析',
    '/report/statistics': '报表统计'
  }
  return breadcrumbMap[activeMenu.value] || '工作台'
})

const updateActiveMenu = () => {
  const path = route.path
  if (path.startsWith('/system/') || path.startsWith('/mes/') || path.startsWith('/production/') || path.startsWith('/equipment/') || path.startsWith('/quality/') || path.startsWith('/report/')) {
    activeMenu.value = path
  } else if (path === '/dashboard') {
    activeMenu.value = 'dashboard'
  } else if (path === '/') {
    activeMenu.value = 'dashboard'
  } else {
    activeMenu.value = 'dashboard'
  }
}

onMounted(() => {
  updateActiveMenu()
})

watch(() => route.path, () => {
  updateActiveMenu()
})

const toggleCollapse = () => {
  isCollapse.value = !isCollapse.value
}

const handleMenuSelect = (index: string) => {
  activeMenu.value = index
  if (index === 'dashboard') {
    router.push('/dashboard')
  } else if (index.startsWith('/')) {
    router.push(index)
  }
}

const handleCommand = (command: string) => {
  if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      userStore.logout()
      ElMessage.success('退出登录成功')
      router.push('/login')
    }).catch(() => {})
  } else if (command === 'profile') {
    ElMessage.info('个人中心功能开发中')
  } else if (command === 'settings') {
    ElMessage.info('系统设置功能开发中')
  }
}
</script>

<style scoped>
.home-container {
  height: 100vh;
  overflow: hidden;
}

.layout-container {
  height: 100%;
}

.aside {
  background: #304156;
  overflow-x: hidden;
  overflow-y: auto;
  transition: width 0.3s;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  gap: 10px;
}

.menu {
  border: none;
  background: #304156;
}

:deep(.el-menu-item) {
  color: #bfcbd9;
}

:deep(.el-menu-item:hover) {
  background: #263445 !important;
  color: #409eff;
}

:deep(.el-menu-item.is-active) {
  background: #409eff !important;
  color: white;
}

:deep(.el-sub-menu__title) {
  color: #bfcbd9;
}

:deep(.el-sub-menu__title:hover) {
  background: #263445 !important;
  color: #409eff;
}

.header {
  background: white;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}

.header-left {
  display: flex;
  align-items: center;
  gap: 20px;
}

.collapse-icon {
  cursor: pointer;
  transition: color 0.3s;
}

.collapse-icon:hover {
  color: #409eff;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 20px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 5px 10px;
  border-radius: 4px;
  transition: background 0.3s;
}

.user-info:hover {
  background: #f5f5f5;
}

.username {
  font-size: 14px;
  color: #333;
}

.main {
  background: #f0f2f5;
  padding: 20px;
  overflow-y: auto;
}

.dashboard {
  max-width: 100%;
}

.stat-card {
  border-radius: 8px;
  border: none;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #999;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart-placeholder {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>
