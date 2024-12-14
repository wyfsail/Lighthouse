<template>
    <div class="loading-container">
        <div class="loading-spinner"></div>
        <div class="loading-text">登录状态检查中...</div>
        <div v-if="message" class="error-message">{{ message }}</div>
    </div>
</template>

<script setup>
import {onMounted, ref} from "vue";
import {getParam} from '@/utils/method';
import {router} from '@/router';
import {doLoginByTicket, goSsoAuthUrl, isLoginApi} from "@/api/auth.js";

// 获取参数
const back = getParam('back') || router.currentRoute.value.query.back;
const ticket = getParam('ticket') || router.currentRoute.value.query.ticket;

const message = ref("")
// 页面加载后触发
onMounted(() => {
  isLoginApi().then(res => {
    if (res.data.isLogin) {
      router.push("/m/page")
    } else {
      if (ticket) {
        handleLoginByTicket(ticket);
      } else {
        handleToSsoAuthUrl();
      }
    }
  })
})

// 重定向至认证中心
function handleToSsoAuthUrl() {
  goSsoAuthUrl().then((res) => {
    console.log(res.data)
    location.href = res.data;
  })
}

// 根据ticket值登录
function handleLoginByTicket(ticket) {
  doLoginByTicket(ticket).then((res) => {
    console.log('/sso/doLoginByTicket 返回数据', res);
    if (res.code === 200) {
      localStorage.setItem('cn-tecgui', res.data);
      location.href = decodeURIComponent("/");
    } else {
      message.value = res.msg
      console.log(res.msg);
    }
  })
}

</script>

<style scoped>
.loading-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 100vh;
}

.loading-spinner {
    width: 40px;
    height: 40px;
    border: 4px solid #f3f3f3;
    border-top: 4px solid rgb(var(--primary-6));
    border-radius: 50%;
    animation: spin 1s linear infinite;
    margin-bottom: 15px;
}

.loading-text {
    font-size: 16px;
    color: #666;
}

.error-message {
    margin-top: 10px;
    color: #ff4444;
    font-size: 14px;
}

@keyframes spin {
    0% {
        transform: rotate(0deg);
    }

    100% {
        transform: rotate(360deg);
    }
}
</style>
