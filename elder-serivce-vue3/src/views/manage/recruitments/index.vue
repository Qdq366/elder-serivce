<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="招聘名称" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入招聘名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="筛选方式" prop="filterMethod">
        <el-input
          v-model="queryParams.filterMethod"
          placeholder="请输入筛选方式"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否上线/下线" prop="isOnline" label-width="100px" >
        <el-input
          v-model="queryParams.isOnline"
          placeholder="请输入是否线/下线"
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
          v-hasPermi="['manage:recruitments:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:recruitments:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:recruitments:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:recruitments:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="recruitmentsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="招聘信息ID" align="center" prop="id" />
      <el-table-column label="招聘名称" align="center" prop="title" />
      <el-table-column label="招聘内容" align="center" prop="content" />
      <el-table-column label="筛选方式" align="center" prop="filterMethod" />
      <el-table-column label="投递量" align="center" prop="applicationsCount" />
      <el-table-column label="招聘时间" align="center" prop="createdAt" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createdAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否上线：上线/下线" align="center" prop="isOnline" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:recruitments:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:recruitments:remove']">删除</el-button>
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

    <!-- 添加或修改招聘信息对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="recruitmentsRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="招聘名称" prop="title">
          <el-input v-model="form.title" placeholder="请输入招聘名称" />
        </el-form-item>
        <el-form-item label="招聘内容">
          <editor v-model="form.content" :min-height="192"/>
        </el-form-item>
        <el-form-item label="筛选方式" prop="filterMethod">
          <el-input v-model="form.filterMethod" placeholder="请输入筛选方式" />
        </el-form-item>
        <el-form-item label="招聘时间" prop="createdAt">
          <el-date-picker clearable
            v-model="form.createdAt"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="是否上线/下线" prop="isOnline">
          <el-input v-model="form.isOnline" placeholder="请输入是否上线：上线/下线" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Recruitments">
import { listRecruitments, getRecruitments, delRecruitments, addRecruitments, updateRecruitments } from "@/api/manage/recruitments"

const { proxy } = getCurrentInstance()

const recruitmentsList = ref([])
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
    title: null,
    filterMethod: null,
    isOnline: null
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询招聘信息列表 */
function getList() {
  loading.value = true
  listRecruitments(queryParams.value).then(response => {
    recruitmentsList.value = response.rows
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
    title: null,
    content: null,
    filterMethod: null,
    applicationsCount: null,
    createdAt: null,
    isOnline: null
  }
  proxy.resetForm("recruitmentsRef")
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
  title.value = "添加招聘信息"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getRecruitments(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改招聘信息"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["recruitmentsRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateRecruitments(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addRecruitments(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除招聘信息编号为"' + _ids + '"的数据项？').then(function() {
    return delRecruitments(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/recruitments/export', {
    ...queryParams.value
  }, `recruitments_${new Date().getTime()}.xlsx`)
}

getList()
</script>
