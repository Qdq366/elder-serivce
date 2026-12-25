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

<!-- 派工单状态 -->
<el-table-column label="派工单状态" align="center" width="120">
  <template #default="scope">
    <span>{{ scope.row.dispatchStatus || '未派发' }}</span>
  </template>
</el-table-column>



      <!-- 列表左侧按钮 -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="160">
        <template #default="scope">
          <el-button  link type="info" icon="User"  @click="openAuditorDialog(scope.row)">查看审核人</el-button>
          <el-button  link type="info" icon="User"  @click="openServiceDialog(scope.row)">选择服务人员</el-button>
          <el-button  link type="info" icon="User"  @click="openAuditorDialog(scope.row)">查看派发人员</el-button>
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

     <!-- 选择服务人员信息 -->
    <el-dialog title="选择服务人员" v-model="ServiceDialogOpen" width="500px" append-to-body>
  <el-form :model="form" label-width="140px">
    <el-form-item label="选择服务人员" prop="serviceId" v-if="form.id == null">
      <el-select
        v-model="form.dispatcherId"
        filterable
        remote
        reserve-keyword
        clearable
        placeholder="请输入服务人员姓名进行搜索"
        :remote-method="searchService"
        :loading="Serviceloading"
      >
        <el-option
          v-for="item in ServiceOptions"
          :key="item.userId"
          :label="item.nickName"
          :value="item.userId"
        />
      </el-select>
    </el-form-item>
  </el-form>
  <template #footer>
    <div class="dialog-footer">
      <el-button @click="cancelServiceDialog">取 消</el-button>
      <el-button type="primary" @click="confirmServiceSelect">确 定</el-button>
    </div>
  </template>
</el-dialog>

     
  </div>
</template>

<script setup name="Reservation">
import { listReservation, getReservation, delReservation, addReservation, updateReservation} from "@/api/manage/reservation"
//派发任务的接口
import { listDispatch, getDispatch, delDispatch, addDispatch, updateDispatch } from "@/api/manage/dispatch"
import { getUser101 } from "@/api/manage/dispatch"
import { getUser } from "@/api/system/user"
import { listElderInfo } from "@/api/manage/elderInfo"
import { listServiceitem }from "@/api/manage/serviceitem"
import {loadAllParams} from '@/api/page.js'
import useUserStore from '@/store/modules/user'
import { get } from "@vueuse/core"
import { reactive } from "vue"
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
const auditorDialogOpen = ref(false) // 审核人对话框的打开状态
const dispatchList = ref([]) // 派单列表
//远程搜索服务人员
const ServiceDialogOpen = ref(false) /// 审核人对话框的打开状态
const ServiceUserList = ref([])   //所有服务人员信息
const Serviceloading = ref(false) //加载状态
const ServiceOptions = ref([]) //搜索结果列表

//远程搜索服务人员
function searchService(query){
    if (!query) {
    ServiceOptions.value = []
    return
  }
  Serviceloading.value = true
    setTimeout(() => {
    ServiceOptions.value = ServiceUserList.value.filter(item =>
      item.nickName.toLowerCase().includes(query.toLowerCase())
    )
     console.log('打印搜索到的人员ID', ServiceOptions.value[0].userId) // 打印搜索到的人员
     Serviceloading.value = false
  }, 300) // 模拟异步
}

// ---------------------------------
// 当前操作的预约行
const currentReserveRow = ref(null)

// 打开选择服务人员弹窗
function openServiceDialog(row) {
  currentReserveRow.value = row // 保存当前行数据
  ServiceDialogOpen.value = true
  form.value.dispatcherId = null // 重置选择框
}

// 取消按钮：关闭弹窗并重置
function cancelServiceDialog() {
  ServiceDialogOpen.value = false
  form.value.dispatcherId = null
}

// 确定按钮：调用 addDispatch 接口
function confirmServiceSelect() {
  if (!form.value.dispatcherId) {
    proxy.$modal.msgError("请选择服务人员！")
    return
  }

  const payload = {
    reserveId: currentReserveRow.value.id,     // 当前预约ID
    dispatcherId: userStore.id,                // 当前登录用户（调度员）
    workerId: form.value.dispatcherId,         // 选择的服务人员ID
    dispatchStatus: '已派单',                   // 默认状态
  }

  addDispatch(payload).then(res => {
    proxy.$modal.msgSuccess("派发成功！")
    ServiceDialogOpen.value = false
    form.value.dispatcherId = null
    getList() //  重新加载表格，显示派发时间和状态
  }).catch(() => {
    proxy.$modal.msgError("派发失败，请重试")
  })
}


// --------------------------------------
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

const { queryParams, form, rules ,DispQueryParams } = toRefs(data)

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

function getUserList101() { 
  getUser101().then(response => {
    ServiceUserList.value = response.data
    console.log('所有服务人员信息:', ServiceUserList.value)
  })
}

// getList：并行获取预约信息 + 派单信息，并按 reserve.id 合并
async function getList() {
  loading.value = true;

  try {
    // 并行请求两个接口
    const [reservationRes, dispatchRes] = await Promise.all([
      listReservation(queryParams.value),
      listDispatch(loadAllParams)
    ]);

    // 原始数据
    const reservationData = reservationRes.rows || [];
    const dispatchData = dispatchRes.rows || [];

    total.value = reservationRes.total || 0;

    // === 构造派单映射表 reserveId -> dispatch 对象 ===
    const dispatchMap = new Map(dispatchData.map(d => [d.reserveId, d]));

    // === 合并数据 ===
    reservationList.value = reservationData.map(reserve => {
      const match = dispatchMap.get(reserve.id);
      if (match) {
        // 找到对应派单
        return {
          ...reserve,
          dispatchTime: match.dispatchTime,
          dispatchStatus: match.dispatchStatus,
          dispatcherId: match.dispatcherId,
          workerId: match.workerId,
        };
      } else {
        // 没有派单
        return {
          ...reserve,
          dispatchTime: null,
          dispatchStatus: "未派发",
          dispatcherId: null,
          workerId: null,
        };
      }
    });

    console.log("合并后的预约列表：", reservationList.value);

  } catch (error) {
    console.error("获取列表失败:", error);
  } finally {
    loading.value = false;
  }
}


function markDispatchedReservations() {
  const dispatchedIds = dispatchList.value.map(d => d.reserveId); // 所有已派发的预约ID
  reservationList.value = reservationList.value.map(r => ({
    ...r,
    dispatched: dispatchedIds.includes(r.id) // 新增一个字段：是否已派发
  }));
}


//控制审核人按钮
function openAuditorDialog(){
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
    auditOpinion: null,
    dispatcherId:null
    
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

/** 查询服务人员的派单与分发列表 */
function DispgetList() {
  listDispatch(queryParams.value).then(response => {
    dispatchList.value = response.rows
    console.log('所有服务人员派单与分发列表dispatchList:', dispatchList.value)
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
      }
    }
  })
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/reservation/export', {
    ...queryParams.value
  }, `reservation_${new Date().getTime()}.xlsx`)
}


getList()
//所有服务人员
getUserList101()
//派工单列表
DispgetList();
</script>
