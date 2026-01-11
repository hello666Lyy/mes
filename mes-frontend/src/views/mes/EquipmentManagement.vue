<template>
  <div class="equipment-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>设备档案管理</span>
          <el-button type="primary" @click="handleAdd">新增设备</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="queryParams.equipmentCode" placeholder="请输入设备编号" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryParams.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="设备类型">
          <el-select v-model="queryParams.equipmentType" placeholder="请选择设备类型" clearable>
            <el-option label="生产设备" value="生产设备" />
            <el-option label="检测设备" value="检测设备" />
            <el-option label="辅助设备" value="辅助设备" />
            <el-option label="运输设备" value="运输设备" />
          </el-select>
        </el-form-item>
        <el-form-item label="设备状态">
          <el-select v-model="queryParams.status" placeholder="请选择设备状态" clearable>
            <el-option label="正常" value="正常" />
            <el-option label="维修中" value="维修中" />
            <el-option label="停机" value="停机" />
            <el-option label="报废" value="报废" />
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
        <el-table-column prop="equipmentType" label="设备类型" width="100" />
        <el-table-column prop="model" label="规格型号" width="120" />
        <el-table-column prop="manufacturer" label="制造商" width="150" />
        <el-table-column prop="serialNumber" label="序列号" width="120" />
        <el-table-column prop="location" label="存放位置" width="100" />
        <el-table-column prop="responsiblePerson" label="负责人" width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="lastMaintenanceDate" label="上次保养日期" width="120" />
        <el-table-column prop="nextMaintenanceDate" label="下次保养日期" width="120" />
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
            <el-form-item label="设备编号" prop="equipmentCode">
              <el-input v-model="formData.equipmentCode" placeholder="请输入设备编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="equipmentName">
              <el-input v-model="formData.equipmentName" placeholder="请输入设备名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设备类型" prop="equipmentType">
              <el-select v-model="formData.equipmentType" placeholder="请选择设备类型" style="width: 100%">
                <el-option label="生产设备" value="生产设备" />
                <el-option label="检测设备" value="检测设备" />
                <el-option label="辅助设备" value="辅助设备" />
                <el-option label="运输设备" value="运输设备" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格型号" prop="model">
              <el-input v-model="formData.model" placeholder="请输入规格型号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="制造商" prop="manufacturer">
              <el-input v-model="formData.manufacturer" placeholder="请输入制造商" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="序列号" prop="serialNumber">
              <el-input v-model="formData.serialNumber" placeholder="请输入序列号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="制造日期" prop="manufactureDate">
              <el-date-picker
                v-model="formData.manufactureDate"
                type="date"
                placeholder="选择制造日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采购日期" prop="purchaseDate">
              <el-date-picker
                v-model="formData.purchaseDate"
                type="date"
                placeholder="选择采购日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="安装日期" prop="installationDate">
              <el-date-picker
                v-model="formData.installationDate"
                type="date"
                placeholder="选择安装日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="存放位置" prop="location">
              <el-input v-model="formData.location" placeholder="请输入存放位置" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="responsiblePerson">
              <el-input v-model="formData.responsiblePerson" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备状态" prop="status">
              <el-select v-model="formData.status" placeholder="请选择设备状态" style="width: 100%">
                <el-option label="正常" value="正常" />
                <el-option label="维修中" value="维修中" />
                <el-option label="停机" value="停机" />
                <el-option label="报废" value="报废" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="保养周期(天)" prop="maintenanceCycle">
              <el-input-number v-model="formData.maintenanceCycle" :min="1" :max="365" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="额定功率(kW)" prop="ratedPower">
              <el-input-number v-model="formData.ratedPower" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="额定电压(V)" prop="ratedVoltage">
              <el-input v-model="formData.ratedVoltage" placeholder="请输入额定电压" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="额定电流(A)" prop="ratedCurrent">
              <el-input v-model="formData.ratedCurrent" placeholder="请输入额定电流" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设备价值(元)" prop="equipmentValue">
              <el-input-number v-model="formData.equipmentValue" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="折旧年限(年)" prop="depreciationYears">
              <el-input-number v-model="formData.depreciationYears" :min="1" :max="50" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="formData.remark"
            type="textarea"
            :rows="3"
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
import * as equipmentApi from '@/api/mes/equipment'
import type { Equipment } from '@/api/mes/equipment'

const tableData = ref<Equipment[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  equipmentCode: '',
  equipmentName: '',
  equipmentType: '',
  status: ''
})

const formData = reactive<Partial<Equipment>>({
  equipmentCode: '',
  equipmentName: '',
  equipmentType: '',
  model: '',
  manufacturer: '',
  manufactureDate: '',
  purchaseDate: '',
  installationDate: '',
  serialNumber: '',
  location: '',
  responsiblePerson: '',
  status: '正常',
  maintenanceCycle: 30,
  ratedPower: 0,
  ratedVoltage: '',
  ratedCurrent: '',
  equipmentValue: 0,
  depreciationYears: 10,
  remark: ''
})

const formRules: FormRules = {
  equipmentCode: [
    { required: true, message: '请输入设备编号', trigger: 'blur' }
  ],
  equipmentName: [
    { required: true, message: '请输入设备名称', trigger: 'blur' }
  ],
  equipmentType: [
    { required: true, message: '请选择设备类型', trigger: 'change' }
  ],
  status: [
    { required: true, message: '请选择设备状态', trigger: 'change' }
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    '正常': 'success',
    '维修中': 'warning',
    '停机': 'info',
    '报废': 'danger'
  }
  return typeMap[status] || ''
}

const handleSearch = () => {
  loadData()
}

const handleReset = () => {
  queryParams.equipmentCode = ''
  queryParams.equipmentName = ''
  queryParams.equipmentType = ''
  queryParams.status = ''
  queryParams.pageNum = 1
  handleSearch()
}

const loadData = async () => {
  try {
    const response = await equipmentApi.getEquipmentList(queryParams)
    if (response.code === 200) {
      tableData.value = response.data.records
      total.value = response.data.total
    }
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增设备'
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

const handleEdit = (row: Equipment) => {
  dialogTitle.value = '编辑设备'
  isEdit.value = true
  dialogVisible.value = true
  Object.assign(formData, row)
}

const handleDelete = (row: Equipment) => {
  ElMessageBox.confirm('确定要删除该设备吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response = await equipmentApi.deleteEquipment(row.id!)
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
          response = await equipmentApi.updateEquipment(formData as any)
        } else {
          response = await equipmentApi.createEquipment(formData as any)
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
    equipmentCode: '',
    equipmentName: '',
    equipmentType: '',
    model: '',
    manufacturer: '',
    manufactureDate: '',
    purchaseDate: '',
    installationDate: '',
    serialNumber: '',
    location: '',
    responsiblePerson: '',
    status: '正常',
    maintenanceCycle: 30,
    ratedPower: 0,
    ratedVoltage: '',
    ratedCurrent: '',
    equipmentValue: 0,
    depreciationYears: 10,
    remark: ''
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.equipment-management {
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
