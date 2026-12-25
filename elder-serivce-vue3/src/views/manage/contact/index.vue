<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="老人关系" prop="relationship" >
        <el-input
          v-model="queryParams.relationship"
          placeholder="请输入与老人关系"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="家属名字" prop="familyUserNickName" >
      <el-input
        v-model="queryParams.familyUserNickName"
        placeholder="请输入家属名称"
        clearable
        @keyup.enter="handleQuery"
      />
    </el-form-item>
      <el-form-item label="主要联系人" prop="isPrimaryContact" label-width="90px" >
        <el-select v-model="queryParams.isPrimaryContact" placeholder="是否为主要联系人" clearable style="width: 160px;">
  <el-option
    v-for="dict in is_primary_contact"
    :key="dict.value"
    :label="dict.label"
    :value="parseInt(dict.value)"
  />
</el-select>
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
          v-hasPermi="['manage:contact:add']"
        >新增老人家属档案</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manage:contact:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manage:contact:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manage:contact:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table v-loading="loading" :data="contactList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="联系人ID" align="center" prop="id" />
      <el-table-column label="老人姓名" align="center">
        <template #default="scope">
          {{ scope.row.elderUser?.nickName }}
        </template>
      </el-table-column>
      <el-table-column label="老人手机号" align="center">
        <template #default="scope">
          {{ scope.row.elderUser?.phonenumber }}
        </template>
      </el-table-column>
      <el-table-column label="家属姓名" align="center">
        <template #default="scope">
          {{ scope.row.familyUser?.nickName }}
        </template>
      </el-table-column>
      <el-table-column label="家属手机号" align="center">
        <template #default="scope">
          {{ scope.row.familyUser?.phonenumber }}
        </template>
      </el-table-column>
  
      <el-table-column label="与老人关系" align="center" prop="relationship" />
      <el-table-column label="是否为主要联系人" align="center" prop="isPrimaryContact" width="140">
        <template #default="scope">
          <dict-tag :options="is_primary_contact" :value="scope.row.isPrimaryContact"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remarks" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:contact:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:contact:remove']">删除</el-button>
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
        <!-- 添加或修改老人家属联系人信息对话框 -->
        <el-dialog :title="title" v-model="open" width="500px" append-to-body>
          <el-form ref="contactRef" :model="form" :rules="rules" label-width="140px">
          <!-- 选择家属 -->
      <el-form-item label="选择家属" prop="familyId" v-if="form.id == null">
      <el-select
        v-model="form.familyId"
        filterable
        remote
        reserve-keyword
        clearable
        placeholder="请输入家属姓名进行搜索"
        :remote-method="searchRelation"
        :loading="Relationloading"
      >
        <el-option
          v-for="item in RelationOptions"
          :key="item.userId"
          :label="item.nickName"
          :value="item.userId"
        />
      </el-select>
    </el-form-item>
        <!-- 选择老人 -->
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
        <el-form-item label="与老人关系" prop="relationship">
          <el-input v-model="form.relationship" placeholder="请输入与老人关系" />
        </el-form-item>
        <el-form-item label="是否为主要联系人" prop="isPrimaryContact">
          <el-select v-model="form.isPrimaryContact" placeholder="请选择是否为主要联系人">
            <el-option
              v-for="dict in is_primary_contact"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入内容" />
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

<script setup name="Contact">
import { listContact, getContact, delContact, addContact, updateContact } from "@/api/manage/contact"
import { getRelationList,getElderList } from "@/api/manage/elderInfo"
import { ref } from "vue"


const { proxy } = getCurrentInstance()
const { is_primary_contact } = proxy.useDict('is_primary_contact')

const contactList = ref([])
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
    familyId: null,
    relationship: null,
    isPrimaryContact: null,
    familyUserNickName: null
  },
  rules: {
    elderId: [
      { required: true, message: "关联sys_user表的user_id，标识老人不能为空", trigger: "blur" }
    ],
    familyId: [
      { required: true, message: "关联sys_user表的user_id，标识家属不能为空", trigger: "blur" }
    ],
    relationship: [
      { required: true, message: "与老人关系不能为空", trigger: "blur" }
    ],
    isPrimaryContact: [
      { required: true, message: "是否为主要联系人 (0:否, 1:是)不能为空", trigger: "change" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

// -------------------------------------
const fullRelationList = ref([])   //所有家属信息
const Relationloading = ref(false) //加载状态
const RelationOptions = ref([]) //搜索结果列表

function getElderList103() {
  getRelationList().then(res => {
    fullRelationList.value = res.data
  })
}
/** 家属远程搜索方法 */
function searchRelation(query) {
  if (!query) {
    RelationOptions.value = []
    return
  }
  Relationloading.value = true
    setTimeout(() => {
    RelationOptions.value = fullRelationList.value.filter(item =>
      item.nickName.toLowerCase().includes(query.toLowerCase())
    )
    Relationloading.value = false
  }, 300) // 模拟异步
}
//-------------------------------------

// 需求:添加一个输入框可以搜索到老人姓名并通过下拉框实时展示，支持模糊查询 ,方法写在下面
const elderOptions = ref([])      // 搜索结果列表
const elderLoading = ref(false)   // 加载状态
const fullElderList = ref([])     // 全量老人列表（接口返回）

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

// ----------------------------------
/** 查询老人家属联系人信息列表 */
function getList() {
  loading.value = true
  listContact(queryParams.value).then(response => {
    contactList.value = response.rows
    console.log(contactList.value)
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
    familyId: null,
    relationship: null,
    isPrimaryContact: null,
    remarks: null,
    createTime: null,
    updateTime: null,
  }
  proxy.resetForm("contactRef")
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
  title.value = "添加老人家属联系人信息"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getContact(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改老人家属联系人信息"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["contactRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateContact(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addContact(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除老人家属联系人信息编号为"' + _ids + '"的数据项？').then(function() {
    return delContact(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/contact/export', {
    ...queryParams.value
  }, `contact_${new Date().getTime()}.xlsx`)
}



getList()
getElderList103() 
getElderList102()
</script>
