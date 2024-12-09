<template>
  <t-menu theme="light" default-value="/" :collapsed="collapsed" @change="changeHandler">
    <t-menu-item :value="item.url" v-for="(item,index) in sysStore.menus" :key="index">
      <template #icon>
        <t-icon :name="item.icon"/>
      </template>
      {{ item.name }}
    </t-menu-item>
    <template #operations>
      <t-button class="t-demo-collapse-btn" variant="text" shape="square" @click="changeCollapsed">
        <template #icon>
          <t-icon name="view-list"/>
        </template>
      </t-button>
    </template>
  </t-menu>
</template>

<script setup>
import {ref} from 'vue';
import {useSysStore} from "@/store/index.js";
import {router} from "@/router/index.js";

const sysStore = useSysStore();
const collapsed = ref(false);
const iconUrl = ref('https://oteam-tdesign-1258344706.cos.ap-guangzhou.myqcloud.com/site/logo%402x.png');

const changeCollapsed = () => {
  collapsed.value = !collapsed.value;
  iconUrl.value = collapsed.value
      ? 'https://oteam-tdesign-1258344706.cos.ap-guangzhou.myqcloud.com/site/logo%402x.png'
      : 'https://tdesign.gtimg.com/site/baseLogo-light.png';
};

const changeHandler = (active) => {
  router.push(active)
};
</script>
