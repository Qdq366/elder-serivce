<template>
  <div class="payDialog">
    <el-dialog v-model="payVisible" title="支付" width="40%" destroy-on-close  >
      <div class="payList">
        <div class="payView wx_pay">
          <el-radio v-model="payType" label="1">
            <img src="@/assets/pay/weixin.png" alt />微信支付
          </el-radio>
        </div>
        <div class="payView zfb_pay">
          <el-radio v-model="payType" label="2">
            <img src="@/assets/pay/zhifubao.png" alt />支付宝支付
          </el-radio>
        </div>
        <div class="payView yh_pay">
          <el-radio v-model="payType" label="3">
            <img src="@/assets/pay/yinhangka.png" alt />银行卡支付
            <el-icon :class="payType == 3 ? 'active' : ''">
              <ArrowDown />
            </el-icon>
          </el-radio>
        </div>

        <el-collapse-transition>
          <div class="yinhang_view" v-show="payType == 3">
            <div class="payView">
              <el-radio v-model="payType1" label="1">
                <img src="@/assets/pay/zhonghang.png" alt />中国银行
              </el-radio>
            </div>
            <div class="payView">
              <el-radio v-model="payType1" label="2">
                <img src="@/assets/pay/nongye.png" alt />中国农业银行
              </el-radio>
            </div>
            <div class="payView">
              <el-radio v-model="payType1" label="3">
                <img src="@/assets/pay/jianshe.png" alt />中国建设银行
              </el-radio>
            </div>
            <div class="payView">
              <el-radio v-model="payType1" label="4">
                <img src="@/assets/pay/gonghang.png" alt />中国工商银行
              </el-radio>
            </div>
            <div class="payView">
              <el-radio v-model="payType1" label="5">
                <img src="@/assets/pay/jiaotong.png" alt />交通银行
              </el-radio>
            </div>
          </div>
        </el-collapse-transition>

        <div class="payView ysf_pay">
          <el-radio v-model="payType" label="4">
            <img src="@/assets/pay/yunshanfu.png" alt />云闪付
          </el-radio>
        </div>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="cancel">取消</el-button>
          <el-button type="primary" @click="paySave">确认支付</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance, defineEmits } from "vue";
import { ArrowDown } from "@element-plus/icons-vue";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";

const router = useRouter(); // ✅ 获取路由实例
const emit = defineEmits(["payChange", "cancel", "close"]);

const payVisible = ref(true);
const tableName = ref("");
const form = ref({});
const payType = ref("");
const payType1 = ref("");

// 取消
const cancel = () => {
  payVisible.value = false;
  emit("cancel");
	setTimeout(() => {
	router.push("/appoint/reserve");
	}, 500);
};

// 关闭弹窗
const close = () => {
  emit("close");
    setTimeout(() => {
    router.push("/appoint/reserve");
  }, 500);
};

// 父组件调用
const payClick = (table, row) => {
  tableName.value = table;
  form.value = row;
  payVisible.value = true;
};

// 声明可暴露函数
defineExpose({
  payClick,
});

// 切换支付方式时，清空银行卡选项
function onPayTypeChange(val) {
  if (val !== "3") {
    payType1.value = "";
  }
}

// ✅ 支付确认逻辑
const paySave = () => {
  if (!payType.value) {
    ElMessage.error("请选择支付方式");
    return;
  }
  if (payType.value == 3 && !payType1.value) {
    ElMessage.error("请选择支付银行");
    return;
  }

  ElMessage.success("支付成功");

  // 关闭弹窗
  payVisible.value = false;

  setTimeout(() => {
    router.push("/appoint/reserve");
  }, 500);
};
</script>

<style lang="scss" scoped>
.payDialog {
  :deep(.el-dialog) {
    border-radius: 30px;
    .el-dialog__header {
      padding: 0;
    }
    .el-dialog__title {
      padding: 0 46px;
      height: 60px;
      line-height: 60px;
      border-radius: 30px 30px 30px 0;
      display: inline-block;
      color: #fff;
      width: auto;
      background: linear-gradient(120deg, #2891FF 0%, #2B53F0 100%);
    }
  }
}
.payList {
  padding: 40px;
  .yinhang_view {
    margin: 0 0 0 60px;
    width: calc(100% - 60px);
    :deep(.is-checked) {
      .el-radio__inner {
        background: #f00;
        border-color: #f00;
      }
      .el-radio__label {
        color: #f00;
      }
    }
  }
  .payView {
    width: 100%;
    padding: 20px 0;
    display: flex;
    justify-content: flex-start;
    align-items: center;
    border-bottom: 1px solid #d8d8d8;
    font-size: 18px;
    :deep(.el-radio) {
      .el-radio__label {
        display: flex;
        align-items: center;
        img {
          width: 30px;
          margin-right: 6px;
        }
        .el-icon {
          margin-left: 10px;
          transition: all 0.3s;
        }
        .active {
          transform: rotate(180deg);
        }
      }
    }
  }
}
</style>
