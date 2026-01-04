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
  background: linear-gradient(135deg, #f5f7fa 0%, #e8ecf1 100%);
  border: none;
  position: relative;
}

.layout-demo::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: 
    radial-gradient(circle at 20% 50%, rgba(102, 126, 234, 0.05) 0%, transparent 50%),
    radial-gradient(circle at 80% 80%, rgba(17, 153, 142, 0.05) 0%, transparent 50%),
    radial-gradient(circle at 40% 20%, rgba(245, 87, 108, 0.03) 0%, transparent 50%);
  pointer-events: none;
  z-index: 0;
}

.layout-demo :deep(.arco-layout-sider) .logo {
  height: 32px;
  margin: 12px 8px;
  background: rgba(255, 255, 255, 0.2);
}

.layout-demo :deep(.arco-layout-sider-light) .logo {
  background: var(--color-fill-2);
}

.layout-demo :deep(.arco-layout-sider) {
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.04);
  z-index: 2;
}

.layout-demo :deep(.arco-layout-header) {
  height: 64px;
  line-height: 64px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
  display: flex;
  align-items: center;
  justify-content: space-between;
  z-index: 1;
  border-bottom: 1px solid rgba(229, 230, 235, 0.5);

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
  background: transparent;
  opacity: 0.8;
}

.layout-demo :deep(.arco-layout-content) {
  color: var(--color-text-2);
  font-weight: 400;
  font-size: 14px;
  background: transparent;
  position: relative;
  z-index: 1;
}

.layout-demo :deep(.arco-layout-footer),
.layout-demo :deep(.arco-layout-content) {
  display: flex;
  flex-direction: column;
  justify-content: center;
  font-size: 16px;
  font-stretch: condensed;
  text-align: center;
}

.view-container {
  height: 100%;
  width: 100%;
  animation: fadeIn 0.5s ease-in-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.footer {
  color: var(--color-text-2);
  font-weight: 500;
}
</style>
