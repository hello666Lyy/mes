<template>
  <div class="inspection-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>设备点检管理</span>
          <el-button type="primary" @click="handleAdd">新增点检记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="queryParams.equipmentCode" placeholder="请输入设备编号" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryParams.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="点检类型">
          <el-select v-model="queryParams.inspectionType" placeholder="请选择点检类型" clearable>
            <el-option label="日常点检" value="日常点检" />
            <el-option label="周点检" value="周点检" />
            <el-option label="月点检" value="月点检" />
            <el-option label="专项点检" value="专项点检" />
          </el-select>
        </el-form-item>
        <el-form-item label="点检状态">
          <el-select v-model="queryParams.status" placeholder="请选择点检状态" clearable>
            <el-option label="待点检" value="待点检" />
            <el-option label="点检中" value="点检中" />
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
        <el-table-column prop="inspectionType" label="点检类型" width="100" />
        <el-table-column prop="inspectionContent" label="点检内容" width="200" show-overflow-tooltip />
        <el-table-column prop="inspectionPerson" label="点检人员" width="100" />
        <el-table-column prop="plannedDate" label="计划日期" width="120" />
        <el-table-column prop="actualDate" label="实际日期" width="120" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="inspectionResult" label="点检结果" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === '待点检' || row.status === '点检中'">编辑</el-button>
            <el-button type="success" link @click="handleComplete(row)" v-if="row.status === '点检中'">完成点检</el-button>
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
            <el-form-item label="点检类型" prop="inspectionType">
              <el-select v-model="formData.inspectionType" placeholder="请选择点检类型" style="width: 100%">
                <el-option label="日常点检" value="日常点检" />
                <el-option label="周点检" value="周点检" />
                <el-option label="月点检" value="月点检" />
                <el-option label="专项点检" value="专项点检" />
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
            <el-form-item label="点检人员" prop="inspectionPerson">
              <el-input v-model="formData.inspectionPerson" placeholder="请输入点检人员" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="点检内容" prop="inspectionContent">
          <el-input
            v-model="formData.inspectionContent"
            type="textarea"
            :rows="3"
            placeholder="请输入点检内容"
          />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="点检状态" prop="status">
              <el-select v-model="formData.status" placeholder="请选择点检状态" style="width: 100%">
                <el-option label="待点检" value="待点检" />
                <el-option label="点检中" value="点检中" />
                <el-option label="已完成" value="已完成" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="点检结果" prop="inspectionResult">
              <el-select v-model="formData.inspectionResult" placeholder="请选择点检结果" style="width: 100%">
                <el-option label="正常" value="正常" />
                <el-option label="异常" value="异常" />
                <el-option label="需维修" value="需维修" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="点检详情" prop="inspectionDetail">
          <el-input
            v-model="formData.inspectionDetail"
            type="textarea"
            :rows="3"
            placeholder="请输入点检详情"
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
import * as inspectionApi from '@/api/mes/inspection'
import * as equipmentApi from '@/api/mes/equipment'
import type { Inspection } from '@/api/mes/inspection'
import type { Equipment } from '@/api/mes/equipment'

const tableData = ref<Inspection[]>([])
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
  inspectionType: '',
  status: ''
})

const formData = reactive<Partial<Inspection>>({
  equipmentId: undefined,
  equipmentCode: '',
  equipmentName: '',
  inspectionType: '日常点检',
  inspectionContent: '',
  inspectionPerson: '',
  plannedDate: '',
  actualDate: '',
  status: '待点检',
  inspectionResult: '正常',
  inspectionDetail: '',
  remark: ''
})

const formRules: FormRules = {
  equipmentId: [
    { required: true, message: '请选择设备', trigger: 'change' }
  ],
  inspectionType: [
    { required: true, message: '请选择点检类型', trigger: 'change' }
  ],
  plannedDate: [
    { required: true, message: '请选择计划日期', trigger: 'change' }
  ],
  inspectionPerson: [
    { required: true, message: '请输入点检人员', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择点检状态', trigger: 'change' }
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    '待点检': 'info',
    '点检中': 'warning',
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
  queryParams.inspectionType = ''
  queryParams.status = ''
  queryParams.pageNum = 1
  handleSearch()
}

const loadData = async () => {
  try {
    const response = await inspectionApi.getInspectionList(queryParams)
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
  dialogTitle.value = '新增点检记录'
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

const handleEdit = (row: Inspection) => {
  dialogTitle.value = '编辑点检记录'
  isEdit.value = true
  dialogVisible.value = true
  Object.assign(formData, row)
}

const handleComplete = (row: Inspection) => {
  ElMessageBox.confirm('确定要完成该点检记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await inspectionApi.updateInspection({
        id: row.id,
        status: '已完成',
        actualDate: new Date().toISOString().split('T')[0]
      } as any)
      if (response.code === 200) {
        ElMessage.success('点检已完成')
        loadData()
      }
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const handleDelete = (row: Inspection) => {
  ElMessageBox.confirm('确定要删除该点检记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await inspectionApi.deleteInspection(row.id!)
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
          response = await inspectionApi.updateInspection(formData as any)
        } else {
          response = await inspectionApi.createInspection(formData as any)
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
    inspectionType: '日常点检',
    inspectionContent: '',
    inspectionPerson: '',
    plannedDate: '',
    actualDate: '',
    status: '待点检',
    inspectionResult: '正常',
    inspectionDetail: '',
    remark: ''
  })
}

onMounted(() => {
  loadData()
  loadEquipmentList()
})
</script>

<style scoped>
.inspection-management {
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
