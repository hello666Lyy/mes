<template>
  <div class="production-record">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>生产记录管理</span>
          <el-button type="primary" @click="handleAdd">新增记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="记录编号">
          <el-input v-model="queryParams.recordNo" placeholder="请输入记录编号" clearable />
        </el-form-item>
        <el-form-item label="订单编号">
          <el-input v-model="queryParams.orderNo" placeholder="请输入订单编号" clearable />
        </el-form-item>
        <el-form-item label="产品名称">
          <el-input v-model="queryParams.productName" placeholder="请输入产品名称" clearable />
        </el-form-item>
        <el-form-item label="工序名称">
          <el-input v-model="queryParams.processName" placeholder="请输入工序名称" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="进行中" value="进行中" />
            <el-option label="已完成" value="已完成" />
            <el-option label="已取消" value="已取消" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="recordNo" label="记录编号" width="150" />
        <el-table-column prop="orderNo" label="订单编号" width="150" />
        <el-table-column prop="productName" label="产品名称" width="150" />
        <el-table-column prop="productCode" label="产品编码" width="120" />
        <el-table-column prop="processName" label="工序名称" width="120" />
        <el-table-column prop="processCode" label="工序编码" width="120" />
        <el-table-column prop="producedQuantity" label="生产数量" width="100" />
        <el-table-column prop="qualifiedQuantity" label="合格数量" width="100" />
        <el-table-column prop="defectiveQuantity" label="不合格数量" width="100" />
        <el-table-column prop="qualifiedRate" label="合格率" width="100">
          <template #default="{ row }">
            {{ row.qualifiedRate ? row.qualifiedRate + '%' : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="equipmentName" label="设备名称" width="120" />
        <el-table-column prop="operatorName" label="操作人" width="100" />
        <el-table-column prop="startTime" label="开始时间" width="160" />
        <el-table-column prop="endTime" label="结束时间" width="160" />
        <el-table-column prop="actualTime" label="实际用时(分钟)" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" width="150" />
        <el-table-column label="操作" width="240" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === '进行中'">编辑</el-button>
            <el-button type="success" link @click="handleComplete(row)" v-if="row.status === '进行中'">完成</el-button>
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
      width="700px"
      @close="handleDialogClose"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="记录编号" prop="recordNo">
          <el-input v-model="formData.recordNo" placeholder="请输入记录编号" />
        </el-form-item>
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="formData.orderNo" placeholder="请输入订单编号" />
        </el-form-item>
        <el-form-item label="产品名称" prop="productName">
          <el-input v-model="formData.productName" placeholder="请输入产品名称" />
        </el-form-item>
        <el-form-item label="产品编码" prop="productCode">
          <el-input v-model="formData.productCode" placeholder="请输入产品编码" />
        </el-form-item>
        <el-form-item label="工序名称" prop="processName">
          <el-input v-model="formData.processName" placeholder="请输入工序名称" />
        </el-form-item>
        <el-form-item label="工序编码" prop="processCode">
          <el-input v-model="formData.processCode" placeholder="请输入工序编码" />
        </el-form-item>
        <el-form-item label="生产数量" prop="producedQuantity">
          <el-input-number v-model="formData.producedQuantity" :min="1" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="合格数量" prop="qualifiedQuantity">
          <el-input-number v-model="formData.qualifiedQuantity" :min="0" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="不合格数量" prop="defectiveQuantity">
          <el-input-number v-model="formData.defectiveQuantity" :min="0" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="设备名称" prop="equipmentName">
          <el-input v-model="formData.equipmentName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="操作人" prop="operatorName">
          <el-input v-model="formData.operatorName" placeholder="请输入操作人" />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-date-picker v-model="formData.startTime" type="datetime" placeholder="请选择开始时间" style="width: 100%" />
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
import * as recordApi from '@/api/mes/record'
import type { ProductionRecord } from '@/api/mes/record'

const tableData = ref<ProductionRecord[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  recordNo: '',
  orderNo: '',
  productName: '',
  processName: '',
  status: ''
})

const formData = reactive<ProductionRecord>({
  id: undefined,
  recordNo: '',
  orderId: undefined,
  orderNo: '',
  productName: '',
  productCode: '',
  processId: undefined,
  processName: '',
  processCode: '',
  producedQuantity: 0,
  qualifiedQuantity: 0,
  defectiveQuantity: 0,
  qualifiedRate: undefined,
  equipmentId: '',
  equipmentName: '',
  operatorId: '',
  operatorName: '',
  startTime: '',
  endTime: '',
  actualTime: undefined,
  status: '进行中',
  remark: ''
})

const formRules: FormRules = {
  recordNo: [{ required: true, message: '请输入记录编号', trigger: 'blur' }],
  orderNo: [{ required: true, message: '请输入订单编号', trigger: 'blur' }],
  productName: [{ required: true, message: '请输入产品名称', trigger: 'blur' }],
  processName: [{ required: true, message: '请输入工序名称', trigger: 'blur' }],
  producedQuantity: [{ required: true, message: '请输入生产数量', trigger: 'blur' }]
}

const getStatusType = (status: string) => {
  switch (status) {
    case '进行中':
      return 'warning'
    case '已完成':
      return 'success'
    case '已取消':
      return 'danger'
    default:
      return 'info'
  }
}

const fetchData = async () => {
  try {
    const response = await recordApi.getRecordList(queryParams)
    tableData.value = response.data.records
    total.value = response.data.total
  } catch (error) {
    ElMessage.error('获取生产记录列表失败')
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  fetchData()
}

const handleReset = () => {
  queryParams.recordNo = ''
  queryParams.orderNo = ''
  queryParams.productName = ''
  queryParams.processName = ''
  queryParams.status = ''
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增生产记录'
  isEdit.value = false
  Object.assign(formData, {
    id: undefined,
    recordNo: '',
    orderId: undefined,
    orderNo: '',
    productName: '',
    productCode: '',
    processId: undefined,
    processName: '',
    processCode: '',
    producedQuantity: 0,
    qualifiedQuantity: 0,
    defectiveQuantity: 0,
    qualifiedRate: undefined,
    equipmentId: '',
    equipmentName: '',
    operatorId: '',
    operatorName: '',
    startTime: '',
    endTime: '',
    actualTime: undefined,
    status: '进行中',
    remark: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row: ProductionRecord) => {
  dialogTitle.value = '编辑生产记录'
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
          await recordApi.updateRecord(formData)
          ElMessage.success('更新成功')
        } else {
          await recordApi.createRecord(formData)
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

const handleComplete = async (row: ProductionRecord) => {
  try {
    await ElMessageBox.confirm('确定要完成该生产记录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await recordApi.completeRecord(row.id!)
    ElMessage.success('完成成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('完成失败')
    }
  }
}

const handleDelete = async (row: ProductionRecord) => {
  try {
    await ElMessageBox.confirm('确定要删除该生产记录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await recordApi.deleteRecord(row.id!)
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
.production-record {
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
