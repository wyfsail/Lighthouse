<!--
 * @Author: lin 3186513948@qq.com
 * @Date: 2024-10-30 18:42:38
 * @LastEditors: lin 3186513948@qq.com
 * @LastEditTime: 2024-11-11 14:26:06
 * @FilePath: \Web\src\pages\computer\prime\components\Header.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<script setup>
import {useDataStore} from "@/stores/index.js";
import {IconCaretLeft, IconCaretRight} from "@arco-design/web-vue/es/icon";
const props = defineProps({
  coll:{
    type:Function
  },
  collapsed:{
    type:Boolean,
    required:true
  },
  onClickButton:Function
})

import { ref } from 'vue'
import {isLoginApi} from '@/api/auth.js'
import {handleLogout} from "@/utils/auth.js";
import {router} from "@/router/index.js";

const store = useDataStore();
// 是否登录
const isLogin = ref(false);

isLoginApi().then((res)=>{
  isLogin.value = res.data;
})

const onClickButton = (key)=>{
  router.push('/visualization')
}
</script>

<template>
  <a-button shape="round" @click="props.coll"  class="collapse-btn">
    <IconCaretRight v-if="props.collapsed" />
    <IconCaretLeft v-else />
  </a-button>

  <a-button @click="onClickButton" key="visualization" class="visualization">数据可视化</a-button>

  <a-space size="large" class="tx">
    <a-dropdown @select="handleSelect">
      <a-avatar :size="45" shape="square" :image-url="store.user.avatar">arco</a-avatar>
      <template #content>
        <a-doption>个人中心</a-doption>
        <a-doption @click="handleLogout()">退出登录</a-doption>
      </template>
    </a-dropdown>
  </a-space>
</template>

<style scoped>
.collapse-btn{
  margin-left: 10px;
}
.visualization{
  display: flex;
  right: 65vh;
  height: 90%;
}
</style>