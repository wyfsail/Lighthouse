<script setup>
import {router} from "@/router/index.js"
import {onMounted} from "vue";
import {getUserInfo, isLoginApi} from "@/api/auth.js";
import {useDataStore} from "@/stores/index.js";
import {handleLogin, handleLogout} from "@/utils/auth.js";

const store = useDataStore()
const handleToLogin = () => {
  handleLogin()
}
const handleToPage = () => {
  router.push("/page")
}
const handleToView = () => {
  router.push("/visualization")
}
onMounted(() => {
  isLoginApi().then(res => {
    console.log(res)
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
      <span class="org">代号“灯塔”文章分析管理平台</span>
    </div>
    <div class="menu">
      <a-trigger :unmount-on-close="false" auto-fit-position position="top">
        <div class="item">
          <span>移动端</span>
        </div>
        <template #content>
          <div class="hover-panel">
            <img alt="移动端" class="img" src="@/assets/images/computer/qr.png">
            <p>扫码访问移动端</p>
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
    width: 300px;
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
  height: 180px;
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
}
</style>