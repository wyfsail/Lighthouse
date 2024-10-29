<script setup>

import {IconCaretLeft, IconCaretRight} from "@arco-design/web-vue/es/icon";
const props = defineProps({
  coll:{
    type:Function
  },
  collapsed:{
    type:Boolean,
    required:true
  }
})
</script>

<template>
  <a-button shape="round" @click="props.coll"  class="collapsee-btn">
    <IconCaretRight v-if="props.collapsed" />
    <IconCaretLeft v-else />
  </a-button>

  <a-space size="large" class="tx">
    <a-dropdown @select="handleSelect">
      <a-avatar :size="45" shape="square">arco</a-avatar>
      <template #content>
        <a-doption>个人中心</a-doption>
        <a-doption>退出登录</a-doption>
      </template>
    </a-dropdown>
  </a-space>
</template>

<style scoped>
.collapsee-btn{
  margin-left: 10px;
}
</style>