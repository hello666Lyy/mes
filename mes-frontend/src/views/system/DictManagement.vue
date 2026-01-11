<template>
  <div class="dict-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>字典管理</span>
        </div>
      </template>

      <el-tabs v-model="activeTab" @tab-change="handleTabChange">
        <el-tab-pane label="字典类型" name="type">
          <div class="tab-header">
            <el-button type="primary" @click="handleAddType">新增字典类型</el-button>
          </div>

          <el-form :inline="true" :model="typeQueryParams" class="search-form">
            <el-form-item label="字典名称">
              <el-input v-model="typeQueryParams.dictName" placeholder="请输入字典名称" clearable />
            </el-form-item>
            <el-form-item label="字典编码">
              <el-input v-model="typeQueryParams.dictType" placeholder="请输入字典编码" clearable />
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="typeQueryParams.status" placeholder="请选择状态" clearable>
                <el-option label="启用" :value="1" />
                <el-option label="禁用" :value="0" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSearchType">搜索</el-button>
              <el-button @click="handleResetType">重置</el-button>
            </el-form-item>
          </el-form>

          <el-table :data="typeTableData" border style="width: 100%">
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="dictName" label="字典名称" width="150" />
            <el-table-column prop="dictType" label="字典编码" width="150" />
            <el-table-column prop="description" label="字典描述" />
            <el-table-column prop="sort" label="排序" width="80" />
            <el-table-column prop="status" label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="创建时间" width="180" />
            <el-table-column label="操作" width="240" fixed="right">
              <template #default="{ row }">
                <el-button type="primary" link @click="handleViewData(row)">查看数据</el-button>
                <el-button type="primary" link @click="handleEditType(row)">编辑</el-button>
                <el-button type="danger" link @click="handleDeleteType(row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-pagination
            v-model:current-page="typeQueryParams.pageNum"
            v-model:page-size="typeQueryParams.pageSize"
            :total="typeTotal"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSearchType"
            @current-change="handleSearchType"
            style="margin-top: 20px; justify-content: flex-end"
          />
        </el-tab-pane>

        <el-tab-pane label="字典数据" name="data">
          <div class="tab-header">
            <el-button type="primary" @click="handleAddData">新增字典数据</el-button>
          </div>

          <el-form :inline="true" :model="dataQueryParams" class="search-form">
            <el-form-item label="字典类型">
              <el-select v-model="dataQueryParams.dictType" placeholder="请选择字典类型" clearable>
                <el-option
                  v-for="item in typeTableData"
                  :key="item.id"
                  :label="item.dictName"
                  :value="item.dictType"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="字典标签">
              <el-input v-model="dataQueryParams.dictLabel" placeholder="请输入字典标签" clearable />
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="dataQueryParams.status" placeholder="请选择状态" clearable>
                <el-option label="启用" :value="1" />
                <el-option label="禁用" :value="0" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSearchData">搜索</el-button>
              <el-button @click="handleResetData">重置</el-button>
            </el-form-item>
          </el-form>

          <el-table :data="dataTableData" border style="width: 100%">
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="dictType" label="字典类型" width="150" />
            <el-table-column prop="dictLabel" label="字典标签" width="150" />
            <el-table-column prop="dictValue" label="字典键值" width="150" />
            <el-table-column prop="sort" label="排序" width="80" />
            <el-table-column prop="status" label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="remark" label="备注" />
            <el-table-column prop="createTime" label="创建时间" width="180" />
            <el-table-column label="操作" width="200" fixed="right">
              <template #default="{ row }">
                <el-button type="primary" link @click="handleEditData(row)">编辑</el-button>
                <el-button type="danger" link @click="handleDeleteData(row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-pagination
            v-model:current-page="dataQueryParams.pageNum"
            v-model:page-size="dataQueryParams.pageSize"
            :total="dataTotal"
            :page-sizes="[10, 20, 50, 100]"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSearchData"
            @current-change="handleSearchData"
            style="margin-top: 20px; justify-content: flex-end"
          />
        </el-tab-pane>
      </el-tabs>
    </el-card>

    <el-dialog
      v-model="typeDialogVisible"
      :title="typeDialogTitle"
      width="600px"
      @close="handleTypeDialogClose"
    >
      <el-form :model="typeFormData" :rules="typeFormRules" ref="typeFormRef" label-width="100px">
        <el-form-item label="字典名称" prop="dictName">
          <el-input v-model="typeFormData.dictName" placeholder="请输入字典名称" />
        </el-form-item>
        <el-form-item label="字典编码" prop="dictType">
          <el-input v-model="typeFormData.dictType" placeholder="请输入字典编码" :disabled="isTypeEdit" />
        </el-form-item>
        <el-form-item label="字典描述" prop="description">
          <el-input v-model="typeFormData.description" type="textarea" placeholder="请输入字典描述" />
        </el-form-item>
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="typeFormData.sort" :min="0" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="typeFormData.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="typeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitType">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog
      v-model="dataDialogVisible"
      :title="dataDialogTitle"
      width="600px"
      @close="handleDataDialogClose"
    >
      <el-form :model="dataFormData" :rules="dataFormRules" ref="dataFormRef" label-width="100px">
        <el-form-item label="字典类型" prop="dictType">
          <el-select v-model="dataFormData.dictType" placeholder="请选择字典类型" style="width: 100%">
            <el-option
              v-for="item in typeTableData"
              :key="item.id"
              :label="item.dictName"
              :value="item.dictType"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="字典标签" prop="dictLabel">
          <el-input v-model="dataFormData.dictLabel" placeholder="请输入字典标签" />
        </el-form-item>
        <el-form-item label="字典键值" prop="dictValue">
          <el-input v-model="dataFormData.dictValue" placeholder="请输入字典键值" />
        </el-form-item>
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="dataFormData.sort" :min="0" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="dataFormData.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="dataFormData.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dataDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitData">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import * as dictApi from '@/api/system/dict'

const activeTab = ref('type')
const typeTableData = ref<any[]>([])
const typeTotal = ref(0)
const dataTableData = ref<any[]>([])
const dataTotal = ref(0)
const typeDialogVisible = ref(false)
const typeDialogTitle = ref('')
const isTypeEdit = ref(false)
const typeFormRef = ref<FormInstance>()
const dataDialogVisible = ref(false)
const dataDialogTitle = ref('')
const isDataEdit = ref(false)
const dataFormRef = ref<FormInstance>()

const typeQueryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  dictName: '',
  dictType: '',
  status: undefined as number | undefined
})

const typeFormData = reactive({
  id: undefined as number | undefined,
  dictName: '',
  dictType: '',
  description: '',
  sort: 0,
  status: 1
})

const typeFormRules: FormRules = {
  dictName: [{ required: true, message: '请输入字典名称', trigger: 'blur' }],
  dictType: [{ required: true, message: '请输入字典编码', trigger: 'blur' }]
}

const dataQueryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  dictType: '',
  dictLabel: '',
  dictValue: '',
  status: undefined as number | undefined
})

const dataFormData = reactive({
  id: undefined as number | undefined,
  dictType: '',
  dictLabel: '',
  dictValue: '',
  sort: 0,
  status: 1,
  remark: ''
})

const dataFormRules: FormRules = {
  dictType: [{ required: true, message: '请选择字典类型', trigger: 'change' }],
  dictLabel: [{ required: true, message: '请输入字典标签', trigger: 'blur' }],
  dictValue: [{ required: true, message: '请输入字典键值', trigger: 'blur' }]
}

const fetchTypeData = async () => {
  try {
    const response = await dictApi.getDictTypeList(typeQueryParams)
    typeTableData.value = response.data.records
    typeTotal.value = response.data.total
  } catch (error) {
    ElMessage.error('获取字典类型列表失败')
  }
}

const fetchDataData = async () => {
  try {
    const response = await dictApi.getDictDataList(dataQueryParams)
    dataTableData.value = response.data.records
    dataTotal.value = response.data.total
  } catch (error) {
    ElMessage.error('获取字典数据列表失败')
  }
}

const handleTabChange = (tabName: string) => {
  if (tabName === 'type') {
    fetchTypeData()
  } else {
    fetchDataData()
  }
}

const handleSearchType = () => {
  typeQueryParams.pageNum = 1
  fetchTypeData()
}

const handleResetType = () => {
  typeQueryParams.dictName = ''
  typeQueryParams.dictType = ''
  typeQueryParams.status = undefined
  typeQueryParams.pageNum = 1
  fetchTypeData()
}

const handleAddType = () => {
  typeDialogTitle.value = '新增字典类型'
  isTypeEdit.value = false
  typeDialogVisible.value = true
  resetTypeForm()
}

const handleEditType = (row: any) => {
  typeDialogTitle.value = '编辑字典类型'
  isTypeEdit.value = true
  typeDialogVisible.value = true
  Object.assign(typeFormData, row)
}

const handleDeleteType = async (row: any) => {
  try {
    await ElMessageBox.confirm('确定要删除该字典类型吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await dictApi.deleteDictType(row.id)
    ElMessage.success('删除成功')
    fetchTypeData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmitType = async () => {
  if (!typeFormRef.value) return
  
  await typeFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isTypeEdit.value) {
          await dictApi.updateDictType(typeFormData)
          ElMessage.success('更新成功')
        } else {
          await dictApi.createDictType(typeFormData)
          ElMessage.success('创建成功')
        }
        typeDialogVisible.value = false
        fetchTypeData()
      } catch (error) {
        ElMessage.error(isTypeEdit.value ? '更新失败' : '创建失败')
      }
    }
  })
}

const handleTypeDialogClose = () => {
  resetTypeForm()
}

const resetTypeForm = () => {
  typeFormData.id = undefined
  typeFormData.dictName = ''
  typeFormData.dictType = ''
  typeFormData.description = ''
  typeFormData.sort = 0
  typeFormData.status = 1
  typeFormRef.value?.clearValidate()
}

const handleViewData = (row: any) => {
  activeTab.value = 'data'
  dataQueryParams.dictType = row.dictType
  fetchDataData()
}

const handleSearchData = () => {
  dataQueryParams.pageNum = 1
  fetchDataData()
}

const handleResetData = () => {
  dataQueryParams.dictType = ''
  dataQueryParams.dictLabel = ''
  dataQueryParams.dictValue = ''
  dataQueryParams.status = undefined
  dataQueryParams.pageNum = 1
  fetchDataData()
}

const handleAddData = () => {
  dataDialogTitle.value = '新增字典数据'
  isDataEdit.value = false
  dataDialogVisible.value = true
  resetDataForm()
}

const handleEditData = (row: any) => {
  dataDialogTitle.value = '编辑字典数据'
  isDataEdit.value = true
  dataDialogVisible.value = true
  Object.assign(dataFormData, row)
}

const handleDeleteData = async (row: any) => {
  try {
    await ElMessageBox.confirm('确定要删除该字典数据吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await dictApi.deleteDictData(row.id)
    ElMessage.success('删除成功')
    fetchDataData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmitData = async () => {
  if (!dataFormRef.value) return
  
  await dataFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isDataEdit.value) {
          await dictApi.updateDictData(dataFormData)
          ElMessage.success('更新成功')
        } else {
          await dictApi.createDictData(dataFormData)
          ElMessage.success('创建成功')
        }
        dataDialogVisible.value = false
        fetchDataData()
      } catch (error) {
        ElMessage.error(isDataEdit.value ? '更新失败' : '创建失败')
      }
    }
  })
}

const handleDataDialogClose = () => {
  resetDataForm()
}

const resetDataForm = () => {
  dataFormData.id = undefined
  dataFormData.dictType = ''
  dataFormData.dictLabel = ''
  dataFormData.dictValue = ''
  dataFormData.sort = 0
  dataFormData.status = 1
  dataFormData.remark = ''
  dataFormRef.value?.clearValidate()
}

onMounted(() => {
  fetchTypeData()
})
</script>

<style scoped>
.dict-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.tab-header {
  margin-bottom: 20px;
}

.search-form {
  margin-bottom: 20px;
}
</style>
