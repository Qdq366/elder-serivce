<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="应聘人姓名" prop="name" label-width="100px" >
        <el-input
          v-model="queryParams.name"
          placeholder="请输入应聘人姓名"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手机号" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入手机号"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['manage:applications:add']"
        >参加应聘</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:applications:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:applications:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:applications:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="applicationsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="应聘ID" align="center" prop="id" />
      <el-table-column label="应聘人姓名" align="center" prop="name" />
      <el-table-column label="性别" align="center" prop="sex" />
      <el-table-column label="手机号" align="center" prop="phone" />
      <el-table-column label="应聘时间" align="center" prop="appliedAt" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.appliedAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>


<el-table-column label="审核状态" align="center" prop="auditStatus">
  <template #default="scope">
    <el-tag v-if="scope.row.auditStatus === '通过'" type="success">通过</el-tag>
    <el-tag v-else-if="scope.row.auditStatus === '不通过'" type="danger">不通过</el-tag>
    <el-tag v-else type="info">待审核</el-tag>
  </template>
</el-table-column>

<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
  <template #default="scope">
    <el-button link type="warning" icon="Check" @click="openAuditDialog(scope.row)">审核</el-button>

    <!-- <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
    <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)">删除</el-button> -->
  </template>
</el-table-column>

    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改应聘记录对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="applicationsRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="应聘人姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入应聘人姓名" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="应聘时间" prop="appliedAt">
          <el-date-picker clearable
            v-model="form.appliedAt"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择应聘时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 审核弹窗 -->
<el-dialog
  title="审核应聘记录"
  v-model="auditDialogVisible"
  width="400px"
  append-to-body
>
  <el-form :model="auditForm" label-width="90px">
    <el-form-item label="审核结果" prop="auditStatus">
      <el-select v-model="auditForm.auditStatus" placeholder="请选择审核结果">
        <el-option label="通过" value="通过" />
        <el-option label="不通过" value="不通过" />
      </el-select>
    </el-form-item>
  </el-form>

  <template #footer>
    <div class="dialog-footer">
      <el-button @click="auditDialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submitAudit">确 定</el-button>
    </div>
  </template>
</el-dialog>

  </div>
</template>

<script setup name="Applications">
import { listApplications, getApplications, delApplications, addApplications, updateApplications } from "@/api/manage/applications"

const { proxy } = getCurrentInstance()

const applicationsList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    recruitmentId: null,
    name: null,
    sex: null,
    phone: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)


// 审核弹窗控制
const auditDialogVisible = ref(false)
const currentAuditRow = ref({})
const auditForm = reactive({
  auditStatus: null
})

/** 打开审核弹窗 */
function openAuditDialog(row) {
  currentAuditRow.value = row
  auditForm.auditStatus = row.auditStatus || null
  auditDialogVisible.value = true
}

/** 提交审核结果（静态实现） */
function submitAudit() {
  if (!auditForm.auditStatus) {
    proxy.$modal.msgError("请选择审核结果")
    return
  }
  currentAuditRow.value.auditStatus = auditForm.auditStatus
  proxy.$modal.msgSuccess("审核结果已更新为：" + auditForm.auditStatus)
  auditDialogVisible.value = false
}





/** 查询应聘记录列表 */
function getList() {
  loading.value = true
  listApplications(queryParams.value).then(response => {
    applicationsList.value = response.rows.map(item => ({
      ...item,
      auditStatus: item.auditStatus || '待审核'
    }))
    total.value = response.total
    loading.value = false
  })
}



// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    recruitmentId: null,
    name: null,
    sex: null,
    phone: null,
    appliedAt: null
  }
  proxy.resetForm("applicationsRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加应聘记录"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getApplications(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改应聘记录"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["applicationsRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateApplications(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addApplications(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除应聘记录编号为"' + _ids + '"的数据项？').then(function() {
    return delApplications(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/applications/export', {
    ...queryParams.value
  }, `applications_${new Date().getTime()}.xlsx`)
}

getList()
</script>
