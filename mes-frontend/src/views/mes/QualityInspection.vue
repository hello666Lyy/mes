<template>
  <div class="quality-inspection">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>质量检验管理</span>
          <el-button type="primary" @click="handleAdd">新增检验</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="检验编号">
          <el-input v-model="queryParams.inspectionNo" placeholder="请输入检验编号" clearable />
        </el-form-item>
        <el-form-item label="检验名称">
          <el-input v-model="queryParams.inspectionName" placeholder="请输入检验名称" clearable />
        </el-form-item>
        <el-form-item label="检验类型">
          <el-select v-model="queryParams.inspectionType" placeholder="请选择检验类型" clearable>
            <el-option label="来料检验" value="来料检验" />
            <el-option label="过程检验" value="过程检验" />
            <el-option label="成品检验" value="成品检验" />
            <el-option label="出货检验" value="出货检验" />
          </el-select>
        </el-form-item>
        <el-form-item label="检验结果">
          <el-select v-model="queryParams.inspectionResult" placeholder="请选择检验结果" clearable>
            <el-option label="合格" value="合格" />
            <el-option label="不合格" value="不合格" />
            <el-option label="待检验" value="待检验" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="待检验" value="待检验" />
            <el-option label="检验中" value="检验中" />
            <el-option label="已完成" value="已完成" />
          </el-select>
        </el-form-item>
        <el-form-item label="关联订单">
          <el-input v-model="queryParams.relatedOrderNo" placeholder="请输入订单编号" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="inspectionNo" label="检验编号" width="150" />
        <el-table-column prop="inspectionName" label="检验名称" width="150" />
        <el-table-column prop="inspectionType" label="检验类型" width="100" />
        <el-table-column prop="relatedOrderNo" label="关联订单" width="120" />
        <el-table-column prop="materialCode" label="物料编码" width="120" />
        <el-table-column prop="materialName" label="物料名称" width="150" />
        <el-table-column prop="inspectionDate" label="检验日期" width="120" />
        <el-table-column prop="inspectionPerson" label="检验人" width="100" />
        <el-table-column prop="inspectionResult" label="检验结果" width="100">
          <template #default="{ row }">
            <el-tag :type="getResultType(row.inspectionResult)">{{ row.inspectionResult }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="qualifiedCount" label="合格数量" width="100" />
        <el-table-column prop="unqualifiedCount" label="不合格数量" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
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
            <el-form-item label="检验名称" prop="inspectionName">
              <el-input v-model="formData.inspectionName" placeholder="请输入检验名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检验类型" prop="inspectionType">
              <el-select v-model="formData.inspectionType" placeholder="请选择检验类型" style="width: 100%">
                <el-option label="来料检验" value="来料检验" />
                <el-option label="过程检验" value="过程检验" />
                <el-option label="成品检验" value="成品检验" />
                <el-option label="出货检验" value="出货检验" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="关联订单">
              <el-input v-model="formData.relatedOrderNo" placeholder="请输入订单编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批次号">
              <el-input v-model="formData.relatedBatchNo" placeholder="请输入批次号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="物料编码">
              <el-input v-model="formData.materialCode" placeholder="请输入物料编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物料名称">
              <el-input v-model="formData.materialName" placeholder="请输入物料名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="检验标准">
          <el-input v-model="formData.inspectionStandard" type="textarea" :rows="2" placeholder="请输入检验标准" />
        </el-form-item>
        <el-form-item label="检验方法">
          <el-input v-model="formData.inspectionMethod" placeholder="请输入检验方法" />
        </el-form-item>
        <el-form-item label="检验项目">
          <el-input v-model="formData.inspectionItems" type="textarea" :rows="2" placeholder="请输入检验项目" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="检验日期">
              <el-date-picker
                v-model="formData.inspectionDate"
                type="date"
                placeholder="请选择检验日期"
                style="width: 100%"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检验人">
              <el-input v-model="formData.inspectionPerson" placeholder="请输入检验人" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="检验结果">
              <el-select v-model="formData.inspectionResult" placeholder="请选择检验结果" style="width: 100%">
                <el-option label="合格" value="合格" />
                <el-option label="不合格" value="不合格" />
                <el-option label="待检验" value="待检验" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="合格数量">
              <el-input-number v-model="formData.qualifiedCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="不合格数量">
              <el-input-number v-model="formData.unqualifiedCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="处理措施">
          <el-input v-model="formData.handlingMeasures" type="textarea" :rows="2" placeholder="请输入处理措施" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="formData.remark" type="textarea" :rows="2" placeholder="请输入备注" />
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
import { ElMessage, ElMessageBox } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import * as qualityApi from '@/api/quality'
import type { QualityInspection as QualityInspectionType } from '@/api/quality'

interface QualityInspection {
  id?: number
  inspectionNo?: string
  inspectionName: string
  inspectionType: string
  relatedOrderNo?: string
  relatedBatchNo?: string
  materialCode?: string
  materialName?: string
  inspectionStandard?: string
  inspectionMethod?: string
  inspectionItems?: string
  inspectionDate?: string
  inspectionPerson?: string
  inspectionResult?: string
  qualifiedCount?: number
  unqualifiedCount?: number
  handlingMeasures?: string
  remark?: string
  status?: string
  createTime?: string
}

const formRef = ref<FormInstance>()
const dialogVisible = ref(false)
const dialogTitle = ref('')
const tableData = ref<QualityInspection[]>([])
const total = ref(0)

const queryParams = reactive({
  inspectionNo: '',
  inspectionName: '',
  inspectionType: '',
  inspectionResult: '',
  status: '',
  relatedOrderNo: '',
  pageNum: 1,
  pageSize: 10
})

const formData = reactive<QualityInspection>({
  inspectionName: '',
  inspectionType: '',
  inspectionResult: '待检验',
  qualifiedCount: 0,
  unqualifiedCount: 0
})

const formRules: FormRules = {
  inspectionName: [{ required: true, message: '请输入检验名称', trigger: 'blur' }],
  inspectionType: [{ required: true, message: '请选择检验类型', trigger: 'change' }]
}

const getResultType = (result: string) => {
  const typeMap: Record<string, any> = {
    合格: 'success',
    不合格: 'danger',
    待检验: 'warning'
  }
  return typeMap[result] || 'info'
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, any> = {
    待检验: 'warning',
    检验中: 'primary',
    已完成: 'success'
  }
  return typeMap[status] || 'info'
}

const handleSearch = async () => {
  try {
    const result = await qualityApi.getInspectionList(queryParams)
    tableData.value = result.data.records
    total.value = result.data.total
  } catch (error) {
    ElMessage.error('获取数据失败')
  }
}

const handleReset = () => {
  queryParams.inspectionNo = ''
  queryParams.inspectionName = ''
  queryParams.inspectionType = ''
  queryParams.inspectionResult = ''
  queryParams.status = ''
  queryParams.relatedOrderNo = ''
  queryParams.pageNum = 1
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增检验'
  Object.assign(formData, {
    inspectionName: '',
    inspectionType: '',
    inspectionResult: '待检验',
    qualifiedCount: 0,
    unqualifiedCount: 0
  })
  dialogVisible.value = true
}

const handleEdit = (row: QualityInspection) => {
  dialogTitle.value = '编辑检验'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleDelete = async (row: QualityInspection) => {
  try {
    await ElMessageBox.confirm('确定要删除该检验记录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await qualityApi.deleteInspection(row.id!)
    ElMessage.success('删除成功')
    handleSearch()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (formData.id) {
          await qualityApi.updateInspection(formData)
          ElMessage.success('更新成功')
        } else {
          await qualityApi.createInspection(formData)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        handleSearch()
      } catch (error) {
        ElMessage.error('操作失败')
      }
    }
  })
}

const handleDialogClose = () => {
  formRef.value?.resetFields()
}

onMounted(() => {
  handleSearch()
})
</script>

<style scoped>
.quality-inspection {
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
