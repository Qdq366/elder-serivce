<template>
  <div class="app-container">
      <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="病史" prop="medicalHistory">
        <el-input
          v-model="queryParams.medicalHistory"
          placeholder="请输入病史"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="当前用药" prop="currentMedication">
        <el-input
          v-model="queryParams.currentMedication"
          placeholder="请输入当前用药"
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
          v-hasPermi="['manage:elderhealth:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:elderhealth:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:elderhealth:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:elderhealth:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="elderhealthList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" />
      <el-table-column label="老人姓名" align="center" prop="elderUser.nickName" />
      <el-table-column label="手机号" align="center" prop="elderUser.phonenumber" />
      <el-table-column label="记录日期" align="center" prop="recordDate" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.recordDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="健康状况" align="center" prop="healthStatus">
        <template #default="scope">
          <dict-tag :options="health_status" :value="scope.row.healthStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="病史" align="center" prop="medicalHistory" />
      <el-table-column label="当前用药" align="center" prop="currentMedication" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:elderhealth:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:elderhealth:remove']">删除</el-button>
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

    <!-- 添加或修改老人健康状况登记对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="elderhealthRef" :model="form" :rules="rules" label-width="80px">
      <el-form-item label="选择老人" prop="elderId" v-if="form.id == null">
      <el-select
        v-model="form.elderId"
        filterable
        remote
        reserve-keyword
        clearable
        placeholder="请输入老人姓名进行搜索"
        :remote-method="searchElder"
        :loading="elderLoading">
        <el-option
          v-for="elder in elderOptions"
          :key="elder.userId"
          :label="elder.nickName"
          :value="elder.userId"
        />
      </el-select>
          </el-form-item>
        <el-form-item label="记录日期" prop="recordDate">
          <el-date-picker clearable
            v-model="form.recordDate"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择记录日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="健康状况" prop="healthStatus">
          <el-radio-group v-model="form.healthStatus">
            <el-radio
              v-for="dict in health_status"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="病史" prop="medicalHistory">
          <el-input v-model="form.medicalHistory" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="当前用药" prop="currentMedication">
          <el-input v-model="form.currentMedication" type="textarea" placeholder="请输入内容" />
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

<script setup name="Elderhealth">
import { listElderhealth, getElderhealth, delElderhealth, addElderhealth, updateElderhealth } from "@/api/manage/elderhealth"
import { listElderInfo, getElderInfo, delElderInfo, addElderInfo, updateElderInfo,getElderList } from "@/api/manage/elderInfo"

const { proxy } = getCurrentInstance()
const { health_status } = proxy.useDict('health_status')

const elderhealthList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
// 需求:添加一个输入框可以搜索到老人姓名并通过下拉框实时展示，支持模糊查询 ,方法写在下面
const elderOptions = ref([])      // 搜索结果列表
const elderLoading = ref(false)   // 加载状态
const fullElderList = ref([])     // 全量老人列表（接口返回）


const data = reactive({
  form: {},
   queryParams: {
    pageNum: 1,
    pageSize: 10,
    medicalHistory: null,
    currentMedication: null,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询老人健康状况登记列表 */
function getList() {
  loading.value = true
  listElderhealth(queryParams.value).then(response => {
    elderhealthList.value = response.rows
    console.log("elderhealthList.value+",elderhealthList.value)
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
    elderId: null,
    recordDate: null,
    healthStatus: null,
    medicalHistory: null,
    currentMedication: null,
    createTime: null,
    updateTime: null
  }
  proxy.resetForm("elderhealthRef")
}



function getElderList102() {
  getElderList().then(res => {
    fullElderList.value = res.data
  })
}

function searchElder(query) {
  if (!query) {
    elderOptions.value = []
    return
  }
  elderLoading.value = true
  setTimeout(() => {
    elderOptions.value = fullElderList.value.filter(elder =>
      elder.nickName.toLowerCase().includes(query.toLowerCase())
    )
    elderLoading.value = false
  }, 300) // 模拟异步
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
  title.value = "添加老人健康状况登记"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getElderhealth(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改老人健康状况登记"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["elderhealthRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateElderhealth(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addElderhealth(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除老人健康状况登记编号为"' + _ids + '"的数据项？').then(function() {
    return delElderhealth(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/elderhealth/export', {
    ...queryParams.value
  }, `elderhealth_${new Date().getTime()}.xlsx`)
}

getList()
getElderList102()
</script>
