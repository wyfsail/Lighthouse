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
}
  from '@arco-design/web-vue/es/icon';

import {defineModel, defineProps, onMounted, ref, reactive} from "vue";
import {userMenuList} from "@/api/system.js";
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
};

</script>

<template>

  <div class="system_logo">
    <!--      <img src="@/assets/images/logo.png" alt="logo">-->
    <img src="@/assets/images/computer/logo/logo1.png">
    <span>管理分析平台</span>
  </div>


  <a-spin :loading="loading" :size="28" class="loading">

    <a-menu
        :defaultOpenKeys="['1']"
        :defaultSelectedKeys="['0_3']"
        :style="{ width: '100%' }"
    >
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
  overflow: hidden;
  font-size: 16px;

  img {
    margin-left: 15px;
  }

  span {
    margin-top: 25px;
  }
}

.loading {
  width: 100%;
  height: 80%;
}
</style>