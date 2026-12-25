<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="评分" prop="score">
        <el-input
          v-model="queryParams.score"
          placeholder="请输入评分"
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
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:evaluation:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:evaluation:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:evaluation:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="evaluationList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="评价ID" align="center" prop="id" />
      <el-table-column label="老人姓名" align="center" prop="serviceReserveVo.elderUser.nickName" />
     <el-table-column label="服务现场照片" align="center">
        <template #default="scope">
            <image-preview :src="scope.row.serviceExecution?.photosUrls " :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="签字确认图片" align="center">
        <template #default="scope">
            <image-preview :src="scope.row.serviceExecution?.signatureUrl" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="服务执行情况描述" align="center" prop="serviceExecution.executionDesc" />
      <el-table-column label="服务评分" align="center" prop="serviceEvaluation.score" />
      <el-table-column label="评价内容" align="center">
  <template #default="scope">
    {{ stripHtmlTags(scope.row.serviceEvaluation?.content) }}
  </template>
</el-table-column>

      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:evaluation:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:evaluation:remove']">删除</el-button>
           <el-button link type="primary" icon="Plus"  @click="handleAdd(scope.row)" v-hasPermi="['manage:evaluation:add']">提交服务评价</el-button>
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

    <!-- 添加或修改满意度评价提交对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="evaluationRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="评分" prop="score">
        <el-select v-model="form.score" placeholder="请选择评分">
          <el-option v-for="n in [1, 2, 3, 4, 5]" :key="n" :label="n + ' 分'" :value="n" />
        </el-select>
      </el-form-item>
        <el-form-item label="评价内容">
          <editor v-model="form.content" :min-height="192"/>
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

<script setup name="Evaluation">
import { listEvaluation, getEvaluation, delEvaluation, addEvaluation, updateEvaluation } from "@/api/manage/evaluation"
import { listDispatch, getDispatch, delDispatch, addDispatch, updateDispatch } from "@/api/manage/dispatch"

const { proxy } = getCurrentInstance()

const evaluationList = ref([])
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
    score: null,
    elderId: null,
    itemId: null,
    nickName: null,
    ItemName: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询满意度评价提交列表 */
function getList() {
  loading.value = true
  listDispatch(queryParams.value).then(response => {
    evaluationList.value = response.rows
    console.log("evaluationList.value+",evaluationList.value)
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
    taskId: null,
    evaluatorId: null,
    score: null,
    content: null,
    evaluationStatus: null,
    handlerId: null,
    handleResult: null,
    handleTime: null,
    createTime: null,
    updateTime: null
  }
  proxy.resetForm("evaluationRef")
}


// 若依项目默认变量，或你自己在 .env.development 中设置的
const baseURL = import.meta.env.VITE_APP_BASE_API || 'http://localhost:8080';

function getFullUrl(url) {
  if (!url) return '';
  // 如果后端返回的url不是完整路径，就拼上后端服务器地址
  return url.startsWith('http') ? url : baseURL + url;
}




function stripHtmlTags(str) {
  if (!str) return "";
  return str.replace(/<[^>]+>/g, ""); // 删除所有HTML标签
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
function handleAdd(row) {
  reset()
  if (row && row.dispatcherId) {
    form.value.taskId = row.id  // 将 dispatcherId 填入 taskId
  }
  open.value = true
  title.value = "添加满意度评价提交"

  getList();
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getEvaluation(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改满意度评价提交"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["evaluationRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateEvaluation(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addEvaluation(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除满意度评价提交编号为"' + _ids + '"的数据项？').then(function() {
    return delEvaluation(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/evaluation/export', {
    ...queryParams.value
  }, `evaluation_${new Date().getTime()}.xlsx`)
}

getList()
</script>
