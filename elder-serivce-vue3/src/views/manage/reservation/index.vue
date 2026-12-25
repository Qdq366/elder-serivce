<template>
  <div class="app-container">
    <!-- 表格搜索部分 -->
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item v-if="isAdmin || userStore.id == '100'" label="老人名字" prop="elderId">
        <el-input
          v-model="queryParams.nickName"
          placeholder="请输入老人名字"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="服务项目名称" prop="itemId" label-width="100px">
        <el-input
          v-model="queryParams.ItemName"
          placeholder="请输入服务项目名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <!-- 表格顶部 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
        >发起预约</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
   
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"

        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
   
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <!-- 列表 -->
    <el-table v-loading="loading" :data="reservationList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="预约ID" align="center" prop="id" />
      <el-table-column label="老人昵称" align="center" prop="elderUser.nickName" width="100" />
       <el-table-column label="联系方式" align="center" prop="elderUser.phonenumber" width="100" />
      <el-table-column label="老人住址" align="center" width="100">
        <template #default="scope">
          <span>{{ getElderAddress(scope.row) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="服务项目" align="center" prop="serviceItem[0].itemName" width="100" />
      <el-table-column label="标准服务时长（分钟）" align="center" prop="serviceItem[0].standardDuration" width="80" />
      <el-table-column label="期望服务日期" align="center" prop="reserveTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.reserveTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="预约备注" align="center" prop="remarks"  width="80" />
      <el-table-column label="预约状态" align="center" prop="reserveStatus">
        <template #default="scope">
          <span v-if="scope.row.reserveStatus === '待审核'" class="pending-status">
            {{ scope.row.reserveStatus }}<span class="loading-dots">...</span>
          </span>
          <span v-else>{{ scope.row.reserveStatus }}</span>
        </template>
      </el-table-column>
      <!-- 列表左侧按钮 -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="160">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manage:reservation:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manage:reservation:remove']">删除</el-button>
          <el-button v-if="isAdmin || userStore.id == '100'" link type="success" icon="Check" @click="openAuditDialog(scope.row)">审核</el-button>
          <el-button  link type="info" icon="User"  @click="openAuditorDialog(scope.row)">查看审核人</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改服务预约申请与记录对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="reservationRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="服务项目" prop="itemId">
          <el-select 
            v-model="form.itemId" 
            placeholder="请选择服务项目" 
            clearable
            style="width: 100%"
            @change="handleItemChange"
          >
            <el-option
              v-for="item in itemList"
              :key="item.id"
              :label="`${item.itemName} - ${item.description}`"
              :value="item.id"
            >
              <span style="float: left">{{ item.itemName }}</span>
              <span style="float: right; color: #8492a6; font-size: 12px">{{ item.category }}</span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="期望服务日期" prop="reserveTime">
          <el-date-picker
          v-model="form.reserveTime"
          type="datetime"
          placeholder="请选择预定时间"
          format="YYYY-MM-DD HH:mm:ss"
          date-format="MMM DD, YYYY"
          time-format="HH:mm"
        />
        </el-form-item>
        <el-form-item label="预约备注" prop="remarks">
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
    <!-- 审核对话框 -->
    <el-dialog
      title="审核预约申请"
      v-model="auditDialogOpen"
      width="500px"
      append-to-body
    >
      <el-form ref="auditFormRef" :model="auditForm" label-width="100px">
        <el-form-item label="审核结果" prop="reserveStatus" :rules="[{ required: true, message: '请选择审核结果', trigger: 'change' }]">
          <el-select v-model="auditForm.reserveStatus" placeholder="请选择审核结果">
            <el-option label="审核通过" value="审核通过"></el-option>
            <el-option label="审核驳回" value="审核驳回"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="审核意见" prop="auditOpinion" >
          <el-input
            type="textarea"
            placeholder="请输入审核意见"
            v-model="auditForm.auditOpinion"
            rows="3"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="auditDialogOpen = false">取 消</el-button>
          <el-button type="primary" @click="submitAudit">确 定</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 审核人信息 -->
    <el-dialog  
      title="审核人信息"
      v-model="auditorDialogOpen"
      width="500px"
      append-to-body>
      <el-form ref="auditorFormRef" label-width="100px" :model="dispUser" >
        <!-- 审核人 -->
        <el-form-item label="审核人" prop="disp_nickName">
          <el-input v-model="dispUser.disp_nickName" readonly />
        </el-form-item>
        <!-- 审核人手机号 -->
        <el-form-item label="审核人手机号" prop="disp_phoneNumber">
          <el-input v-model="dispUser.disp_phoneNumber" readonly />
        </el-form-item>
        <!-- 性别 -->
        <el-form-item label="性别" prop="disp_sex">
          <el-input v-model="dispUser.disp_sex" readonly />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="auditorDialogOpen = false">取 消</el-button>
          <el-button type="primary" @click="auditorDialogOpen = false">确 定</el-button>
        </div>
      </template>
    </el-dialog>


  </div>
  
</template>

<script setup name="Reservation">
import { listReservation, getReservation, delReservation, addReservation, updateReservation} from "@/api/manage/reservation"
import { getUser } from "@/api/system/user"
import { listElderInfo } from "@/api/manage/elderInfo"
import { listServiceitem }from "@/api/manage/serviceitem"
import {loadAllParams} from '@/api/page.js'
import useUserStore from '@/store/modules/user'
import { get } from "@vueuse/core"
import { reactive } from "vue"
import { useRouter } from "vue-router";

const router = useRouter(); // ✅ 获取路由实例
const userStore = useUserStore()

const { proxy } = getCurrentInstance()
const reservationList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const elderInfo = ref([])  // 当前用户的老人信息
const allElderList = ref([])  // 所有老人信息（管理员使用）
const itemList = ref([])  // 服务项目列表
const auditorDialogOpen = ref(false) /// 审核人对话框的打开状态

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    elderId: null,
    itemId: null,
    nickName: null,
    ItemName: null,
  },
  rules: {
    elderId: [
      { required: true, message: "老人ID不能为空", trigger: "blur" }
    ],
    itemId: [
      { required: true, message: "服务项目ID不能为空", trigger: "blur" }
    ],
  }
})


const dispUser = ref({
  disp_nickName:'王调度',
  disp_phoneNumber:'18404642881',
  disp_sex:'男',
})

const { queryParams, form, rules } = toRefs(data)

// 判断是否为管理员（可以根据实际情况调整判断逻辑）
const isAdmin = computed(() => {
  return userStore.roles && userStore.roles.includes('admin')
})

// 获取老人住址的方法
const getElderAddress = (row) => {
  // 优先从 elderInfo 获取
  if (row.elderInfo && row.elderInfo.address) {
    return row.elderInfo.address
  }
  // 如果没有 elderInfo，从 allElderList 中查找
  if (row.elderId) {
    const elder = allElderList.value.find(elder => elder.elderId == row.elderId)
    return elder ? elder.address : '未知地址'
  }
  // 最后从 elderUser 尝试获取（如果有的话）
  if (row.elderUser && row.elderUser.address) {
    return row.elderUser.address
  }
  return '未知地址'
}

// 老人选择变化处理
const handleElderChange = (elderId) => {
  // 可以在这里设置其他相关字段
  console.log('选择的老人ID:', elderId)
}

// 服务预约申请与记录列表查询
function getList() {
  console.log('当前用户ID:', userStore.id)
  console.log('是否管理员:', isAdmin.value)
  console.log('是否调度员:', userStore.id)

  // 获取服务项目列表
  listServiceitem(loadAllParams).then(response => {
    itemList.value = response.rows
    console.log('服务项目列表:', itemList.value)
  })

  // 根据用户角色获取不同的数据
  if (isAdmin.value|| userStore.id == '100') {
    // 管理员：获取所有老人信息
    listElderInfo(loadAllParams).then(response => {
       //若想实现修改和删除功能
      elderInfo.value = response.rows
      allElderList.value = response.rows
      console.log('所有老人信息allElderList:', allElderList.value)
    })
    
    // 管理员：获取所有预约数据
    loading.value = true
    listReservation(queryParams.value).then(response => {
      reservationList.value = response.rows
      console.log('所有预约列表reservationList:', reservationList.value)
      total.value = response.total
      loading.value = false
    })
  } else {
    // 普通用户：只获取自己的信息
    listElderInfo({ elderId: userStore.id }).then(response => {
      elderInfo.value = response.rows
      console.log('当前用户老人信息elderInfo.value:', elderInfo.value,elderInfo.value[0].id)
      // 对于普通用户，也要把自己的信息放到 allElderList 中，以便地址显示
      allElderList.value = response.rows
    })

    // 普通用户：只获取自己的预约数据
    loading.value = true
    const userQueryParams = {
      ...queryParams.value,
      elderId: userStore.id  // 强制过滤当前用户的数据
    }
    listReservation(userQueryParams).then(response => {
      reservationList.value = response.rows
      console.log('当前用户预约列表:', reservationList.value)
      total.value = response.total
      loading.value = false
    })
  }
}

// 新增审核功能的响应函数
const auditForm = ref({
  reserveStatus: '',
  auditOpinion: ''
})
const auditDialogOpen = ref(false) /// 审核对话框的打开状态
const selectedRow = ref(null)

// 打开审核对话框
function openAuditDialog(row) {


  selectedRow.value = row
  auditForm.value = {
    reserveStatus: '',
    auditOpinion: ''
  }
  auditDialogOpen.value = true
  console.log("准备审核的记录：", row)
}

/** 提交审核 */
function submitAudit() {
  proxy.$refs["auditFormRef"].validate(valid => {
    if (valid) {
      const updateData = {
        id: selectedRow.value.id, // 预约ID
        reserveStatus: auditForm.value.reserveStatus, // 审核结果
        auditOpinion: auditForm.value.auditOpinion,   // 审核意见
        auditId: userStore.id                         // 当前审核人ID
      }
      // 调用更新接口（这里使用 updateReservation）
      updateReservation(updateData).then(() => {
        proxy.$modal.msgSuccess("审核成功")
        auditDialogOpen.value = false
        getList()
      }).catch(() => {})
    }
  })
}

//控制审核人按钮
function openAuditorDialog(){
  //审核员审核后会插入他的ID，然后用户登录之后，会根据这个审核员的ID来查询到他的信息，这个ID需要从，这个大数据接口中获得
  //    getUser(reservationList.value[0].auditId).then(response => {
  //     auditForm.value = response.data
  //     console.log('当前用户信息dispUser1111111111:', auditForm.value)
  //   })
  auditorDialogOpen.value = true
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
    elderId: isAdmin.value || userStore.id == '100' ? null : userStore.id, // 管理员可以选择，普通用户自动设置
    itemId: null,
    itemName: null,
    reserveTime: null,
    remarks: null,
    reserveStatus: null,
    createTime: null,
    updateTime: null,
    elderInfoId: elderInfo.value[0].id,
    auditId: null,
    auditTime: null,
    auditOpinion: null
    
  }
  proxy.resetForm("reservationRef")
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
  title.value = "提交预约申请"

}

/** 修改按钮操作 */
function handleUpdate(row) {
  console.log('准备修改的记录：', row)
  reset()
  const _id = row.id || ids.value
  getReservation(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改服务预约申请与记录"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["reservationRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateReservation(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList() // 重新获取列表，确保显示最新数据
        })
      } else {
        addReservation(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList() // 重新获取列表，确保显示最新数据
        })
        setTimeout(() => {
        router.push("/payment/pay");
      }, 500);
      }
    }
  })

}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除服务预约申请与记录编号为"' + _ids + '"的数据项？').then(function() {
    return delReservation(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/reservation/export', {
    ...queryParams.value
  }, `reservation_${new Date().getTime()}.xlsx`)
}




getList()



</script>

<style scoped>
.pending-status {
  position: relative;
  display: inline-block;
  font-weight: 600;
  background: linear-gradient(45deg, #ff6b6b, #4ecdc4, #45b7d1, #96ceb4, #feca57);
  background-size: 300% 300%;
  background-clip: text;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  animation: gradient-flow 3s ease-in-out infinite, pulse 2s ease-in-out infinite;
}

.pending-status::before {
  content: '';
  position: absolute;
  top: -2px;
  left: -2px;
  right: -2px;
  bottom: -2px;
  background: linear-gradient(45deg, #ff6b6b, #4ecdc4, #45b7d1, #96ceb4, #feca57);
  background-size: 300% 300%;
  border-radius: 4px;
  z-index: -1;
  animation: gradient-flow 3s ease-in-out infinite;
  opacity: 0.3;
  filter: blur(8px);
}

.loading-dots {
  font-weight: 600;
  background: linear-gradient(45deg, #ff6b6b, #4ecdc4, #45b7d1, #96ceb4, #feca57);
  background-size: 300% 300%;
  background-clip: text;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  animation: gradient-flow 3s ease-in-out infinite, dots-fade 1.5s ease-in-out infinite;
}

@keyframes gradient-flow {
  0%, 100% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
}

@keyframes pulse {
  0%, 100% {
    transform: scale(1);
    text-shadow: 0 0 5px rgba(255, 107, 107, 0.3);
  }
  50% {
    transform: scale(1.05);
    text-shadow: 0 0 15px rgba(255, 107, 107, 0.6), 0 0 25px rgba(78, 205, 196, 0.4);
  }
}

@keyframes dots-fade {
  0%, 20% {
    opacity: 0.2;
    transform: scale(0.8);
  }
  40% {
    opacity: 0.5;
    transform: scale(1);
  }
  60% {
    opacity: 1;
    transform: scale(1.1);
    text-shadow: 0 0 10px rgba(255, 107, 107, 0.6);
  }
  80%, 100% {
    opacity: 0.2;
    transform: scale(0.8);
  }
}
</style>