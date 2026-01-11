<template>
  <div class="quality-record">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>质量检验记录</span>
          <el-button type="primary" @click="handleAdd">新增记录</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" class="search-form">
        <el-form-item label="记录编号">
          <el-input v-model="queryParams.recordNo" placeholder="请输入记录编号" clearable />
        </el-form-item>
        <el-form-item label="检验编号">
          <el-input v-model="queryParams.inspectionNo" placeholder="请输入检验编号" clearable />
        </el-form-item>
        <el-form-item label="检验名称">
          <el-input v-model="queryParams.inspectionName" placeholder="请输入检验名称" clearable />
        </el-form-item>
        <el-form-item label="合格状态">
          <el-select v-model="queryParams.qualifiedStatus" placeholder="请选择合格状态" clearable>
            <el-option label="合格" value="合格" />
            <el-option label="不合格" value="不合格" />
          </el-select>
        </el-form-item>
        <el-form-item label="检验结果">
          <el-select v-model="queryParams.inspectionResult" placeholder="请选择检验结果" clearable>
            <el-option label="合格" value="合格" />
            <el-option label="不合格" value="不合格" />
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
        <el-table-column prop="recordNo" label="记录编号" width="150" />
        <el-table-column prop="inspectionNo" label="检验编号" width="150" />
        <el-table-column prop="inspectionName" label="检验名称" width="150" />
        <el-table-column prop="relatedOrderNo" label="关联订单" width="120" />
        <el-table-column prop="materialCode" label="物料编码" width="120" />
        <el-table-column prop="materialName" label="物料名称" width="150" />
        <el-table-column prop="inspectionItem" label="检验项目" width="150" />
        <el-table-column prop="inspectionStandard" label="检验标准" width="150" />
        <el-table-column prop="actualValue" label="实际值" width="100" />
        <el-table-column prop="unit" label="单位" width="80" />
        <el-table-column prop="inspectionResult" label="检验结果" width="100">
          <template #default="{ row }">
            <el-tag :type="getResultType(row.inspectionResult)">{{ row.inspectionResult }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="qualifiedStatus" label="合格状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getQualifiedType(row.qualifiedStatus)">{{ row.qualifiedStatus }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="unqualifiedReason" label="不合格原因" width="150" />
        <el-table-column prop="handlingMeasures" label="处理措施" width="150" />
        <el-table-column prop="responsiblePerson" label="责任人" width="100" />
        <el-table-column prop="recordDate" label="记录日期" width="120" />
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
            <el-form-item label="检验编号">
              <el-input v-model="formData.inspectionNo" placeholder="请输入检验编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检验名称">
              <el-input v-model="formData.inspectionName" placeholder="请输入检验名称" />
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
        <el-form-item label="检验项目" prop="inspectionItem">
          <el-input v-model="formData.inspectionItem" placeholder="请输入检验项目" />
        </el-form-item>
        <el-form-item label="检验标准">
          <el-input v-model="formData.inspectionStandard" placeholder="请输入检验标准" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="实际值">
              <el-input v-model="formData.actualValue" placeholder="请输入实际值" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="单位">
              <el-input v-model="formData.unit" placeholder="请输入单位" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="检验结果">
              <el-select v-model="formData.inspectionResult" placeholder="请选择检验结果" style="width: 100%">
                <el-option label="合格" value="合格" />
                <el-option label="不合格" value="不合格" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="合格状态">
              <el-select v-model="formData.qualifiedStatus" placeholder="请选择合格状态" style="width: 100%">
                <el-option label="合格" value="合格" />
                <el-option label="不合格" value="不合格" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="责任人">
              <el-input v-model="formData.responsiblePerson" placeholder="请输入责任人" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="不合格原因">
          <el-input v-model="formData.unqualifiedReason" type="textarea" :rows="2" placeholder="请输入不合格原因" />
        </el-form-item>
        <el-form-item label="处理措施">
          <el-input v-model="formData.handlingMeasures" type="textarea" :rows="2" placeholder="请输入处理措施" />
        </el-form-item>
        <el-form-item label="记录日期">
          <el-date-picker
            v-model="formData.recordDate"
            type="date"
            placeholder="请选择记录日期"
            style="width: 100%"
            value-format="YYYY-MM-DD"
          />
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
import type { QualityRecord as QualityRecordType } from '@/api/quality'

interface QualityRecord {
  id?: number
  recordNo?: string
  inspectionNo?: string
  inspectionName?: string
  relatedOrderNo?: string
  relatedBatchNo?: string
  materialCode?: string
  materialName?: string
  inspectionItem: string
  inspectionStandard?: string
  actualValue?: string
  unit?: string
  inspectionResult?: string
  qualifiedStatus?: string
  unqualifiedReason?: string
  handlingMeasures?: string
  responsiblePerson?: string
  recordDate?: string
  remark?: string
}

const formRef = ref<FormInstance>()
const dialogVisible = ref(false)
const dialogTitle = ref('')
const tableData = ref<QualityRecord[]>([])
const total = ref(0)

const queryParams = reactive({
  recordNo: '',
  inspectionNo: '',
  inspectionName: '',
  qualifiedStatus: '',
  inspectionResult: '',
  relatedOrderNo: '',
  pageNum: 1,
  pageSize: 10
})

const formData = reactive<QualityRecord>({
  inspectionItem: '',
  inspectionResult: '合格',
  qualifiedStatus: '合格'
})

const formRules: FormRules = {
  inspectionItem: [{ required: true, message: '请输入检验项目', trigger: 'blur' }]
}

const getResultType = (result: string) => {
  const typeMap: Record<string, any> = {
    合格: 'success',
    不合格: 'danger'
  }
  return typeMap[result] || 'info'
}

const getQualifiedType = (status: string) => {
  const typeMap: Record<string, any> = {
    合格: 'success',
    不合格: 'danger'
  }
  return typeMap[status] || 'info'
}

const handleSearch = async () => {
  try {
    const result = await qualityApi.getRecordList(queryParams)
    tableData.value = result.data.records
    total.value = result.data.total
  } catch (error) {
    ElMessage.error('获取数据失败')
  }
}

const handleReset = () => {
  queryParams.recordNo = ''
  queryParams.inspectionNo = ''
  queryParams.inspectionName = ''
  queryParams.qualifiedStatus = ''
  queryParams.inspectionResult = ''
  queryParams.relatedOrderNo = ''
  queryParams.pageNum = 1
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增记录'
  Object.assign(formData, {
    inspectionItem: '',
    inspectionResult: '合格',
    qualifiedStatus: '合格'
  })
  dialogVisible.value = true
}

const handleEdit = (row: QualityRecord) => {
  dialogTitle.value = '编辑记录'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const handleDelete = async (row: QualityRecord) => {
  try {
    await ElMessageBox.confirm('确定要删除该记录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await qualityApi.deleteRecord(row.id!)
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
          await qualityApi.updateRecord(formData)
          ElMessage.success('更新成功')
        } else {
          await qualityApi.createRecord(formData)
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
.quality-record {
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
