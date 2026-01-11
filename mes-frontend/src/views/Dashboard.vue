<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409eff">
              <el-icon :size="30" color="white"><Monitor /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.totalEquipment }}</div>
              <div class="stat-label">设备总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67c23a">
              <el-icon :size="30" color="white"><Odometer /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.runningEquipment }}</div>
              <div class="stat-label">运行中设备</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #f56c6c">
              <el-icon :size="30" color="white"><Warning /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.faultEquipment }}</div>
              <div class="stat-label">故障设备</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #e6a23c">
              <el-icon :size="30" color="white"><Tools /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.maintenanceEquipment }}</div>
              <div class="stat-label">维修中设备</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #909399">
              <el-icon :size="30" color="white"><Document /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.totalProductionOrders }}</div>
              <div class="stat-label">生产订单总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409eff">
              <el-icon :size="30" color="white"><Loading /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.inProgressOrders }}</div>
              <div class="stat-label">进行中订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67c23a">
              <el-icon :size="30" color="white"><CircleCheck /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.completedOrders }}</div>
              <div class="stat-label">已完成订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #f56c6c">
              <el-icon :size="30" color="white"><Clock /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.delayedOrders }}</div>
              <div class="stat-label">延期订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409eff">
              <el-icon :size="30" color="white"><Box /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.totalMaterials }}</div>
              <div class="stat-label">物料总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #e6a23c">
              <el-icon :size="30" color="white"><WarningFilled /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.lowStockMaterials }}</div>
              <div class="stat-label">低库存物料</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67c23a">
              <el-icon :size="30" color="white"><Download /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.todayInbound }}</div>
              <div class="stat-label">今日入库</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #f56c6c">
              <el-icon :size="30" color="white"><Upload /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.todayOutbound }}</div>
              <div class="stat-label">今日出库</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409eff">
              <el-icon :size="30" color="white"><DocumentChecked /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.totalInspections }}</div>
              <div class="stat-label">点检总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67c23a">
              <el-icon :size="30" color="white"><SuccessFilled /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.qualifiedInspections }}</div>
              <div class="stat-label">合格点检</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #f56c6c">
              <el-icon :size="30" color="white"><CircleCloseFilled /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardStats.qualificationRate }}%</div>
              <div class="stat-label">合格率</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import {
  Monitor, Odometer, Warning, Tools, Document, Loading,
  CircleCheck, Clock, Box, WarningFilled, Download, Upload,
  DocumentChecked, SuccessFilled, CircleCloseFilled
} from '@element-plus/icons-vue'
import { getDashboardStats } from '@/api/dashboard'

const dashboardStats = ref({
  totalEquipment: 0,
  runningEquipment: 0,
  faultEquipment: 0,
  maintenanceEquipment: 0,
  totalProductionOrders: 0,
  inProgressOrders: 0,
  completedOrders: 0,
  delayedOrders: 0,
  totalMaterials: 0,
  lowStockMaterials: 0,
  todayInbound: 0,
  todayOutbound: 0,
  totalInspections: 0,
  qualifiedInspections: 0,
  unqualifiedInspections: 0,
  qualificationRate: 0
})

const loadDashboardStats = async () => {
  try {
    const response = await getDashboardStats()
    if (response.code === 200 && response.data) {
      dashboardStats.value = response.data
    }
  } catch (error) {
    ElMessage.error('加载工作台数据失败')
    console.error(error)
  }
}

onMounted(() => {
  loadDashboardStats()
})
</script>

<style scoped>
.dashboard {
  padding: 20px;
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
</style>
