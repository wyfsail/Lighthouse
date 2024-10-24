
<template>
  <a-layout class="layout-demo">
    <a-layout-sider
        hide-trigger
        collapsible
        :collapsed="collapsed"
    >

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
        <a-menu-item key="首页">
          <IconHome />
          首页
        </a-menu-item>

        <a-sub-menu key="1">
          <template #title>
            <span><IconCalendar/>管理系统</span>
          </template>
          <a-menu-item key="用户管理">用户管理</a-menu-item>
          <a-menu-item key="通知公告">通知公告</a-menu-item>

          <a-sub-menu key="2" title="日志管理">
            <a-menu-item key="操作日志">操作日志</a-menu-item>
            <a-menu-item key="登录日志">登录日志</a-menu-item>
          </a-sub-menu>
        </a-sub-menu>

        <a-sub-menu key="系统监控">
          <template #title>
            <span><IconCalendar />系统监控</span>
          </template>
          <a-menu-item key="数据监控">数据监控</a-menu-item>
          <a-menu-item key="在线用户">在线用户</a-menu-item>
        </a-sub-menu>

      </a-menu>
    </a-layout-sider>

    <a-layout>
      <!--头部-->
      <a-layout-header style="padding-left: 20px;">
        <a-button shape="round" @click="onCollapse">
          <IconCaretRight v-if="collapsed" />
          <IconCaretLeft v-else />
        </a-button>
      </a-layout-header>

      <a-layout style="padding: 0 24px;">
        <a-breadcrumb :style="{ margin: '16px 0' }">
          <a-breadcrumb-item>Home</a-breadcrumb-item>
          <a-breadcrumb-item>List</a-breadcrumb-item>
          <a-breadcrumb-item>App</a-breadcrumb-item>
        </a-breadcrumb>

        <!--中部-->
        <a-layout-content>Content</a-layout-content>
        <!--底部-->
        <a-layout-footer>Footer</a-layout-footer>
      </a-layout>
    </a-layout>
  </a-layout>
</template>
<script>
import { defineComponent, ref } from 'vue';
import { Message} from '@arco-design/web-vue';
import {
  IconCaretRight,
  IconCaretLeft,
  IconHome,
  IconCalendar,
} from '@arco-design/web-vue/es/icon';

export default defineComponent({
  components: {
    IconCaretRight,
    IconCaretLeft,
    IconHome,
    IconCalendar,
  },
  setup() {
    const collapsed = ref(false);
    const onCollapse = () => {
      collapsed.value = !collapsed.value;
    };
    return {
      collapsed,
      onCollapse,
      onClickMenuItem(key) {
        Message.info({ content: `You select ${key}`, showIcon: true });
      }
    };
  },
});
</script>

<style scoped>

.system_logo {
  height: 50px;
  display: flex;
  justify-content: center;
  overflow: hidden;
  background: #83def4;
}
.layout-demo {
  height: 100vh;
  background: var(--color-fill-2);
  border: 1px solid var(--color-border);
}
.layout-demo :deep(.arco-layout-sider) .logo {
  height: 32px;
  margin: 12px 8px;
  background: rgba(255, 255, 255, 0.2);
}
.layout-demo :deep(.arco-layout-sider-light) .logo{
  background: var(--color-fill-2);
}
.layout-demo :deep(.arco-layout-header)  {
  height: 64px;
  line-height: 64px;
  background: var(--color-bg-3);
}
.layout-demo :deep(.arco-layout-footer) {
  height: 48px;
  color: var(--color-text-2);
  font-weight: 400;
  font-size: 14px;
  line-height: 48px;
}
.layout-demo :deep(.arco-layout-content) {
  color: var(--color-text-2);
  font-weight: 400;
  font-size: 14px;
  background: var(--color-bg-3);
}
.layout-demo :deep(.arco-layout-footer),
.layout-demo :deep(.arco-layout-content)  {
  display: flex;
  flex-direction: column;
  justify-content: center;
  color: var(--color-white);
  font-size: 16px;
  font-stretch: condensed;
  text-align: center;
}
</style>
