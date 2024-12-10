<script setup>
import {router} from "@/router/index.js"
import {onMounted} from "vue";
import {getUserInfo, isLoginApi} from "@/api/auth.js";
import {useDataStore} from "@/stores/index.js";
import {handleLogin} from "@/utils/auth.js";

const store = useDataStore()
const handleToLogin = () => {
  handleLogin()
}
const handleToPage=()=>{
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
      <img class="logo" alt="logo" src="@/assets/images/computer/logo/logo2.png"/>
      <span class="org">代号“灯塔”文章分析管理平台</span>
    </div>
    <div class="menu">
      <a-trigger position="top" auto-fit-position :unmount-on-close="false">
        <div class="item">
          <span>移动端</span>
        </div>
        <template #content>
          <div class="hover-panel">
            <img class="img" src="@/assets/images/computer/qr.png" alt="移动端">
            <p>扫码访问移动端</p>
          </div>
        </template>
      </a-trigger>
      <div class="item" @click="handleToLogin" v-if="store.user.uid==null">
        <span>登录</span>
      </div>
      <div class="item" @click="handleToView" v-if="store.user.uid!==null">
        <span>数据分析</span>
      </div>
      <div class="item" @click="handleToPage" v-if="store.user.uid!==null">
        <span>数据管理</span>
      </div>
      <div class="item" v-if="store.user.uid!==null">
        <a-avatar :size="40" shape="square" :image-url="store.user.avatar"></a-avatar>
      </div>
      <div class="item">
        <p>{{ store.user.nickName == null ? store.user.userName : store.user.nickName }}</p>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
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
  top: 20px;
  right: 56px;
  display: flex;
  align-items: center;
  height: 24px;
  font-style: normal;
  font-weight: 400;
  font-size: 14px;
  line-height: 14px;

  .item {
    margin: 0 15px;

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