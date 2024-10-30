<script setup>
import {
  IconCaretRight,
  IconCaretLeft,
  IconHome,
  IconCalendar,
} from '@arco-design/web-vue/es/icon';

const hidden = defineModel("hidden", {required: true, type: Boolean, default: false});
defineProps({
  onClickMenuItem: Function
})
import {onMounted} from "vue";
import {userMenuList} from "@/api/system.js";

onMounted(() => {
  userMenuList().then(res => {
    console.log(res)
  })
})
</script>

<template>

  <div class="system_logo">
    <!--      <img src="@/assets/images/logo.png" alt="logo">-->
    <img src="@/assets/images/computer/logo/logo1.png">
    <span>分析平台</span>
  </div>
  <a-menu
      :defaultOpenKeys="['1']"
      :defaultSelectedKeys="['0_3']"
      :style="{ width: '100%' }"
      @menuItemClick="onClickMenuItem"
  >
    <!--左侧列表-->
    <a-menu-item key="home">
      <IconHome/>
      首页
    </a-menu-item>

    <a-menu-item key="announcement">通知公告</a-menu-item>

    <a-menu-item key="user" title="用户管理">用户管理</a-menu-item>

    <a-menu-item key="postings">帖子管理</a-menu-item>

    <a-menu-item key="comments">评论管理</a-menu-item>

    <a-sub-menu>
      <template #title>
        <span><IconCalendar/>日志管理</span>
      </template>
      <a-menu-item key="operation">操作日志</a-menu-item>
      <a-menu-item key="logs">登录日志</a-menu-item>
    </a-sub-menu>

    <a-sub-menu>
      <template #title>
        <span><IconCalendar/>系统监控</span>
      </template>
      <a-menu-item key="monitoring">数据监控</a-menu-item>
      <a-menu-item key="online">在线用户</a-menu-item>
    </a-sub-menu>

  </a-menu>

</template>

<style scoped>
.system_logo {
  height: 64px;
  display: flex;
  justify-content: center;
  overflow: hidden;
  font-size: 16px;

  img {
    margin-left: 15px;
  }

  span {
    margin-top: 25px;
  }
}
</style>