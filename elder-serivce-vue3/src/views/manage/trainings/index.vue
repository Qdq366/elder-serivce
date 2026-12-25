<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="培训人" prop="trainer">
        <el-input
          v-model="queryParams.trainer"
          placeholder="请输入培训人"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="培训性质" prop="nature">
        <el-input
          v-model="queryParams.nature"
          placeholder="请输入培训性质"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="培训场地" prop="venue">
        <el-input
          v-model="queryParams.venue"
          placeholder="请输入培训场地"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否已培训" prop="isTrained" label-width="100px" >
        <el-input
          v-model="queryParams.isTrained"
          placeholder="请输入是否已培训"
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
          v-hasPermi="['manage:trainings:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:trainings:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:trainings:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:trainings:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="trainingsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="培训ID" align="center" prop="id" />
      <el-table-column label="培训人" align="center" prop="trainer" />
      <el-table-column label="培训日期" align="center" prop="trainingDate" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.trainingDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="培训性质" align="center" prop="nature" />
      <el-table-column label="培训场地" align="center" prop="venue" />
      <el-table-column label="是否已培训" align="center" prop="isTrained" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:trainings:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:trainings:remove']">删除</el-button>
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

    <!-- 添加或修改培训记录对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="trainingsRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="培训人" prop="trainer">
          <el-input v-model="form.trainer" placeholder="请输入培训人" />
        </el-form-item>
        <el-form-item label="培训日期" prop="trainingDate">
          <el-date-picker clearable
            v-model="form.trainingDate"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择培训日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="培训性质" prop="nature">
          <el-input v-model="form.nature" placeholder="请输入培训性质" />
        </el-form-item>
        <el-form-item label="培训场地" prop="venue">
          <el-input v-model="form.venue" placeholder="请输入培训场地" />
        </el-form-item>
        <el-form-item label="是否已培训" prop="isTrained" label-width="100px" >
          <el-input v-model="form.isTrained" placeholder="请输入是否已培训" />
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

<script setup name="Trainings">
import { listTrainings, getTrainings, delTrainings, addTrainings, updateTrainings } from "@/api/manage/trainings"

const { proxy } = getCurrentInstance()

const trainingsList = ref([])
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
    trainer: null,
    nature: null,
    venue: null,
    isTrained: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询培训记录列表 */
function getList() {
  loading.value = true
  listTrainings(queryParams.value).then(response => {
    trainingsList.value = response.rows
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
    trainer: null,
    trainingDate: null,
    nature: null,
    venue: null,
    isTrained: null,
    createdAt: null,
    updatedAt: null
  }
  proxy.resetForm("trainingsRef")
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
  title.value = "添加培训记录"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getTrainings(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改培训记录"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["trainingsRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateTrainings(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addTrainings(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除培训记录编号为"' + _ids + '"的数据项？').then(function() {
    return delTrainings(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/trainings/export', {
    ...queryParams.value
  }, `trainings_${new Date().getTime()}.xlsx`)
}

getList()
</script>
