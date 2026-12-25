<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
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
          v-hasPermi="['manage:return:add']"
        >发起借用</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:return:edit']"
        >修改</el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:return:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:return:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="returnList" @selection-change="handleSelectionChange">
  <el-table-column type="selection" width="55" align="center" />
  <el-table-column label="主键ID" align="center" prop="id" />
  
    <el-table-column label="借用人" align="center">
    <template #default="scope">
      <span>{{ scope.row.serviceUser?.nickName || '-'}}</span>
    </template>
  </el-table-column>

  <el-table-column label="借用数量" align="center" prop="returnQuantity" />

  
  <el-table-column label="是否归还" align="center" prop="isReturned" />

  <!-- 借用时间 -->
  <el-table-column label="借用时间" align="center" prop="borrowTime" width="120">
    <template #default="scope">
      <span>{{ parseTime(scope.row.borrowTime, '{y}-{m}-{d}') }}</span>
    </template>
  </el-table-column>

  <!-- 归还时间 -->
  <el-table-column label="归还时间" align="center" prop="returnTime" width="120">
    <template #default="scope">
      <span>{{ parseTime(scope.row.returnTime, '{y}-{m}-{d}') }}</span>
    </template>
  </el-table-column>

  <el-table-column label="物资名称" align="center">
    <template #default="scope">
      <span>{{ scope.row.materialBorrow?.resourceName || '-' }}</span>
    </template>
  </el-table-column>

  <el-table-column label="物资图片" align="center">
    <template #default="scope">
          <image-preview :src="scope.row.materialBorrow.materialImage" :width="50" :height="50"/>
     </template>
  </el-table-column>

  <el-table-column label="物资备注" align="center">
    <template #default="scope">
      <span>{{ scope.row.materialBorrow?.remarks || '-' }}</span>
    </template>
  </el-table-column>

  <!-- 操作列 -->
  <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
    <template #default="scope">
      <!-- <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:return:edit']">修改</el-button> -->
      <!-- <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:return:remove']">删除</el-button> -->
<el-button 
  link 
  type="primary" 
  icon="Plus"  
  @click="returnObject(scope.row)">
  归还物资
</el-button>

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

    <!-- 添加或修改物资借还明细记录对话框 -->
    <el-dialog title="选择物资"  v-model="open" width="500px" append-to-body>

      <el-form :model="form"  ref="returnRef">
      <el-form-item label="请选择物资" prop="borrowerId" >
      <el-select
        v-model="form.borrowerId"
        filterable
        remote
        reserve-keyword
        clearable
        placeholder="请输入物资名称进行搜索"
        :remote-method="searchObject"
        :loading="Objectloading"
      >
        <el-option
          v-for="item in ObjectOptions"
          :key="item.id"
          :label="item.resourceName"
          :value="item.id"
        />
      </el-select>
    </el-form-item>
    </el-form>
    <el-form-item label="借用数量" prop="returnQuantity">
          <el-input v-model="form.returnQuantity" placeholder="请输入借用数量" />
    </el-form-item>
  
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Return">
import { listReturn, getReturn, delReturn, addReturn, updateReturn } from "@/api/manage/return"
import { listBorrow, getBorrow, delBorrow, addBorrow, updateBorrow } from "@/api/manage/borrow"
import { loadAllParams } from "@/api/page"
import useUserStore from '@/store/modules/user'

const { proxy } = getCurrentInstance()

const returnList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const userStore = useUserStore()

//远程搜索物资
const ObjectDialogOpen = ref(false) // 物资对话框的打开状态
const ObjectList = ref([])   //所有物资信息
const Objectloading = ref(false) //加载状态
const ObjectOptions = ref([]) //搜索结果列表

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
  },
  rules: {
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询物资借还明细记录列表 */
function getList() {
  loading.value = true
  listReturn(queryParams.value).then(response => {
    returnList.value = response.rows
    console.log(returnList.value)
    total.value = response.total
    loading.value = false
  })
}


// 远程搜索回调（被 <el-select remote-method="searchObject"> 调用）
let searchTimer = null
function searchObject(query) {
  // 如果为空则清空选项并返回（element-plus 会在打开下拉时调用一次）
  if (!query) {
    ObjectOptions.value = []
    return
  }

  // 简单去抖，避免每次输入都执行过滤（可选）
  if (searchTimer) clearTimeout(searchTimer)
  Objectloading.value = true
  searchTimer = setTimeout(() => {
    const q = String(query).toLowerCase().trim()
    ObjectOptions.value = ObjectList.value
      .filter(item => {
        const name = (item.resourceName ?? '').toString().toLowerCase()
        return name.includes(q)
      })
      // 可选：限制返回数量，防止下拉太长
      .slice(0, 50)
    Objectloading.value = false
  }, 200)

  getList();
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
    borrowTime: null,
    returnTime: null,
    userId: null,
    borrowerId: null,
    createTime: null,
    updateTime: null,
    userId: userStore.id
  }
  proxy.resetForm("returnRef")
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
  title.value = "添加物资借还明细记录"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getReturn(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改物资借还明细记录"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["returnRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateReturn(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addReturn(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 归还物资按钮操作 */
function returnObject(row) {
  proxy.$modal.confirm('确定归还该物资吗？').then(() => {
   updateReturn(row).then(response => { 
    console.log(response)
   })
   getList() // 重新刷新表格
    
  }).then(() => {
    proxy.$modal.msgSuccess("归还成功")
    getList() // 重新刷新表格
  }).catch(() => {})
   
}


/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除物资借还明细记录编号为"' + _ids + '"的数据项？').then(function() {
    return delReturn(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/return/export', {
    ...queryParams.value
  }, `return_${new Date().getTime()}.xlsx`)
}


// 从后端拉取全部物资到内存，用于本地过滤（远程搜索的“远程”其实这里是本地过滤）
function loadObjectList() {
  listBorrow(loadAllParams).then(res => {
    // 大多数后端分页接口返回 { total, rows }，请以实际返回为准
    // 优先使用 rows，如果没有则尝试 data
    ObjectList.value = res.rows
    // 预先把选项清空（不必要但更稳）
    ObjectOptions.value = []
  }).catch(err => {
    console.error('加载物资列表失败', err)
    ObjectList.value = []
    ObjectOptions.value = []
  })
}

loadObjectList()
getList()
</script>
