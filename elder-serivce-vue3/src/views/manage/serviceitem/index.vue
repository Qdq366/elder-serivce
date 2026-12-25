<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="服务项目名称" prop="itemName" label-width="100px">
        <el-input
          v-model="queryParams.itemName"
          placeholder="请输入服务项目名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否启用" prop="isActive" style="width: 220px;">
        <el-select v-model="queryParams.isActive" placeholder="请选择是否启用" clearable>
          <el-option
            v-for="dict in is_active"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="服务分类" prop="category">
        <el-input
          v-model="queryParams.category"
          placeholder="请输入服务分类"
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
          v-hasPermi="['manage:serviceitem:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:serviceitem:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:serviceitem:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:serviceitem:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="serviceitemList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="服务项目ID" align="center" prop="id"  width="100" />
      <el-table-column label="服务项目名称" align="center" prop="itemName" />
      <el-table-column label="服务描述" align="center" prop="description"  width="220" />
      <el-table-column label="标准服务时长(分钟)" align="center" prop="standardDuration" />
      <el-table-column label="是否启用" align="center" prop="isActive" width="80">
        <template #default="scope">
          <dict-tag :options="is_active" :value="scope.row.isActive"/>
        </template>
      </el-table-column>
      <el-table-column label="服务分类" align="center" prop="category" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:serviceitem:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:serviceitem:remove']">删除</el-button>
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

    <!-- 添加或修改可预约的服务项目维护对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="serviceitemRef" :model="form" :rules="rules" label-width="160px">
        <el-form-item label="服务项目名称" prop="itemName">
          <el-input v-model="form.itemName" placeholder="请输入服务项目名称" />
        </el-form-item>
        <el-form-item label="服务描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="标准服务时长(分钟)" prop="standardDuration" >
          <el-input v-model="form.standardDuration" placeholder="请输入标准服务时长(分钟)" />
        </el-form-item>
        <el-form-item label="是否启用" prop="isActive">
          <el-select v-model="form.isActive" placeholder="请选择是否启用">
            <el-option
              v-for="dict in is_active"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="服务分类" prop="category">
          <el-input v-model="form.category" placeholder="请输入服务分类" />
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

<script setup name="Serviceitem">
import { listServiceitem, getServiceitem, delServiceitem, addServiceitem, updateServiceitem } from "@/api/manage/serviceitem"

const { proxy } = getCurrentInstance()
const { is_active } = proxy.useDict('is_active')

const serviceitemList = ref([])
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
    itemName: null,
    isActive: null,
    category: null,
  },
  rules: {
    itemName: [
      { required: true, message: "服务项目名称不能为空", trigger: "blur" }
    ],
    description: [
      { required: true, message: "服务描述不能为空", trigger: "blur" }
    ],
    standardDuration: [
      { required: true, message: "标准服务时长(分钟)不能为空", trigger: "blur" }
    ],
    isActive: [
      { required: true, message: "是否启用不能为空", trigger: "change" }
    ],
    category: [
      { required: true, message: "服务分类不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询可预约的服务项目维护列表 */
function getList() {
  loading.value = true
  listServiceitem(queryParams.value).then(response => {
    serviceitemList.value = response.rows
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
    itemName: null,
    description: null,
    standardDuration: null,
    isActive: null,
    category: null,
    createTime: null,
    updateTime: null
  }
  proxy.resetForm("serviceitemRef")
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
  title.value = "添加可预约的服务项目维护"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getServiceitem(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改可预约的服务项目维护"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["serviceitemRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateServiceitem(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addServiceitem(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除可预约的服务项目维护编号为"' + _ids + '"的数据项？').then(function() {
    return delServiceitem(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/serviceitem/export', {
    ...queryParams.value
  }, `serviceitem_${new Date().getTime()}.xlsx`)
}

getList()
</script>
