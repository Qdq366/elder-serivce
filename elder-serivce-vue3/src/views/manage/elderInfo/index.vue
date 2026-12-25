<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="老人姓名" prop="nickName">
  <el-input
    v-model="queryParams.nickName"
    placeholder="请输入老人姓名"
    clearable
    @keyup.enter="handleQuery"
  />
</el-form-item>
      <el-form-item label="住址" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="请输入住址"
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
          v-hasPermi="['manage:elderInfo:add']"
        >新建老人档案</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:elderInfo:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:elderInfo:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:elderInfo:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="elderInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="档案ID" align="center" prop="id" />
      <!-- <el-table-column label="标识老人ID" align="center" prop="elderId" /> -->
      <el-table-column label="出生日期" align="center" prop="birthDate" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.birthDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="住址" align="center" prop="address" />
      <el-table-column label="老人姓名" align="center" prop="sysUser.nickName" />
      <el-table-column label="手机号" align="center" prop="sysUser.phonenumber" />
      <el-table-column label="性别" align="center" prop="sysUser.sex">
      <template #default="scope">
        <span>{{ scope.row.sysUser.sex == '0' ? '男' : '女' }}</span>
      </template>
      </el-table-column>
      <!-- <el-table-column label="用户ID" align="center" prop="sysUser.userId" /> -->
      <el-table-column label="备注" align="center" prop="remarks" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:elderInfo:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:elderInfo:remove']">删除</el-button>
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

    <!-- 添加或修改老人基本信息档案对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>

      <el-form ref="elderInfoRef" :model="form" :rules="rules" label-width="120px">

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
            <el-form-item label="出生日期" prop="birthDate">
          <el-date-picker clearable
            v-model="form.birthDate"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择出生日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="住址" prop="address">
          <el-input v-model="form.address" placeholder="请输入住址" />
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入内容" />
        </el-form-item>

         <el-form-item label="手机号"  v-if="form.id != null">
         <div v-for="item in elderInfoList" :key="item.id">
          <span v-if="form.elderId == item.elderId">{{item.sysUser.phonenumber}}</span>
         </div>
        </el-form-item>

        <el-form-item label="性别"  v-if="form.id != null" >
         <div v-for="item in elderInfoList" :key="item.id">
          <span v-if="form.elderId == item.elderId">{{item.sysUser.sex == '0' ? '男' : '女'}}</span>
         </div>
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

<script setup name="ElderInfo">
import { listElderInfo, getElderInfo, delElderInfo, addElderInfo, updateElderInfo,getElderList } from "@/api/manage/elderInfo"

const { proxy } = getCurrentInstance()

const elderInfoList = ref([])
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
    elderId: null,
    birthDate: null,
    address: null,
    nickName: null, // 新增
  },
  rules: {
    elderId: [
      { required: true, message: "老人名称不能为空", trigger: "blur" }
    ],
    birthDate: [
      { required: true, message: "出生日期不能为空", trigger: "blur" }
    ],
    address: [
      { required: true, message: "住址不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

// 需求:添加一个输入框可以搜索到老人姓名并通过下拉框实时展示，支持模糊查询 ,方法写在下面
const elderOptions = ref([])      // 搜索结果列表
const elderLoading = ref(false)   // 加载状态
const fullElderList = ref([])     // 全量老人列表（接口返回）

function getElderList102() {
  getElderList().then(res => {
    fullElderList.value = res.data
    console.log("fullElderList.value+",fullElderList.value)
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

// ----------------------------------

/** 查询老人基本信息档案列表 */
function getList() {
  loading.value = true
  listElderInfo(queryParams.value).then(response => {
    elderInfoList.value = response.rows
    console.log(elderInfoList.value)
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
    birthDate: null,
    address: null,
    remarks: null,
    createTime: null,
    updateTime: null
  }
  proxy.resetForm("elderInfoRef")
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
  title.value = "添加老人基本信息档案"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  console.log(_id)
  getElderInfo(_id).then(response => {
    console.log(response.data)
    form.value = response.data
    open.value = true
    title.value = "修改老人基本信息档案"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["elderInfoRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateElderInfo(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addElderInfo(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除老人基本信息档案编号为"' + _ids + '"的数据项？').then(function() {
    return delElderInfo(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/elderInfo/export', {
    ...queryParams.value
  }, `elderInfo_${new Date().getTime()}.xlsx`)
}

const elderList = ref([])


getList()
getElderList102()
</script>
