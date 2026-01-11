<template>
  <div class="production-order">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>生产订单管理</span>
          <el-button type="primary" @click="handleAdd">新增订单</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="订单编号">
          <el-input v-model="queryParams.orderNo" placeholder="请输入订单编号" clearable />
        </el-form-item>
        <el-form-item label="产品名称">
          <el-input v-model="queryParams.productName" placeholder="请输入产品名称" clearable />
        </el-form-item>
        <el-form-item label="产品编码">
          <el-input v-model="queryParams.productCode" placeholder="请输入产品编码" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="待生产" value="待生产" />
            <el-option label="生产中" value="生产中" />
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
        <el-table-column prop="orderNo" label="订单编号" width="150" />
        <el-table-column prop="productName" label="产品名称" width="150" />
        <el-table-column prop="productCode" label="产品编码" width="120" />
        <el-table-column prop="productType" label="产品类型" width="120" />
        <el-table-column prop="specification" label="规格型号" width="150" />
        <el-table-column prop="planQuantity" label="计划数量" width="100" />
        <el-table-column prop="completedQuantity" label="完成数量" width="100" />
        <el-table-column prop="unitPrice" label="单价" width="100" />
        <el-table-column prop="totalAmount" label="总金额" width="120" />
        <el-table-column prop="planStartDate" label="计划开始日期" width="120" />
        <el-table-column prop="planEndDate" label="计划结束日期" width="120" />
        <el-table-column prop="actualStartDate" label="实际开始日期" width="120" />
        <el-table-column prop="actualEndDate" label="实际结束日期" width="120" />
        <el-table-column prop="customerName" label="客户名称" width="150" />
        <el-table-column prop="priority" label="优先级" width="100">
          <template #default="{ row }">
            <el-tag :type="getPriorityType(row.priority)">
              {{ row.priority }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operator" label="操作人" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" width="150" />
        <el-table-column label="操作" width="300" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === '待生产'">编辑</el-button>
            <el-button type="success" link @click="handleStart(row)" v-if="row.status === '待生产'">开始生产</el-button>
            <el-button type="warning" link @click="handleComplete(row)" v-if="row.status === '生产中'">完成订单</el-button>
            <el-button type="danger" link @click="handleCancel(row)" v-if="row.status === '待生产' || row.status === '生产中'">取消订单</el-button>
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
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="formData.orderNo" placeholder="请输入订单编号" />
        </el-form-item>
        <el-form-item label="产品名称" prop="productName">
          <el-input v-model="formData.productName" placeholder="请输入产品名称" />
        </el-form-item>
        <el-form-item label="产品编码" prop="productCode">
          <el-input v-model="formData.productCode" placeholder="请输入产品编码" />
        </el-form-item>
        <el-form-item label="产品类型" prop="productType">
          <el-input v-model="formData.productType" placeholder="请输入产品类型" />
        </el-form-item>
        <el-form-item label="规格型号" prop="specification">
          <el-input v-model="formData.specification" placeholder="请输入规格型号" />
        </el-form-item>
        <el-form-item label="计划数量" prop="planQuantity">
          <el-input-number v-model="formData.planQuantity" :min="1" :precision="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="单价" prop="unitPrice">
          <el-input-number v-model="formData.unitPrice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="计划开始日期" prop="planStartDate">
          <el-date-picker v-model="formData.planStartDate" type="date" placeholder="请选择计划开始日期" style="width: 100%" />
        </el-form-item>
        <el-form-item label="计划结束日期" prop="planEndDate">
          <el-date-picker v-model="formData.planEndDate" type="date" placeholder="请选择计划结束日期" style="width: 100%" />
        </el-form-item>
        <el-form-item label="客户名称" prop="customerName">
          <el-input v-model="formData.customerName" placeholder="请输入客户名称" />
        </el-form-item>
        <el-form-item label="优先级" prop="priority">
          <el-radio-group v-model="formData.priority">
            <el-radio label="高">高</el-radio>
            <el-radio label="中">中</el-radio>
            <el-radio label="低">低</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="操作人" prop="operator">
          <el-input v-model="formData.operator" placeholder="请输入操作人" />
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
import * as orderApi from '@/api/mes/order'
import type { ProductionOrder } from '@/api/mes/order'

const tableData = ref<ProductionOrder[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  orderNo: '',
  productName: '',
  productCode: '',
  status: ''
})

const formData = reactive<ProductionOrder>({
  id: undefined,
  orderNo: '',
  productName: '',
  productCode: '',
  productType: '',
  specification: '',
  planQuantity: 0,
  completedQuantity: 0,
  unitPrice: 0,
  totalAmount: 0,
  planStartDate: '',
  planEndDate: '',
  actualStartDate: '',
  actualEndDate: '',
  customerId: '',
  customerName: '',
  priority: '中',
  status: '待生产',
  operator: '',
  remark: ''
})

const formRules: FormRules = {
  orderNo: [{ required: true, message: '请输入订单编号', trigger: 'blur' }],
  productName: [{ required: true, message: '请输入产品名称', trigger: 'blur' }],
  planQuantity: [{ required: true, message: '请输入计划数量', trigger: 'blur' }]
}

const getStatusType = (status: string) => {
  switch (status) {
    case '待生产':
      return 'info'
    case '生产中':
      return 'warning'
    case '已完成':
      return 'success'
    case '已取消':
      return 'danger'
    default:
      return 'info'
  }
}

const getPriorityType = (priority: string) => {
  switch (priority) {
    case '高':
      return 'danger'
    case '中':
      return 'warning'
    case '低':
      return 'info'
    default:
      return 'info'
  }
}

const fetchData = async () => {
  try {
    const response = await orderApi.getOrderList(queryParams)
    tableData.value = response.data.records
    total.value = response.data.total
  } catch (error) {
    ElMessage.error('获取生产订单列表失败')
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  fetchData()
}

const handleReset = () => {
  queryParams.orderNo = ''
  queryParams.productName = ''
  queryParams.productCode = ''
  queryParams.status = ''
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增生产订单'
  isEdit.value = false
  Object.assign(formData, {
    id: undefined,
    orderNo: '',
    productName: '',
    productCode: '',
    productType: '',
    specification: '',
    planQuantity: 0,
    completedQuantity: 0,
    unitPrice: 0,
    totalAmount: 0,
    planStartDate: '',
    planEndDate: '',
    actualStartDate: '',
    actualEndDate: '',
    customerId: '',
    customerName: '',
    priority: '中',
    status: '待生产',
    operator: '',
    remark: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row: ProductionOrder) => {
  dialogTitle.value = '编辑生产订单'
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
          await orderApi.updateOrder(formData)
          ElMessage.success('更新成功')
        } else {
          await orderApi.createOrder(formData)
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

const handleStart = async (row: ProductionOrder) => {
  try {
    await ElMessageBox.confirm('确定要开始生产该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await orderApi.startOrder(row.id!)
    ElMessage.success('开始生产成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('开始生产失败')
    }
  }
}

const handleComplete = async (row: ProductionOrder) => {
  try {
    await ElMessageBox.confirm('确定要完成该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await orderApi.completeOrder(row.id!)
    ElMessage.success('完成订单成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('完成订单失败')
    }
  }
}

const handleCancel = async (row: ProductionOrder) => {
  try {
    await ElMessageBox.confirm('确定要取消该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await orderApi.cancelOrder(row.id!)
    ElMessage.success('取消订单成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('取消订单失败')
    }
  }
}

const handleDelete = async (row: ProductionOrder) => {
  try {
    await ElMessageBox.confirm('确定要删除该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await orderApi.deleteOrder(row.id!)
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
.production-order {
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
