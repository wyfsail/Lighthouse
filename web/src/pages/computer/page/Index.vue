<template>
  <a-spin class="load" :loading="store.loading" tip="数据加载中...">
    <a-layout class="layout-demo">
      <!--导航栏-->
      <a-layout-sider hide-trigger collapsible :collapsed="collapsed">
        <MenuView :hidden="false"></MenuView>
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
          <Header :coll="onCollapse" :collapsed="collapsed"></Header>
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
            <div class="footer">CopyRight by &copy; tecgui.cn</div>
          </a-layout-footer>

        </a-layout>
      </a-layout>
    </a-layout>
  </a-spin>
</template>

<script setup>
import {onMounted, ref} from 'vue';
import MenuView from './components/Menu.vue';
import {IconCaretLeft, IconCaretRight,} from '@arco-design/web-vue/es/icon';
import Header from "./components/Header.vue";
import {getUserInfo, isLoginApi} from '@/api/auth'
import {getExtPath, handleLogin} from "@/utils/auth.js"
import {useDataStore} from "@/stores/index.js"

const collapsed = ref(false);
const onCollapse = () => {
  collapsed.value = !collapsed.value;
}
const store = useDataStore()

onMounted(() => {
  isLoginApi().then((res) => {
    if (!res.data.isLogin && getExtPath()) {
      handleLogin()
    } else if (res.data) {
      getUserInfo().then(res => {
        store.setUser(res.data)
      })
    }
  })
})
</script>

<style scoped>
.load {
  width: 100%;
  height: 100%;
}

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

.layout-demo :deep(.arco-layout-sider-light) .logo {
  background: var(--color-fill-2);
}

.layout-demo :deep(.arco-layout-header) {
  height: 64px;
  line-height: 64px;
  background: var(--color-bg-3);
  display: flex;
  align-items: center;
  justify-content: space-between;

  .tx {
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
.layout-demo :deep(.arco-layout-content) {
  display: flex;
  flex-direction: column;
  justify-content: center;
  color: var(--color-white);
  font-size: 16px;
  font-stretch: condensed;
  text-align: center;
}

.view-container {
  height: 100%;
  width: 100%;
}

.footer {
  color: var(--color-text-2);
}
</style>
