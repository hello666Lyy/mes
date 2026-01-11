<template>
  <div class="maintenance-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>设备维护保养管理</span>
          <el-button type="primary" @click="handleAdd">新增保养记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="queryParams.equipmentCode" placeholder="请输入设备编号" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryParams.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="保养类型">
          <el-select v-model="queryParams.maintenanceType" placeholder="请选择保养类型" clearable>
            <el-option label="日常保养" value="日常保养" />
            <el-option label="定期保养" value="定期保养" />
            <el-option label="专项保养" value="专项保养" />
            <el-option label="故障维修" value="故障维修" />
          </el-select>
        </el-form-item>
        <el-form-item label="保养状态">
          <el-select v-model="queryParams.status" placeholder="请选择保养状态" clearable>
            <el-option label="待保养" value="待保养" />
            <el-option label="保养中" value="保养中" />
            <el-option label="已完成" value="已完成" />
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
        <el-table-column prop="maintenanceType" label="保养类型" width="100" />
        <el-table-column prop="maintenanceContent" label="保养内容" width="200" show-overflow-tooltip />
        <el-table-column prop="maintenancePerson" label="保养人员" width="100" />
        <el-table-column prop="plannedDate" label="计划日期" width="120" />
        <el-table-column prop="actualDate" label="实际日期" width="120" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="cost" label="费用(元)" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === '待保养' || row.status === '保养中'">编辑</el-button>
            <el-button type="success" link @click="handleComplete(row)" v-if="row.status === '保养中'">完成保养</el-button>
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
            <el-form-item label="保养类型" prop="maintenanceType">
              <el-select v-model="formData.maintenanceType" placeholder="请选择保养类型" style="width: 100%">
                <el-option label="日常保养" value="日常保养" />
                <el-option label="定期保养" value="定期保养" />
                <el-option label="专项保养" value="专项保养" />
                <el-option label="故障维修" value="故障维修" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="计划日期" prop="plannedDate">
              <el-date-picker
                v-model="formData.plannedDate"
                type="date"
                placeholder="选择计划日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="保养人员" prop="maintenancePerson">
              <el-input v-model="formData.maintenancePerson" placeholder="请输入保养人员" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="保养内容" prop="maintenanceContent">
          <el-input
            v-model="formData.maintenanceContent"
            type="textarea"
            :rows="3"
            placeholder="请输入保养内容"
          />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="费用(元)" prop="cost">
              <el-input-number v-model="formData.cost" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="保养状态" prop="status">
              <el-select v-model="formData.status" placeholder="请选择保养状态" style="width: 100%">
                <el-option label="待保养" value="待保养" />
                <el-option label="保养中" value="保养中" />
                <el-option label="已完成" value="已完成" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="保养结果" prop="maintenanceResult">
          <el-input
            v-model="formData.maintenanceResult"
            type="textarea"
            :rows="3"
            placeholder="请输入保养结果"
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
import * as maintenanceApi from '@/api/mes/maintenance'
import * as equipmentApi from '@/api/mes/equipment'
import type { Maintenance } from '@/api/mes/maintenance'
import type { Equipment } from '@/api/mes/equipment'

const tableData = ref<Maintenance[]>([])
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
  maintenanceType: '',
  status: ''
})

const formData = reactive<Partial<Maintenance>>({
  equipmentId: undefined,
  equipmentCode: '',
  equipmentName: '',
  maintenanceType: '日常保养',
  maintenanceContent: '',
  maintenancePerson: '',
  plannedDate: '',
  actualDate: '',
  status: '待保养',
  cost: 0,
  maintenanceResult: '',
  remark: ''
})

const formRules: FormRules = {
  equipmentId: [
    { required: true, message: '请选择设备', trigger: 'change' }
  ],
  maintenanceType: [
    { required: true, message: '请选择保养类型', trigger: 'change' }
  ],
  plannedDate: [
    { required: true, message: '请选择计划日期', trigger: 'change' }
  ],
  maintenancePerson: [
    { required: true, message: '请输入保养人员', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择保养状态', trigger: 'change' }
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    '待保养': 'info',
    '保养中': 'warning',
    '已完成': 'success'
  }
  return typeMap[status] || ''
}

const handleSearch = () => {
  loadData()
}

const handleReset = () => {
  queryParams.equipmentCode = ''
  queryParams.equipmentName = ''
  queryParams.maintenanceType = ''
  queryParams.status = ''
  queryParams.pageNum = 1
  handleSearch()
}

const loadData = async () => {
  try {
    const response = await maintenanceApi.getMaintenanceList(queryParams)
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
  dialogTitle.value = '新增保养记录'
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

const handleEdit = (row: Maintenance) => {
  dialogTitle.value = '编辑保养记录'
  isEdit.value = true
  dialogVisible.value = true
  Object.assign(formData, row)
}

const handleComplete = (row: Maintenance) => {
  ElMessageBox.confirm('确定要完成该保养记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await maintenanceApi.updateMaintenance({
        id: row.id,
        status: '已完成',
        actualDate: new Date().toISOString().split('T')[0]
      } as any)
      if (response.code === 200) {
        ElMessage.success('保养已完成')
        loadData()
      }
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const handleDelete = (row: Maintenance) => {
  ElMessageBox.confirm('确定要删除该保养记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await maintenanceApi.deleteMaintenance(row.id!)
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
          response = await maintenanceApi.updateMaintenance(formData as any)
        } else {
          response = await maintenanceApi.createMaintenance(formData as any)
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
    maintenanceType: '日常保养',
    maintenanceContent: '',
    maintenancePerson: '',
    plannedDate: '',
    actualDate: '',
    status: '待保养',
    cost: 0,
    maintenanceResult: '',
    remark: ''
  })
}

onMounted(() => {
  loadData()
  loadEquipmentList()
})
</script>

<style scoped>
.maintenance-management {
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
