<template>
  <div class="quality-analysis">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>质量分析</span>
        </div>
      </template>

      <el-row :gutter="20" class="statistics-row">
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card">
            <div class="stat-content">
              <div class="stat-value">{{ inspectionStats.total }}</div>
              <div class="stat-label">总检验数</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card success">
            <div class="stat-content">
              <div class="stat-value">{{ inspectionStats.qualified }}</div>
              <div class="stat-label">合格数</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card danger">
            <div class="stat-content">
              <div class="stat-value">{{ inspectionStats.unqualified }}</div>
              <div class="stat-label">不合格数</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card warning">
            <div class="stat-content">
              <div class="stat-value">{{ inspectionStats.qualifiedRate.toFixed(2) }}%</div>
              <div class="stat-label">合格率</div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" class="chart-row">
        <el-col :span="12">
          <el-card shadow="hover">
            <template #header>
              <span>检验结果分布</span>
            </template>
            <div ref="resultChartRef" style="height: 300px"></div>
          </el-card>
        </el-col>
        <el-col :span="12">
          <el-card shadow="hover">
            <template #header>
              <span>检验类型分布</span>
            </template>
            <div ref="typeChartRef" style="height: 300px"></div>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" class="chart-row">
        <el-col :span="12">
          <el-card shadow="hover">
            <template #header>
              <span>检验状态分布</span>
            </template>
            <div ref="statusChartRef" style="height: 300px"></div>
          </el-card>
        </el-col>
        <el-col :span="12">
          <el-card shadow="hover">
            <template #header>
              <span>月度合格率趋势</span>
            </template>
            <div ref="trendChartRef" style="height: 300px"></div>
          </el-card>
        </el-col>
      </el-row>

      <el-card shadow="hover" class="table-card">
        <template #header>
          <span>不合格原因分析</span>
        </template>
        <el-table :data="unqualifiedData" border style="width: 100%">
          <el-table-column prop="inspectionNo" label="检验编号" width="150" />
          <el-table-column prop="inspectionName" label="检验名称" width="150" />
          <el-table-column prop="inspectionType" label="检验类型" width="100" />
          <el-table-column prop="materialName" label="物料名称" width="150" />
          <el-table-column prop="unqualifiedCount" label="不合格数量" width="100" />
          <el-table-column prop="handlingMeasures" label="处理措施" width="200" />
          <el-table-column prop="inspectionDate" label="检验日期" width="120" />
        </el-table>
      </el-card>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import * as qualityApi from '@/api/quality'

const resultChartRef = ref<HTMLElement>()
const typeChartRef = ref<HTMLElement>()
const statusChartRef = ref<HTMLElement>()
const trendChartRef = ref<HTMLElement>()

let resultChart: echarts.ECharts | null = null
let typeChart: echarts.ECharts | null = null
let statusChart: echarts.ECharts | null = null
let trendChart: echarts.ECharts | null = null

const inspectionStats = reactive({
  total: 0,
  qualified: 0,
  unqualified: 0,
  pending: 0,
  completed: 0,
  qualifiedRate: 0
})

const unqualifiedData = ref<any[]>([])

const initResultChart = () => {
  if (!resultChartRef.value) return
  resultChart = echarts.init(resultChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '检验结果',
        type: 'pie',
        radius: '50%',
        data: [
          { value: inspectionStats.qualified, name: '合格' },
          { value: inspectionStats.unqualified, name: '不合格' },
          { value: inspectionStats.pending, name: '待检验' }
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
  resultChart.setOption(option)
}

const initTypeChart = () => {
  if (!typeChartRef.value) return
  typeChart = echarts.init(typeChartRef.value)
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: ['来料检验', '过程检验', '成品检验', '出货检验']
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        name: '检验数量',
        type: 'bar',
        data: [12, 8, 15, 6],
        itemStyle: {
          color: '#409EFF'
        }
      }
    ]
  }
  typeChart.setOption(option)
}

const initStatusChart = () => {
  if (!statusChartRef.value) return
  statusChart = echarts.init(statusChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '检验状态',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        label: {
          show: false,
          position: 'center'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: '20',
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: false
        },
        data: [
          { value: inspectionStats.pending, name: '待检验' },
          { value: inspectionStats.completed, name: '已完成' }
        ]
      }
    ]
  }
  statusChart.setOption(option)
}

const initTrendChart = () => {
  if (!trendChartRef.value) return
  trendChart = echarts.init(trendChartRef.value)
  const option = {
    tooltip: {
      trigger: 'axis'
    },
    legend: {
      data: ['合格率']
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月']
    },
    yAxis: {
      type: 'value',
      max: 100,
      axisLabel: {
        formatter: '{value}%'
      }
    },
    series: [
      {
        name: '合格率',
        type: 'line',
        data: [95, 96, 94, 97, 98, 96, 95, 97, 98, 96, 97, inspectionStats.qualifiedRate],
        smooth: true,
        itemStyle: {
          color: '#67C23A'
        }
      }
    ]
  }
  trendChart.setOption(option)
}

const loadStatistics = async () => {
  try {
    const result = await qualityApi.getInspectionStatistics()
    Object.assign(inspectionStats, result.data)
    updateCharts()
  } catch (error) {
    console.error('加载统计数据失败', error)
  }
}

const loadUnqualifiedData = async () => {
  try {
    const result = await qualityApi.getInspectionList({
      inspectionResult: '不合格',
      pageNum: 1,
      pageSize: 10
    })
    unqualifiedData.value = result.data.records
  } catch (error) {
    console.error('加载不合格数据失败', error)
  }
}

const updateCharts = () => {
  if (resultChart) {
    resultChart.setOption({
      series: [
        {
          data: [
            { value: inspectionStats.qualified, name: '合格' },
            { value: inspectionStats.unqualified, name: '不合格' },
            { value: inspectionStats.pending, name: '待检验' }
          ]
        }
      ]
    })
  }
  if (statusChart) {
    statusChart.setOption({
      series: [
        {
          data: [
            { value: inspectionStats.pending, name: '待检验' },
            { value: inspectionStats.completed, name: '已完成' }
          ]
        }
      ]
    })
  }
  if (trendChart) {
    const trendData = [95, 96, 94, 97, 98, 96, 95, 97, 98, 96, 97, inspectionStats.qualifiedRate]
    trendChart.setOption({
      series: [
        {
          data: trendData
        }
      ]
    })
  }
}

const handleResize = () => {
  resultChart?.resize()
  typeChart?.resize()
  statusChart?.resize()
  trendChart?.resize()
}

onMounted(async () => {
  await loadStatistics()
  await loadUnqualifiedData()
  
  initResultChart()
  initTypeChart()
  initStatusChart()
  initTrendChart()
  
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  resultChart?.dispose()
  typeChart?.dispose()
  statusChart?.dispose()
  trendChart?.dispose()
  window.removeEventListener('resize', handleResize)
})
</script>

<style scoped>
.quality-analysis {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.statistics-row {
  margin-bottom: 20px;
}

.stat-card {
  text-align: center;
  padding: 20px 0;
}

.stat-card.success {
  background: linear-gradient(135deg, #67C23A 0%, #85CE61 100%);
  color: white;
}

.stat-card.danger {
  background: linear-gradient(135deg, #F56C6C 0%, #F78989 100%);
  color: white;
}

.stat-card.warning {
  background: linear-gradient(135deg, #E6A23C 0%, #EEBE77 100%);
  color: white;
}

.stat-content {
  padding: 10px;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
}

.chart-row {
  margin-bottom: 20px;
}

.table-card {
  margin-top: 20px;
}
</style>
