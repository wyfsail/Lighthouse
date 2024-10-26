<script setup>
import {
  IconCaretRight,
  IconCaretLeft,
  IconHome,
  IconCalendar,
} from '@arco-design/web-vue/es/icon';

const  hidden=defineModel("hidden",{required:true,type:Boolean,default:false});
defineProps({
  onClickMenuItem:Function
})
</script>

<template>

  <div class="system_logo">
    <!--      <img src="@/assets/images/logo.png" alt="logo">-->
  </div>
  <a-menu
      :defaultOpenKeys="['1']"
      :defaultSelectedKeys="['0_3']"
      :style="{ width: '100%' }"
      @menuItemClick="onClickMenuItem"
  >
    <!--左侧列表-->
    <a-menu-item key="main">
      <IconHome />
      首页
    </a-menu-item>

    <a-sub-menu key="1">
      <template #title>
        <span><IconCalendar/>管理系统</span>
      </template>
      <a-menu-item key="announcement">通知公告</a-menu-item>

      <a-sub-menu key="manage" title="用户管理">
        <a-menu-item key="students">学生</a-menu-item>
        <a-menu-item key="teachers">老师</a-menu-item>
        <a-menu-item key="parents">家长</a-menu-item>
      </a-sub-menu>


      <a-sub-menu key="2" title="日志管理">
        <a-menu-item key="operation">操作日志</a-menu-item>
        <a-menu-item key="logs">登录日志</a-menu-item>
      </a-sub-menu>
    </a-sub-menu>

    <a-sub-menu key="系统监控">
      <template #title>
        <span><IconCalendar />系统监控</span>
      </template>
      <a-menu-item key="monitoring">数据监控</a-menu-item>
      <a-menu-item key="online">在线用户</a-menu-item>
    </a-sub-menu>

  </a-menu>

</template>

<style scoped>
.system_logo {
  height: 50px;
  display: flex;
  justify-content: center;
  overflow: hidden;
  background: #83def4;
}
</style>