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
          v-hasPermi="['manage:reservation:export']"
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
      
     <!-- 派发时间 -->
<el-table-column label="派发时间" align="center" width="150">
  <template #default="scope">
    <span>
      {{ scope.row.dispatchTime
        ? parseTime(scope.row.dispatchTime, '{y}-{m}-{d}')
        : '—' }}
    </span>
  </template>
</el-table-column>

<!-- 派工单状态 -->
<el-table-column label="派工单状态" align="center" width="120">
  <template #default="scope">
    <span>{{ scope.row.dispatchStatus || '未派发' }}</span>
  </template>
</el-table-column>

<el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="220">
  <template #default="scope">
    <el-button link type="info" icon="Avatar" @click="openAuditorDialog(scope.row)">查看派发人员</el-button>
   <el-button link type="default" icon="Notebook" @click="handleAdd(scope.row)">填报服务记录</el-button>
       <el-button link type="primary" icon="Check" @click="openDispatchDialog(scope.row)">修改派工单状态</el-button>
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

     <!-- 确认派工单对话框 -->
<el-dialog
  title="确认派工单状态"
  v-model="dispatchDialogOpen"
  width="400px"
  append-to-body
>
  <el-form ref="dispatchFormRef" :model="dispatchForm" label-width="120px">
    <el-form-item label="派工单状态" prop="dispatchStatus">
      <el-select v-model="dispatchForm.dispatchStatus" placeholder="请选择状态">
       <el-option label="已完成" value="已完成" />
        <el-option label="服务中" value="服务中" />
      </el-select>
    </el-form-item>
  </el-form>

  <template #footer>
    <div class="dialog-footer">
      <el-button @click="dispatchDialogOpen = false">取 消</el-button>
      <el-button type="primary" @click="confirmDispatch">确 定</el-button>
    </div>
  </template>
</el-dialog>
<!-- 添加或修改服务人员填写的服务执行详情对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="executionRef" :model="form" :rules="rules" label-width="160px">

        <el-form-item label="服务执行情况描述" prop="executionDesc">
          <el-input v-model="form.executionDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>

        <el-form-item label="服务现场照片" prop="photosUrls">
          <image-upload v-model="form.photosUrls"/>
        </el-form-item>
        <el-form-item label="服务完成签字确认照片" prop="signatureUrl">
          <image-upload v-model="form.signatureUrl"/>
        </el-form-item>
      </el-form>
      <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitExecution">确 定</el-button>
        <el-button @click="cancelExecution">取 消</el-button>
      </div>
    </template>
    </el-dialog>
  </div>
</template>

<script setup name="Reservation">
import { listReservation, getReservation, delReservation, addReservation, updateReservation} from "@/api/manage/reservation"
//派发任务的接口
import { listDispatch, getDispatch, delDispatch, addDispatch, updateDispatch } from "@/api/manage/dispatch"
//服务执行接口
import { listExecution, getExecution, delExecution, addExecution, updateExecution } from "@/api/manage/execution"
import {loadAllParams} from '@/api/page.js'
import useUserStore from '@/store/modules/user'
import { reactive } from "vue"
import { useRouter } from 'vue-router'
const router = useRouter()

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

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    elderId: null,
    itemId: null,
    nickName: null,
    ItemName: null,
  }
})


// ----------------------------------------
// 新增的弹窗控制与表单
const dispatchDialogOpen = ref(false)
const dispatchForm = ref({
  id: null,           // 派工单ID
  reserveId: null,    // 对应预约ID
  dispatchStatus: '', // 派工单状态
})



// 点击“确定”后提交修改
async function confirmDispatch() {
  try {
    const { id, dispatchStatus } = dispatchForm.value
    if (!dispatchStatus) {
      proxy.$modal.msgError('请选择派工单状态！')
      return
    }

    await updateDispatch({
      id,
      dispatchStatus
    })
    proxy.$modal.msgSuccess("派工单状态更新成功！")
    dispatchDialogOpen.value = false
    // 刷新表格
    getList()
  } catch (error) {
    console.error('更新派工单失败:', error)
    proxy.$modal.msgError('更新派工单失败！')
  }
}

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

/** 点击确定：提交服务执行详情 */
async function submitExecution() {
  try {
    await proxy.$refs["executionRef"].validate(); // 表单校验
    const data = {
      ...form.value,
    };
    const res = await addExecution(data);
    if (res.code === 200) {
      proxy.$modal.msgSuccess("服务执行记录添加成功！");
      open.value = false;
      getList(); // 刷新表格
    } else {
      proxy.$modal.msgError(res.msg || "提交失败");
    }
  } catch (error) {
    console.error("提交服务执行记录失败：", error);
    proxy.$modal.msgError("提交失败！");
  }
}

/** 点击取消：重置表单并关闭弹窗 */
function cancelExecution() {
  proxy.resetForm("executionRef");
  open.value = false;
}

/** 新增按钮操作 */
function handleAdd(row) {
  if (!row.dispatchId) {
    proxy.$modal.msgError('该预约还没有派工单，无法填写执行记录！');
    return;
  }
  
  open.value = true;
  title.value = "添加服务人员填写的服务执行详情";
  form.value = {
    taskId: row.dispatchId, // ✅ 改为派工单ID
    dispatcherId: row.dispatcherId,
    executionDesc: '',
    photosUrls: '',
    signatureUrl: ''
  };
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
    return {
      ...reserve,
      dispatchId: match.id, // ✅ 新增：派工单ID
      dispatchTime: match.dispatchTime,
      dispatchStatus: match.dispatchStatus,
      dispatcherId: match.dispatcherId,
      workerId: match.workerId,
    };
  } else {
    return {
      ...reserve,
      dispatchId: null, // ✅ 没有派工单时设为 null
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

// 打开弹窗并赋值
function openDispatchDialog(row) {
    getList()
    //派工单列表
    DispgetList();
    
  if (!row.dispatchStatus || row.dispatchStatus === '未派发') {
    proxy.$modal.msgError('该预约尚未派发，无法确认派工单！')
    return
  }
  // 找到对应派工单信息
  const match = dispatchList.value.find(d => d.reserveId === row.id)
  if (!match) {
    proxy.$modal.msgError('未找到该预约对应的派工单！')
    return
  }

  dispatchForm.value = {
    id: match.id,
    reserveId: match.reserveId,
    dispatchStatus: match.dispatchStatus
  }
  dispatchDialogOpen.value = true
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
    console.log('所有服务人员派单与分发列表:', dispatchList.value)
  })
}


/** 导出按钮操作 */
function handleExport() {
  proxy.download('manage/reservation/export', {
    ...queryParams.value
  }, `reservation_${new Date().getTime()}.xlsx`)
}


getList()
//派工单列表
DispgetList();
</script>

