<template>
  <div class="production-process">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>工序管理</span>
          <el-button type="primary" @click="handleAdd">新增工序</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="工序编码">
          <el-input v-model="queryParams.processCode" placeholder="请输入工序编码" clearable />
        </el-form-item>
        <el-form-item label="工序名称">
          <el-input v-model="queryParams.processName" placeholder="请输入工序名称" clearable />
        </el-form-item>
        <el-form-item label="工序类型">
          <el-select v-model="queryParams.processType" placeholder="请选择工序类型" clearable>
            <el-option label="加工工序" value="加工工序" />
            <el-option label="装配工序" value="装配工序" />
            <el-option label="检验工序" value="检验工序" />
            <el-option label="包装工序" value="包装工序" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="启用" value="启用" />
            <el-option label="停用" value="停用" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="processCode" label="工序编码" width="150" />
        <el-table-column prop="processName" label="工序名称" width="150" />
        <el-table-column prop="processType" label="工序类型" width="120" />
        <el-table-column prop="productType" label="产品类型" width="120" />
        <el-table-column prop="sequence" label="工序顺序" width="100" />
        <el-table-column prop="equipmentName" label="设备名称" width="150" />
        <el-table-column prop="standardTime" label="标准时间(分钟)" width="130" />
        <el-table-column prop="standardCost" label="标准成本" width="100" />
        <el-table-column prop="qualityStandard" label="质量标准" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === '启用' ? 'success' : 'danger'">
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" width="150" />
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
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="工序编码" prop="processCode">
          <el-input v-model="formData.processCode" placeholder="请输入工序编码" />
        </el-form-item>
        <el-form-item label="工序名称" prop="processName">
          <el-input v-model="formData.processName" placeholder="请输入工序名称" />
        </el-form-item>
        <el-form-item label="工序类型" prop="processType">
          <el-select v-model="formData.processType" placeholder="请选择工序类型" style="width: 100%">
            <el-option label="加工工序" value="加工工序" />
            <el-option label="装配工序" value="装配工序" />
            <el-option label="检验工序" value="检验工序" />
            <el-option label="包装工序" value="包装工序" />
          </el-select>
        </el-form-item>
        <el-form-item label="产品类型" prop="productType">
          <el-input v-model="formData.productType" placeholder="请输入产品类型" />
        </el-form-item>
        <el-form-item label="工序顺序" prop="sequence">
          <el-input-number v-model="formData.sequence" :min="1" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="设备名称" prop="equipmentName">
          <el-input v-model="formData.equipmentName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="标准时间(分钟)" prop="standardTime">
          <el-input-number v-model="formData.standardTime" :min="0" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="标准成本" prop="standardCost">
          <el-input-number v-model="formData.standardCost" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="质量标准" prop="qualityStandard">
          <el-input v-model="formData.qualityStandard" type="textarea" :rows="3" placeholder="请输入质量标准" />
        </el-form-item>
        <el-form-item label="操作指导" prop="operationGuide">
          <el-input v-model="formData.operationGuide" type="textarea" :rows="4" placeholder="请输入操作指导" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="formData.status">
            <el-radio label="启用">启用</el-radio>
            <el-radio label="停用">停用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="formData.remark" type="textarea" placeholder="请输入备注" />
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
import * as processApi from '@/api/mes/process'
import type { ProductionProcess } from '@/api/mes/process'

const tableData = ref<ProductionProcess[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  processCode: '',
  processName: '',
  processType: '',
  status: ''
})

const formData = reactive<ProductionProcess>({
  id: undefined,
  processCode: '',
  processName: '',
  processType: '',
  productType: '',
  sequence: 1,
  equipmentId: '',
  equipmentName: '',
  standardTime: 0,
  standardCost: 0,
  qualityStandard: '',
  operationGuide: '',
  status: '启用',
  remark: ''
})

const formRules: FormRules = {
  processCode: [{ required: true, message: '请输入工序编码', trigger: 'blur' }],
  processName: [{ required: true, message: '请输入工序名称', trigger: 'blur' }],
  processType: [{ required: true, message: '请选择工序类型', trigger: 'change' }],
  sequence: [{ required: true, message: '请输入工序顺序', trigger: 'blur' }]
}

const fetchData = async () => {
  try {
    const response = await processApi.getProcessList(queryParams)
    tableData.value = response.data.records
    total.value = response.data.total
  } catch (error) {
    ElMessage.error('获取工序列表失败')
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  fetchData()
}

const handleReset = () => {
  queryParams.processCode = ''
  queryParams.processName = ''
  queryParams.processType = ''
  queryParams.status = ''
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增工序'
  isEdit.value = false
  Object.assign(formData, {
    id: undefined,
    processCode: '',
    processName: '',
    processType: '',
    productType: '',
    sequence: 1,
    equipmentId: '',
    equipmentName: '',
    standardTime: 0,
    standardCost: 0,
    qualityStandard: '',
    operationGuide: '',
    status: '启用',
    remark: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row: ProductionProcess) => {
  dialogTitle.value = '编辑工序'
  isEdit.value = true
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await processApi.updateProcess(formData)
          ElMessage.success('更新成功')
        } else {
          await processApi.createProcess(formData)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        fetchData()
      } catch (error) {
        ElMessage.error(isEdit.value ? '更新失败' : '创建失败')
      }
    }
  })
}

const handleDelete = async (row: ProductionProcess) => {
  try {
    await ElMessageBox.confirm('确定要删除该工序吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await processApi.deleteProcess(row.id!)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleDialogClose = () => {
  if (formRef.value) {
    formRef.value.resetFields()
  }
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.production-process {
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
