<script setup>
import {router} from "@/router/index.js"
import {onMounted, ref} from "vue";
import {getUserInfo, isLoginApi} from "@/api/auth.js";
import {useDataStore} from "@/stores/index.js";
import {handleLogin, handleLogout} from "@/utils/auth.js";

const store = useDataStore()
const qrCodeUrl = ref('')
const isLocal = ref(false)

const handleToLogin = () => {
  handleLogin()
}
const handleToPage = () => {
  router.push("/page")
}
const handleToView = () => {
  router.push("/visualization")
}

const generateQRCode = () => {
  // 获取当前地址
  const origin = window.location.origin;
  // 移动端地址
  const mobileUrl = `${origin}/m`;
  
  // 检测是否为本地回环地址
  const hostname = window.location.hostname;
  if (hostname === 'localhost' || hostname === '127.0.0.1') {
      isLocal.value = true;
  }
  
  // 使用在线API生成二维码，避免引入额外依赖导致构建问题
  qrCodeUrl.value = `https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=${encodeURIComponent(mobileUrl)}`;
}

onMounted(() => {
  generateQRCode()
  isLoginApi().then(res => {
    if (res.data.isLogin) {
      getUserInfo().then(res => {
        store.setUser(res.data)
      })
    }
  })
})
</script>

<template>
  <div class="navbar">
    <div class="topside">
      <img alt="logo" class="logo" src="@/assets/images/computer/logo/logo2.png"/>
      <span class="org">代号灯塔</span>
    </div>
    <div class="menu">
      <a-trigger :unmount-on-close="false" auto-fit-position position="top">
        <div class="item">
          <span>移动端</span>
        </div>
        <template #content>
          <div class="hover-panel">
            <img v-if="qrCodeUrl" :src="qrCodeUrl" class="img" alt="扫码访问移动端">
            <div v-else class="img-placeholder">生成中...</div>
            <p>扫码访问移动端</p>
            <p v-if="isLocal" class="warning-text">当前为本地地址<br>手机可能无法访问<br>请使用局域网IP</p>
          </div>
        </template>
      </a-trigger>
      <div v-if="store.user.uid==null" class="item" @click="handleToLogin">
        <span>登录</span>
      </div>
      <div v-if="store.user.uid!==null" class="item" @click="handleToView">
        <span>数据分析</span>
      </div>
      <div v-if="store.user.uid!==null" class="item" @click="handleToPage">
        <span>数据管理</span>
      </div>
      <div v-if="store.user.uid!==null" class="item">
        <a-avatar :image-url="store.user.avatar" :size="40" shape="square"></a-avatar>
      </div>
      <div class="item">
        <a-dropdown>
          <p>{{ store.user.nickName == null ? store.user.userName : store.user.nickName }}</p>
          <template #content>
            <a-doption @click="handleLogout()">退出登录</a-doption>
          </template>
        </a-dropdown>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.navbar {
  height: 60px;
  width: calc(100% - 2px);
  display: flex;
  justify-content: space-between;
  position: fixed;
  left: 0;
  top: 0;
  z-index: 900;
  border: 1px solid hsla(0, 0%, 100%, .08);
  background: rgba(255, 255, 255, .6);

  .logo {
    height: 48px;
  }

  .org {
    position: absolute;
    font-size: 18px;
    width: 400px;
    top: 16px;
  }
}

.topside {
  position: absolute;
  top: 5px;
  left: 16px;
}

.menu {
  position: absolute;
  right: 56px;
  display: flex;
  align-items: center;
  height: 64px;
  font-style: normal;
  font-weight: 400;
  font-size: 14px;
  line-height: 14px;

  .item {
    margin: 0 15px;
    height: 64px;
    display: flex;
    align-items: center;
    span {
      &:hover {
        color: rgb(var(--primary-6));
        cursor: pointer;
      }
    }
  }
}

.hover-panel {
  width: 150px;
  height: auto;
  padding: 10px 20px;
  border-radius: 10px;
  background-color: #ffffff;
  text-align: center;

  p {
    margin-block-start: 0;
    margin-block-end: 0;
  }

  .img {
    width: 150px;
    height: 150px;
  }
  
  .img-placeholder {
    width: 150px;
    height: 150px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f5f5f5;
    color: #999;
    margin-bottom: 5px;
  }
  
  .warning-text {
    font-size: 12px;
    color: #ff4d4f;
    margin-top: 8px;
    line-height: 1.4;
  }
}
</style>