<script setup>
import {router} from "@/router/index.js"
const handleLogin=()=>{
  router.push("/prime")
}
</script>

<template>
<div class="navbar">
  <div class="topside">
    <img class="logo" alt="logo" src="">
    <span class="org">基于Hadoop校园行为分析平台</span>
  </div>
  <div class="menu">
    <ul>
      <li class="item" @click="handleLogin"><span>登录</span></li>
    </ul>
  </div>
</div>
</template>

<style scoped lang="scss">
.navbar{
  height:60px;
  width:calc(100% - 2px);
  display:flex;
  justify-content: space-between;
  position: fixed;
  left: 0;
  top: 0;
  z-index: 900;
  border: 1px solid hsla(0, 0%, 100%, .08);
  background: rgba(255,255,255,.6);
  .logo{
    height:24px;
  }
  .org{
    margin-left: 64px;
  }
}
.topside{
  position: absolute;
  top: 22px;
  left: 56px;
}
.menu{
  position: absolute;
  top: 20px;
  right: 56px;
  display: flex;
  align-items: center;
  height: 24px;
  font-family: PingFang SC;
  font-style: normal;
  font-weight: 400;
  font-size: 14px;
  line-height: 14px;
  ul{
    li{
      margin-left: 60px;
      position: relative;
      line-height: 24px;
      color: #000;
      span {
        cursor: pointer;
        &:hover{
          color:rgba(var(--blue-6));
        }
      }
    }
  }
}
</style>