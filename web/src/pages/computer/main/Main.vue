<template>
  <a-layout class="layout-container">
    <a-layout-sider collapsible breakpoint="xl">
      <MenuView :hidden="false" :on-click-menu-item="onClickMenuItem"></MenuView>
      <!-- trigger -->
      <template #trigger="{ collapsed }">
        <IconCaretRight v-if="collapsed"></IconCaretRight>
        <IconCaretLeft v-else></IconCaretLeft>
      </template>
    </a-layout-sider>
    <a-layout>

      <a-layout-header style="padding-left: 20px;">
        Header
      </a-layout-header >

      <a-layout style="padding: 10px 10px;">

        <a-layout-content>
          <div class="view-container">
            <RouterView></RouterView>
          </div>
        </a-layout-content>

        <a-layout-footer>Footer</a-layout-footer>

      </a-layout>
    </a-layout>
  </a-layout>
</template>

<script setup>
import { Message} from '@arco-design/web-vue';
import MenuView  from "./components/Menu.vue"
import {
  IconCaretRight,
  IconCaretLeft,
  IconHome,
  IconCalendar,
} from '@arco-design/web-vue/es/icon';

const onClickMenuItem=(key)=> {
  Message.info({ content: `You select ${key}`, showIcon: true });
}
</script>

<style scoped>
.layout-container {
  height: calc(100vh - 2px);
  background: var(--color-fill-2);
  border: 1px solid var(--color-border);
}
.layout-container :deep(.arco-layout-sider) .logo {
  height: 32px;
  margin: 12px 8px;
  background: rgba(255, 255, 255, 0.2);
}
.layout-container :deep(.arco-layout-sider-light) .logo{
  background: var(--color-fill-2);
}
.layout-container :deep(.arco-layout-header)  {
  height: 64px;
  line-height: 64px;
  background: var(--color-bg-3);
}
.layout-container :deep(.arco-layout-footer) {
  height: 48px;
  color: var(--color-text-4);
  font-weight: 400;
  font-size: 14px;
  line-height: 48px;
}
.layout-container :deep(.arco-layout-content) {
  color: var(--color-text-2);
  font-weight: 400;
  font-size: 14px;
  background: var(--color-bg-3);
}
.layout-container :deep(.arco-layout-footer),
.layout-container :deep(.arco-layout-content)  {
  display: flex;
  flex-direction: column;
  justify-content: center;
  color: var(--color-white);
  font-size: 16px;
  font-stretch: condensed;
  text-align: center;
}
.view-container{
  width: 100%;
  height: 100%;
}
</style>
