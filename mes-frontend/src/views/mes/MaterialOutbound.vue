<template>
  <div class="material-outbound">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>出库管理</span>
          <el-button type="primary" @click="handleAdd">新增出库</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="物料编码">
          <el-input v-model="queryParams.materialCode" placeholder="请输入物料编码" clearable />
        </el-form-item>
        <el-form-item label="物料名称">
          <el-input v-model="queryParams.materialName" placeholder="请输入物料名称" clearable />
        </el-form-item>
        <el-form-item label="出库单号">
          <el-input v-model="queryParams.outboundNo" placeholder="请输入出库单号" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="已出库" :value="1" />
            <el-option label="已取消" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="outboundNo" label="出库单号" width="150" />
        <el-table-column prop="materialCode" label="物料编码" width="120" />
        <el-table-column prop="materialName" label="物料名称" width="150" />
        <el-table-column prop="materialType" label="物料类型" width="100" />
        <el-table-column prop="specification" label="规格型号" width="150" />
        <el-table-column prop="unit" label="单位" width="80" />
        <el-table-column prop="outboundQuantity" label="出库数量" width="120" />
        <el-table-column prop="unitPrice" label="单价" width="100" />
        <el-table-column prop="totalPrice" label="总金额" width="120" />
        <el-table-column prop="receiver" label="接收人" width="150" />
        <el-table-column prop="outboundDate" label="出库日期" width="120" />
        <el-table-column prop="outboundType" label="出库类型" width="100" />
        <el-table-column prop="operator" label="操作人" width="100" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '已出库' : '已取消' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" />
        <el-table-column label="操作" width="240" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)" v-if="row.status === 1">编辑</el-button>
            <el-button type="warning" link @click="handleCancel(row)" v-if="row.status === 1">取消</el-button>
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
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="100px">
        <el-form-item label="物料编码" prop="materialCode">
          <el-input v-model="formData.materialCode" placeholder="请输入物料编码" @blur="handleMaterialCodeBlur" />
        </el-form-item>
        <el-form-item label="物料名称" prop="materialName">
          <el-input v-model="formData.materialName" placeholder="请输入物料名称" />
        </el-form-item>
        <el-form-item label="物料类型" prop="materialType">
          <el-select v-model="formData.materialType" placeholder="请选择物料类型" style="width: 100%">
            <el-option label="原材料" value="原材料" />
            <el-option label="半成品" value="半成品" />
            <el-option label="成品" value="成品" />
          </el-select>
        </el-form-item>
        <el-form-item label="规格型号" prop="specification">
          <el-input v-model="formData.specification" placeholder="请输入规格型号" />
        </el-form-item>
        <el-form-item label="单位" prop="unit">
          <el-input v-model="formData.unit" placeholder="请输入单位" />
        </el-form-item>
        <el-form-item label="出库数量" prop="outboundQuantity">
          <el-input-number v-model="formData.outboundQuantity" :min="0.01" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="单价" prop="unitPrice">
          <el-input-number v-model="formData.unitPrice" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="接收人" prop="receiver">
          <el-input v-model="formData.receiver" placeholder="请输入接收人" />
        </el-form-item>
        <el-form-item label="出库日期" prop="outboundDate">
          <el-date-picker v-model="formData.outboundDate" type="date" placeholder="请选择出库日期" style="width: 100%" />
        </el-form-item>
        <el-form-item label="出库类型" prop="outboundType">
          <el-select v-model="formData.outboundType" placeholder="请选择出库类型" style="width: 100%">
            <el-option label="销售出库" value="销售出库" />
            <el-option label="生产出库" value="生产出库" />
            <el-option label="领料出库" value="领料出库" />
            <el-option label="其他出库" value="其他出库" />
          </el-select>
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
import * as outboundApi from '@/api/mes/outbound'
import * as materialApi from '@/api/mes/material'
import type { MaterialOutbound } from '@/api/mes/outbound'
import type { Material } from '@/api/mes/material'

const tableData = ref<MaterialOutbound[]>([])
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  materialCode: '',
  materialName: '',
  outboundNo: '',
  status: undefined as number | undefined
})

const formData = reactive<MaterialOutbound>({
  id: undefined,
  outboundNo: '',
  materialId: 0,
  materialCode: '',
  materialName: '',
  materialType: '',
  specification: '',
  unit: '',
  outboundQuantity: 0,
  unitPrice: 0,
  totalPrice: 0,
  receiver: '',
  outboundDate: '',
  outboundType: '',
  operator: '',
  status: 1,
  remark: ''
})

const formRules: FormRules = {
  materialCode: [{ required: true, message: '请输入物料编码', trigger: 'blur' }],
  materialName: [{ required: true, message: '请输入物料名称', trigger: 'blur' }],
  materialType: [{ required: true, message: '请选择物料类型', trigger: 'change' }],
  unit: [{ required: true, message: '请输入单位', trigger: 'blur' }],
  outboundQuantity: [{ required: true, message: '请输入出库数量', trigger: 'blur' }],
  unitPrice: [{ required: true, message: '请输入单价', trigger: 'blur' }]
}

const fetchData = async () => {
  try {
    const response = await outboundApi.getOutboundList(queryParams)
    tableData.value = response.data.records
    total.value = response.data.total
  } catch (error) {
    ElMessage.error('获取出库列表失败')
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  fetchData()
}

const handleReset = () => {
  queryParams.materialCode = ''
  queryParams.materialName = ''
  queryParams.outboundNo = ''
  queryParams.status = undefined
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增出库'
  isEdit.value = false
  Object.assign(formData, {
    id: undefined,
    outboundNo: '',
    materialId: 0,
    materialCode: '',
    materialName: '',
    materialType: '',
    specification: '',
    unit: '',
    outboundQuantity: 0,
    unitPrice: 0,
    totalPrice: 0,
    receiver: '',
    outboundDate: '',
    outboundType: '',
    operator: '',
    status: 1,
    remark: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row: MaterialOutbound) => {
  dialogTitle.value = '编辑出库'
  isEdit.value = true
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleMaterialCodeBlur = async () => {
  if (formData.materialCode && !isEdit.value) {
    try {
      const response = await materialApi.getMaterialByCode(formData.materialCode)
      const material = response.data
      if (material) {
        formData.materialId = material.id!
        formData.materialName = material.materialName
        formData.materialType = material.materialType
        formData.specification = material.specification || ''
        formData.unit = material.unit
        formData.unitPrice = material.unitPrice || 0
      }
    } catch (error) {
      ElMessage.warning('未找到该物料')
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await outboundApi.updateOutbound(formData)
          ElMessage.success('更新成功')
        } else {
          await outboundApi.createOutbound(formData)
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

const handleCancel = async (row: MaterialOutbound) => {
  try {
    await ElMessageBox.confirm('确定要取消该出库单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await outboundApi.cancelOutbound(row.id!)
    ElMessage.success('取消成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('取消失败')
    }
  }
}

const handleDelete = async (row: MaterialOutbound) => {
  try {
    await ElMessageBox.confirm('确定要删除该出库单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await outboundApi.deleteOutbound(row.id!)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleDialogClose = () => {
  formRef.value?.resetFields()
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.material-outbound {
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
