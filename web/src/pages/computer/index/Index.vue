
<template>
  <a-layout class="layout-demo">
    <!--导航栏-->
    <a-layout-sider hide-trigger collapsible :collapsed="collapsed">
      <MenuView :hidden="false" :on-click-menu-item="onClickMenuItem"></MenuView>
      <!-- trigger -->
      <template #trigger="{ collapsed }">
        <IconCaretRight v-if="collapsed"></IconCaretRight>
        <IconCaretLeft v-else></IconCaretLeft>
      </template>
    </a-layout-sider>

    <!--头部-->
    <a-layout>
      <!--导航栏伸缩-->
      <a-layout-header>
        <a-button shape="round" @click="onCollapse"  class="ss">
          <IconCaretRight v-if="collapsed" />
          <IconCaretLeft v-else />
        </a-button>

        <a-space size="large" class="tx">
            <a-dropdown @select="handleSelect">
              <a-avatar :size="45" shape="square">arco</a-avatar>
              <template #content>
                <a-doption>个人中心</a-doption>
                <a-doption>退出</a-doption>
              </template>
            </a-dropdown>
        </a-space>
      </a-layout-header>

      <!--中部-->
      <a-layout style="padding: 10px 10px;">
        <a-layout-content>
          <div class="view-container">
            <router-view></router-view>
          </div>
        </a-layout-content>

        <!--底部-->
        <a-layout-footer class="footer">

        </a-layout-footer>

      </a-layout>
    </a-layout>
  </a-layout>
</template>

<script setup>
import { defineComponent, ref } from 'vue';
import MenuView from '../index/components/Menu.vue';
import { Message} from '@arco-design/web-vue';
import {
  IconCaretRight,
  IconCaretLeft,
  IconHome,
  IconCalendar,
} from '@arco-design/web-vue/es/icon';
import {router} from "@/router/index.js";

const onClickMenuItem=(key)=> {
  Message.info({ content: `You select ${key}`, showIcon: true });
  router.push({ path: key });
}
const collapsed = ref(false);
const onCollapse = () =>{
  collapsed.value = !collapsed.value;
}

</script>

<style scoped>

.layout-demo {
  height: calc(100vh - 2px);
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
  display: flex;
  align-items: center;
  justify-content: space-between;
  .tx{
    margin-right: 40px;
  }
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

.view-container{
  height: 100%;
  width: 100%;
}
</style>
