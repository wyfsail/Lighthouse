<script setup>
import {
  IconHome,
  IconCalendar,
  IconUserGroup,
  IconMessage,
  IconCommon,
  IconList,
  IconPen,
  IconUser,
  IconLock,
  IconFile,
  IconFindReplace,
  IconEdit,
  IconCalendarClock,
  IconSettings,
  IconCompass,
  IconCloud,
}
  from '@arco-design/web-vue/es/icon';

import {defineModel, defineProps, onMounted, ref, reactive} from "vue";
import {userMenuList} from "@/api/computer/system.js";
import {Message} from '@arco-design/web-vue';
import {router} from '@/router/index.js'

const hidden = defineModel("hidden", {required: true, type: Boolean, default: false});
defineProps({
  onClickMenuItem: Function
})

const onClickMenuItem = (menu) => {
  if (menu.url) {
    router.push(menu.url);
  } else {
    Message.warning('该菜单项没有配置跳转地址');
  }
}

// 定义响应式菜单数据
const menuData = ref([]);
const loading = ref(true);

onMounted(() => {
  userMenuList().then(res => {
    menuData.value = res.data;
    loading.value = false;  // 数据加载完成
  })
})

// 图标映射
const iconMap = {
  home: IconHome,
  calendar: IconCalendar,
  userGroup: IconUserGroup,
  message: IconMessage,
  common: IconCommon,
  list: IconList,
  pen: IconPen,
  user: IconUser,
  lock: IconLock,
  file: IconFile,
  findReplace: IconFindReplace,
  edit: IconEdit,
  CalendarClock: IconCalendarClock,
  settings: IconSettings,
  compass: IconCompass,
  cloud: IconCloud,
};

</script>

<template>

  <div class="system_logo">
    <!--      <img src="@/assets/images/logo.png" alt="logo">-->
    <img src="@/assets/images/computer/logo/logo2.png">
  </div>


  <a-spin :loading="loading" :size="28" class="loading">

    <a-menu>
      <!--左侧列表-->
      <template v-for="menu in menuData" :key="menu.id">
        <!-- 动态渲染菜单项 -->
        <a-menu-item
            v-if="menu.type === 'menu'"
            :key="menu.id"
            :url="menu.url"
            @click="onClickMenuItem(menu)"
        >
          <component :is="iconMap[menu.icon]"/>
          {{ menu.name }}
        </a-menu-item>

        <!-- 处理子菜单 -->
        <a-sub-menu
            v-if="menu.children && menu.children.length > 0"
            :key="menu.id"
            :title="menu.name"
        >
          <template #icon>
            <component :is="iconMap[menu.icon]"/>
          </template>
          <template v-for="children in menu.children" :key="children.id">
            <a-menu-item
                :url="children.url"
                @click="onClickMenuItem(children)">
              <component :is="iconMap[children.icon]"/>
              {{ children.name }}
            </a-menu-item>
          </template>
        </a-sub-menu>
      </template>

    </a-menu>
  </a-spin>

</template>

<style scoped>
.system_logo {
  height: 64px;
  display: flex;
  justify-content: center;
  align-items: center;
  overflow: hidden;
  font-size: 15px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  position: relative;

  img {
    max-height: 40px;
    max-width: 80%;
    object-fit: contain;
    filter: brightness(1.2);
  }

  span {
    margin-top: 25px;
  }
}

.loading {
  width: 100%;
  height: 80%;
}

:deep(.arco-menu) {
  padding: 8px 0;
}

:deep(.arco-menu-item) {
  margin: 4px 8px;
  border-radius: 8px;
  transition: all 0.3s ease;
  font-weight: 500;
}

:deep(.arco-menu-item:hover) {
  background: linear-gradient(90deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
  transform: translateX(4px);
}

:deep(.arco-menu-item.arco-menu-selected) {
  background: linear-gradient(90deg, rgba(102, 126, 234, 0.15) 0%, rgba(118, 75, 162, 0.15) 100%);
  color: #667eea;
  font-weight: 600;
}

:deep(.arco-menu-item.arco-menu-selected::before) {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 3px;
  height: 60%;
  background: linear-gradient(180deg, #667eea 0%, #764ba2 100%);
  border-radius: 0 2px 2px 0;
}

:deep(.arco-menu-sub) {
  margin: 4px 8px;
}

:deep(.arco-menu-inline-header) {
  border-radius: 8px;
  transition: all 0.3s ease;
  font-weight: 500;
}

:deep(.arco-menu-inline-header:hover) {
  background: rgba(102, 126, 234, 0.08);
}

:deep(.arco-menu-icon) {
  margin-right: 12px;
}
</style>