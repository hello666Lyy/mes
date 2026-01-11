<template>
  <div class="run-record-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>设备运行记录管理</span>
          <el-button type="primary" @click="handleAdd">新增运行记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="queryParams.equipmentCode" placeholder="请输入设备编号" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryParams.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="运行状态">
          <el-select v-model="queryParams.runStatus" placeholder="请选择运行状态" clearable>
            <el-option label="运行中" value="运行中" />
            <el-option label="停机" value="停机" />
            <el-option label="故障" value="故障" />
            <el-option label="待机" value="待机" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期范围">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            @change="handleDateRangeChange"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="equipmentCode" label="设备编号" width="120" />
        <el-table-column prop="equipmentName" label="设备名称" width="150" />
        <el-table-column prop="runDate" label="运行日期" width="120" />
        <el-table-column prop="runStatus" label="运行状态" width="80">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.runStatus)">{{ row.runStatus }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="100" />
        <el-table-column prop="endTime" label="结束时间" width="100" />
        <el-table-column prop="runDuration" label="运行时长(小时)" width="130" />
        <el-table-column prop="output" label="产量" width="100" />
        <el-table-column prop="operator" label="操作员" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSearch"
        @current-change="handleSearch"
        style="margin-top: 20px; justify-content: flex-end"
      />
    </el-card>

    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="800px"
      @close="handleDialogClose"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="120px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设备" prop="equipmentId">
              <el-select v-model="formData.equipmentId" placeholder="请选择设备" filterable style="width: 100%" @change="handleEquipmentChange">
                <el-option
                  v-for="item in equipmentList"
                  :key="item.id"
                  :label="`${item.equipmentCode} - ${item.equipmentName}`"
                  :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运行日期" prop="runDate">
              <el-date-picker
                v-model="formData.runDate"
                type="date"
                placeholder="选择运行日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="运行状态" prop="runStatus">
              <el-select v-model="formData.runStatus" placeholder="请选择运行状态" style="width: 100%">
                <el-option label="运行中" value="运行中" />
                <el-option label="停机" value="停机" />
                <el-option label="故障" value="故障" />
                <el-option label="待机" value="待机" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作员" prop="operator">
              <el-input v-model="formData.operator" placeholder="请输入操作员" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-time-picker
                v-model="formData.startTime"
                placeholder="选择开始时间"
                value-format="HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间" prop="endTime">
              <el-time-picker
                v-model="formData.endTime"
                placeholder="选择结束时间"
                value-format="HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="运行时长(小时)" prop="runDuration">
              <el-input-number v-model="formData.runDuration" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产量" prop="output">
              <el-input-number v-model="formData.output" :min="0" :precision="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="温度(℃)" prop="temperature">
              <el-input-number v-model="formData.temperature" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="压力(MPa)" prop="pressure">
              <el-input-number v-model="formData.pressure" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="转速(rpm)" prop="speed">
              <el-input-number v-model="formData.speed" :min="0" :precision="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="电流(A)" prop="current">
              <el-input-number v-model="formData.current" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="运行描述" prop="runDescription">
          <el-input
            v-model="formData.runDescription"
            type="textarea"
            :rows="3"
            placeholder="请输入运行描述"
          />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="formData.remark"
            type="textarea"
            :rows="2"
            placeholder="请输入备注信息"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import * as runRecordApi from '@/api/mes/run-record'
import * as equipmentApi from '@/api/mes/equipment'
import type { RunRecord } from '@/api/mes/run-record'
import type { Equipment } from '@/api/mes/equipment'

const tableData = ref<RunRecord[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const equipmentList = ref<Equipment[]>([])
const dateRange = ref<[string, string] | null>(null)

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  equipmentCode: '',
  equipmentName: '',
  runStatus: '',
  startDate: '',
  endDate: ''
})

const formData = reactive<Partial<RunRecord>>({
  equipmentId: undefined,
  equipmentCode: '',
  equipmentName: '',
  runDate: '',
  runStatus: '运行中',
  startTime: '',
  endTime: '',
  runDuration: 0,
  output: 0,
  operator: '',
  temperature: 0,
  pressure: 0,
  speed: 0,
  current: 0,
  runDescription: '',
  remark: ''
})

const formRules: FormRules = {
  equipmentId: [
    { required: true, message: '请选择设备', trigger: 'change' }
  ],
  runDate: [
    { required: true, message: '请选择运行日期', trigger: 'change' }
  ],
  runStatus: [
    { required: true, message: '请选择运行状态', trigger: 'change' }
  ],
  operator: [
    { required: true, message: '请输入操作员', trigger: 'blur' }
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    '运行中': 'success',
    '停机': 'info',
    '故障': 'danger',
    '待机': 'warning'
  }
  return typeMap[status] || ''
}

const handleDateRangeChange = (value: [string, string] | null) => {
  if (value && value.length === 2) {
    queryParams.startDate = value[0]
    queryParams.endDate = value[1]
  } else {
    queryParams.startDate = ''
    queryParams.endDate = ''
  }
}

const handleSearch = () => {
  loadData()
}

const handleReset = () => {
  queryParams.equipmentCode = ''
  queryParams.equipmentName = ''
  queryParams.runStatus = ''
  queryParams.startDate = ''
  queryParams.endDate = ''
  queryParams.pageNum = 1
  dateRange.value = null
  handleSearch()
}

const loadData = async () => {
  try {
    const response = await runRecordApi.getRunRecordList(queryParams)
    if (response.code === 200) {
      tableData.value = response.data.records
      total.value = response.data.total
    }
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const loadEquipmentList = async () => {
  try {
    const response = await equipmentApi.getEquipmentList({ pageNum: 1, pageSize: 1000 })
    if (response.code === 200) {
      equipmentList.value = response.data.records
    }
  } catch (error) {
    ElMessage.error('加载设备列表失败')
  }
}

const handleEquipmentChange = (value: number) => {
  const equipment = equipmentList.value.find(item => item.id === value)
  if (equipment) {
    formData.equipmentCode = equipment.equipmentCode
    formData.equipmentName = equipment.equipmentName
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增运行记录'
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

const handleEdit = (row: RunRecord) => {
  dialogTitle.value = '编辑运行记录'
  isEdit.value = true
  dialogVisible.value = true
  Object.assign(formData, row)
}

const handleDelete = (row: RunRecord) => {
  ElMessageBox.confirm('确定要删除该运行记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await runRecordApi.deleteRunRecord(row.id!)
      if (response.code === 200) {
        ElMessage.success('删除成功')
        loadData()
      }
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        let response
        if (isEdit.value) {
          response = await runRecordApi.updateRunRecord(formData as any)
        } else {
          response = await runRecordApi.createRunRecord(formData as any)
        }
        
        if (response.code === 200) {
          ElMessage.success(isEdit.value ? '更新成功' : '创建成功')
          dialogVisible.value = false
          loadData()
        }
      } catch (error) {
        ElMessage.error(isEdit.value ? '更新失败' : '创建失败')
      }
    }
  })
}

const handleDialogClose = () => {
  resetForm()
}

const resetForm = () => {
  if (formRef.value) {
    formRef.value.resetFields()
  }
  Object.assign(formData, {
    equipmentId: undefined,
    equipmentCode: '',
    equipmentName: '',
    runDate: '',
    runStatus: '运行中',
    startTime: '',
    endTime: '',
    runDuration: 0,
    output: 0,
    operator: '',
    temperature: 0,
    pressure: 0,
    speed: 0,
    current: 0,
    runDescription: '',
    remark: ''
  })
}

onMounted(() => {
  loadData()
  loadEquipmentList()
})
</script>

<style scoped>
.run-record-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}
</style>
