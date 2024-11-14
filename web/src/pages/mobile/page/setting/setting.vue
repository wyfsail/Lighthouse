<script setup>
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {reactive} from "vue"
import {handleLogout} from "@/utils/auth.js";
const settingList=reactive({
  nick:false,
  er:false
})
const logout=()=>{
  handleLogout()
}

</script>

<template>
  <BackStatusBar class="status-bar" title="设置"></BackStatusBar>
  <div class="content">
  </div>
  <div class="setting-container">
    <div class="setting-item">
      <span>匿名使用</span>
      <div class="">
        <van-switch size="20px" v-model="settingList.nick"></van-switch>
      </div>
    </div>
    <div class="setting-item">
      <span>恶意消息屏蔽</span>
      <div class="">
        <van-switch size="20px" v-model="settingList.er"></van-switch>
      </div>
    </div>
    <div class="logout">
      <van-button type="danger" :size="'small'" class="logout-btn" @click="logout">退出登录</van-button>
    </div>
  </div>
</template>

<style scoped>
.setting-container {
  padding:10px 10px 0 10px;
  width: 100%;
  min-height: calc(100vh - 50px);
  background: var(--color-fill-1);
  .setting-item{
    width: calc(100% - 40px);
    border-radius: 10px;
    margin: 10px 0;
    padding:0 10px;
    height: 40px;
    background: var(--color-bg-1);
    display: flex;
    justify-content: space-between;
    align-items: center;
    span{
      font-size: 14px;
    }
  }
  .logout{
    position: absolute;
    bottom: 30px;
    width: 100%;
    display: flex;
    justify-content: center;
    .logout-btn{
      width: 60vw;
      margin: auto;
    }
  }
  :deep(.van-switch--on){
    background: rgb(var(--arcoblue-6));
  }
  :deep(.van-button--danger){
    background: rgb(var(--red-6));
    border: rgb(var(--red-6));
  }
}
</style>