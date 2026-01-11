<template>
  <div class="report-statistics">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>报表统计</span>
        </div>
      </template>

      <el-tabs v-model="activeTab" type="border-card">
        <el-tab-pane label="生产报表" name="production">
          <div class="report-content">
            <el-table :data="productionData" style="width: 100%" border>
              <el-table-column prop="orderNo" label="订单编号" width="150" />
              <el-table-column prop="productName" label="产品名称" width="150" />
              <el-table-column prop="totalQuantity" label="总数量" width="100" align="center" />
              <el-table-column prop="completedQuantity" label="已完成" width="100" align="center" />
              <el-table-column prop="inProgressQuantity" label="进行中" width="100" align="center" />
              <el-table-column prop="pendingQuantity" label="待生产" width="100" align="center" />
              <el-table-column prop="completionRate" label="完成率" width="100" align="center">
                <template #default="{ row }">
                  {{ row.completionRate }}%
                </template>
              </el-table-column>
              <el-table-column prop="status" label="状态" width="100" align="center">
                <template #default="{ row }">
                  <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="startDate" label="开始日期" width="120" />
              <el-table-column prop="endDate" label="结束日期" width="120" />
            </el-table>
          </div>
        </el-tab-pane>

        <el-tab-pane label="质量报表" name="quality">
          <div class="report-content">
            <el-row :gutter="20" class="statistics-row">
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                  <div class="stat-content">
                    <div class="stat-value">{{ qualityData.totalCount }}</div>
                    <div class="stat-label">总检验数</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card success">
                  <div class="stat-content">
                    <div class="stat-value">{{ qualityData.qualifiedCount }}</div>
                    <div class="stat-label">合格数</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card danger">
                  <div class="stat-content">
                    <div class="stat-value">{{ qualityData.unqualifiedCount }}</div>
                    <div class="stat-label">不合格数</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card warning">
                  <div class="stat-content">
                    <div class="stat-value">{{ qualityData.qualifiedRate }}%</div>
                    <div class="stat-label">合格率</div>
                  </div>
                </el-card>
              </el-col>
            </el-row>

            <el-divider />

            <div ref="inspectionTypeChartRef" class="chart-container"></div>
          </div>
        </el-tab-pane>

        <el-tab-pane label="设备报表" name="equipment">
          <div class="report-content">
            <el-row :gutter="20" class="statistics-row">
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                  <div class="stat-content">
                    <div class="stat-value">{{ equipmentData.totalCount }}</div>
                    <div class="stat-label">设备总数</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card success">
                  <div class="stat-content">
                    <div class="stat-value">{{ equipmentData.normalCount }}</div>
                    <div class="stat-label">正常设备</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card warning">
                  <div class="stat-content">
                    <div class="stat-value">{{ equipmentData.maintenanceCount }}</div>
                    <div class="stat-label">维护中</div>
                  </div>
                </el-card>
              </el-col>
              <el-col :span="6">
                <el-card shadow="hover" class="stat-card danger">
                  <div class="stat-content">
                    <div class="stat-value">{{ equipmentData.faultCount }}</div>
                    <div class="stat-label">故障设备</div>
                  </div>
                </el-card>
              </el-col>
            </el-row>

            <el-divider />

            <div ref="equipmentStatusChartRef" class="chart-container"></div>
          </div>
        </el-tab-pane>

        <el-tab-pane label="趋势分析" name="trend">
          <div class="report-content">
            <div ref="monthlyRateChartRef" class="chart-container"></div>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onUnmounted, watch } from 'vue'
import * as echarts from 'echarts'
import * as reportApi from '@/api/report'

const activeTab = ref('production')

const productionData = ref<any[]>([])

const productionSummary = reactive({
  totalOrders: 0,
  completedOrders: 0,
  inProgressOrders: 0,
  pendingOrders: 0
})

const qualityData = reactive({
  totalCount: 0,
  qualifiedCount: 0,
  unqualifiedCount: 0,
  qualifiedRate: 0
})

const equipmentData = reactive({
  totalCount: 0,
  normalCount: 0,
  maintenanceCount: 0,
  faultCount: 0,
  utilizationRate: 0
})

const inspectionTypeChartRef = ref<HTMLElement>()
const equipmentStatusChartRef = ref<HTMLElement>()
const monthlyRateChartRef = ref<HTMLElement>()

let inspectionTypeChart: echarts.ECharts | null = null
let equipmentStatusChart: echarts.ECharts | null = null
let monthlyRateChart: echarts.ECharts | null = null

const loadProductionReport = async () => {
  try {
    const result = await reportApi.getProductionReport()
    productionData.value = result.data
    
    productionSummary.totalOrders = productionData.value.length
    productionSummary.completedOrders = productionData.value.filter((item: any) => item.status === '已完成').length
    productionSummary.inProgressOrders = productionData.value.filter((item: any) => item.status === '进行中').length
    productionSummary.pendingOrders = productionData.value.filter((item: any) => item.status === '待生产').length
  } catch (error) {
    console.error('加载生产报表失败', error)
  }
}

const loadQualityReport = async () => {
  try {
    const result = await reportApi.getQualityReport()
    Object.assign(qualityData, result.data)
  } catch (error) {
    console.error('加载质量报表失败', error)
  }
}

const loadEquipmentReport = async () => {
  try {
    const result = await reportApi.getEquipmentReport()
    Object.assign(equipmentData, result.data)
  } catch (error) {
    console.error('加载设备报表失败', error)
  }
}

const loadInspectionTypeStats = async () => {
  try {
    const result = await reportApi.getInspectionTypeStats()
    updateInspectionTypeChart(result.data)
  } catch (error) {
    console.error('加载检验类型统计失败', error)
  }
}

const loadMonthlyQualifiedRate = async () => {
  try {
    const result = await reportApi.getMonthlyQualifiedRate()
    updateMonthlyRateChart(result.data)
  } catch (error) {
    console.error('加载月度合格率失败', error)
  }
}

const updateInspectionTypeChart = (data: any) => {
  if (!inspectionTypeChart || !inspectionTypeChartRef.value) return

  const chartData = data || {
    '来料检验': 0,
    '过程检验': 0,
    '成品检验': 0,
    '出货检验': 0
  }

  const option = {
    title: {
      text: '检验类型分布',
      left: 'center'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '检验类型',
        type: 'pie',
        radius: '50%',
        data: Object.entries(chartData).map(([key, value]) => ({
          name: key,
          value: value
        })),
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  }

  inspectionTypeChart.setOption(option)
}

const updateEquipmentStatusChart = () => {
  if (!equipmentStatusChart || !equipmentStatusChartRef.value) return

  const option = {
    title: {
      text: '设备状态分布',
      left: 'center'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '设备状态',
        type: 'pie',
        radius: '50%',
        data: [
          { value: equipmentData.normalCount, name: '正常' },
          { value: equipmentData.maintenanceCount, name: '维护中' },
          { value: equipmentData.faultCount, name: '故障' }
        ],
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  }

  equipmentStatusChart.setOption(option)
}

const updateMonthlyRateChart = (data: any) => {
  if (!monthlyRateChart || !monthlyRateChartRef.value) return

  const months = Object.keys(data.months || {})
  const rates = Object.values(data.months || {})

  const option = {
    title: {
      text: '月度合格率趋势',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: months
    },
    yAxis: {
      type: 'value',
      name: '合格率 (%)',
      min: 0,
      max: 100
    },
    series: [
      {
        name: '合格率',
        type: 'line',
        data: rates,
        smooth: true,
        markPoint: {
          data: [
            { type: 'max', name: '最大值' },
            { type: 'min', name: '最小值' }
          ]
        },
        markLine: {
          data: [{ type: 'average', name: '平均值' }]
        }
      }
    ]
  }

  monthlyRateChart.setOption(option)
}

const getStatusType = (status: string) => {
  const statusMap: Record<string, string> = {
    '待生产': 'info',
    '进行中': 'warning',
    '已完成': 'success',
    '已取消': 'danger'
  }
  return statusMap[status] || 'info'
}

const initCharts = () => {
  if (inspectionTypeChartRef.value) {
    inspectionTypeChart = echarts.init(inspectionTypeChartRef.value)
  }
  if (equipmentStatusChartRef.value) {
    equipmentStatusChart = echarts.init(equipmentStatusChartRef.value)
  }
  if (monthlyRateChartRef.value) {
    monthlyRateChart = echarts.init(monthlyRateChartRef.value)
  }
}

const handleResize = () => {
  inspectionTypeChart?.resize()
  equipmentStatusChart?.resize()
  monthlyRateChart?.resize()
}

watch(activeTab, (newTab) => {
  if (newTab === 'production') {
    loadProductionReport()
  } else if (newTab === 'quality') {
    loadQualityReport()
    loadInspectionTypeStats()
  } else if (newTab === 'equipment') {
    loadEquipmentReport()
    setTimeout(() => {
      updateEquipmentStatusChart()
    }, 100)
  } else if (newTab === 'trend') {
    loadMonthlyQualifiedRate()
  }
})

onMounted(() => {
  initCharts()
  loadProductionReport()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  inspectionTypeChart?.dispose()
  equipmentStatusChart?.dispose()
  monthlyRateChart?.dispose()
  window.removeEventListener('resize', handleResize)
})
</script>

<style scoped>
.report-statistics {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.report-content {
  min-height: 600px;
}

.statistics-row {
  margin-bottom: 20px;
}

.stat-card {
  text-align: center;
  padding: 20px;
  height: 100%;
}

.stat-card.success {
  border-left: 4px solid #67c23a;
}

.stat-card.danger {
  border-left: 4px solid #f56c6c;
}

.stat-card.warning {
  border-left: 4px solid #e6a23c;
}

.stat-content {
  padding: 10px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 14px;
  color: #909399;
}

.el-divider {
  margin: 20px 0;
}

.chart-container {
  width: 100%;
  height: 400px;
}
</style>
