<template>
  <div class="fault-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>设备故障管理</span>
          <el-button type="primary" @click="handleAdd">新增故障记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="queryParams.equipmentCode" placeholder="请输入设备编号" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryParams.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="故障等级">
          <el-select v-model="queryParams.faultLevel" placeholder="请选择故障等级" clearable>
            <el-option label="一般故障" value="一般故障" />
            <el-option label="严重故障" value="严重故障" />
            <el-option label="紧急故障" value="紧急故障" />
          </el-select>
        </el-form-item>
        <el-form-item label="故障状态">
          <el-select v-model="queryParams.status" placeholder="请选择故障状态" clearable>
            <el-option label="待处理" value="待处理" />
            <el-option label="处理中" value="处理中" />
            <el-option label="已解决" value="已解决" />
            <el-option label="已关闭" value="已关闭" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="equipmentCode" label="设备编号" width="120" />
        <el-table-column prop="equipmentName" label="设备名称" width="150" />
        <el-table-column prop="faultLevel" label="故障等级" width="100">
          <template #default="{ row }">
            <el-tag :type="getFaultLevelType(row.faultLevel)">{{ row.faultLevel }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="faultDescription" label="故障描述" width="200" show-overflow-tooltip />
        <el-table-column prop="reportPerson" label="报告人" width="100" />
        <el-table-column prop="reportTime" label="报告时间" width="160" />
        <el-table-column prop="handler" label="处理人" width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="resolveTime" label="解决时间" width="160" />
        <el-table-column prop="downtime" label="停机时长(小时)" width="120" />
        <el-table-column label="操作" width="300" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === '待处理' || row.status === '处理中'">编辑</el-button>
            <el-button type="success" link @click="handleStart(row)" v-if="row.status === '待处理'">开始处理</el-button>
            <el-button type="success" link @click="handleResolve(row)" v-if="row.status === '处理中'">解决故障</el-button>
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
            <el-form-item label="故障等级" prop="faultLevel">
              <el-select v-model="formData.faultLevel" placeholder="请选择故障等级" style="width: 100%">
                <el-option label="一般故障" value="一般故障" />
                <el-option label="严重故障" value="严重故障" />
                <el-option label="紧急故障" value="紧急故障" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="报告人" prop="reportPerson">
              <el-input v-model="formData.reportPerson" placeholder="请输入报告人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报告时间" prop="reportTime">
              <el-date-picker
                v-model="formData.reportTime"
                type="datetime"
                placeholder="选择报告时间"
                value-format="YYYY-MM-DD HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="故障描述" prop="faultDescription">
          <el-input
            v-model="formData.faultDescription"
            type="textarea"
            :rows="3"
            placeholder="请输入故障描述"
          />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="处理人" prop="handler">
              <el-input v-model="formData.handler" placeholder="请输入处理人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="故障状态" prop="status">
              <el-select v-model="formData.status" placeholder="请选择故障状态" style="width: 100%">
                <el-option label="待处理" value="待处理" />
                <el-option label="处理中" value="处理中" />
                <el-option label="已解决" value="已解决" />
                <el-option label="已关闭" value="已关闭" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="处理开始时间" prop="handleStartTime">
              <el-date-picker
                v-model="formData.handleStartTime"
                type="datetime"
                placeholder="选择处理开始时间"
                value-format="YYYY-MM-DD HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="解决时间" prop="resolveTime">
              <el-date-picker
                v-model="formData.resolveTime"
                type="datetime"
                placeholder="选择解决时间"
                value-format="YYYY-MM-DD HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="停机时长(小时)" prop="downtime">
              <el-input-number v-model="formData.downtime" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="维修费用(元)" prop="repairCost">
              <el-input-number v-model="formData.repairCost" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="处理方案" prop="handleSolution">
          <el-input
            v-model="formData.handleSolution"
            type="textarea"
            :rows="3"
            placeholder="请输入处理方案"
          />
        </el-form-item>
        <el-form-item label="处理结果" prop="handleResult">
          <el-input
            v-model="formData.handleResult"
            type="textarea"
            :rows="3"
            placeholder="请输入处理结果"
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
import * as faultApi from '@/api/mes/fault'
import * as equipmentApi from '@/api/mes/equipment'
import type { Fault } from '@/api/mes/fault'
import type { Equipment } from '@/api/mes/equipment'

const tableData = ref<Fault[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()
const equipmentList = ref<Equipment[]>([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  equipmentCode: '',
  equipmentName: '',
  faultLevel: '',
  status: ''
})

const formData = reactive<Partial<Fault>>({
  equipmentId: undefined,
  equipmentCode: '',
  equipmentName: '',
  faultLevel: '一般故障',
  faultDescription: '',
  reportPerson: '',
  reportTime: '',
  handler: '',
  status: '待处理',
  handleStartTime: '',
  resolveTime: '',
  downtime: 0,
  repairCost: 0,
  handleSolution: '',
  handleResult: '',
  remark: ''
})

const formRules: FormRules = {
  equipmentId: [
    { required: true, message: '请选择设备', trigger: 'change' }
  ],
  faultLevel: [
    { required: true, message: '请选择故障等级', trigger: 'change' }
  ],
  faultDescription: [
    { required: true, message: '请输入故障描述', trigger: 'blur' }
  ],
  reportPerson: [
    { required: true, message: '请输入报告人', trigger: 'blur' }
  ],
  reportTime: [
    { required: true, message: '请选择报告时间', trigger: 'change' }
  ],
  status: [
    { required: true, message: '请选择故障状态', trigger: 'change' }
  ]
}

const getFaultLevelType = (level: string) => {
  const typeMap: Record<string, any> = {
    '一般故障': 'info',
    '严重故障': 'warning',
    '紧急故障': 'danger'
  }
  return typeMap[level] || ''
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    '待处理': 'info',
    '处理中': 'warning',
    '已解决': 'success',
    '已关闭': ''
  }
  return typeMap[status] || ''
}

const handleSearch = () => {
  loadData()
}

const handleReset = () => {
  queryParams.equipmentCode = ''
  queryParams.equipmentName = ''
  queryParams.faultLevel = ''
  queryParams.status = ''
  queryParams.pageNum = 1
  handleSearch()
}

const loadData = async () => {
  try {
    const response = await faultApi.getFaultList(queryParams)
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
  dialogTitle.value = '新增故障记录'
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

const handleEdit = (row: Fault) => {
  dialogTitle.value = '编辑故障记录'
  isEdit.value = true
  dialogVisible.value = true
  Object.assign(formData, row)
}

const handleStart = (row: Fault) => {
  ElMessageBox.confirm('确定要开始处理该故障吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await faultApi.updateFault({
        id: row.id,
        status: '处理中',
        handleStartTime: new Date().toISOString().replace('T', ' ').substring(0, 19)
      } as any)
      if (response.code === 200) {
        ElMessage.success('已开始处理')
        loadData()
      }
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const handleResolve = (row: Fault) => {
  ElMessageBox.confirm('确定要解决该故障吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await faultApi.updateFault({
        id: row.id,
        status: '已解决',
        resolveTime: new Date().toISOString().replace('T', ' ').substring(0, 19)
      } as any)
      if (response.code === 200) {
        ElMessage.success('故障已解决')
        loadData()
      }
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const handleDelete = (row: Fault) => {
  ElMessageBox.confirm('确定要删除该故障记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await faultApi.deleteFault(row.id!)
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
          response = await faultApi.updateFault(formData as any)
        } else {
          response = await faultApi.createFault(formData as any)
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
    faultLevel: '一般故障',
    faultDescription: '',
    reportPerson: '',
    reportTime: '',
    handler: '',
    status: '待处理',
    handleStartTime: '',
    resolveTime: '',
    downtime: 0,
    repairCost: 0,
    handleSolution: '',
    handleResult: '',
    remark: ''
  })
}

onMounted(() => {
  loadData()
  loadEquipmentList()
})
</script>

<style scoped>
.fault-management {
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
