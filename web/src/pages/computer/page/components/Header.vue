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
  coll: {
    type: Function
  },
  collapsed: {
    type: Boolean,
    required: true
  },
  onClickButton: Function
})

import {ref} from 'vue'
import {isLoginApi} from '@/api/auth.js'
import {handleLogout} from "@/utils/auth.js";
import {router} from "@/router/index.js";

const store = useDataStore();
// 是否登录
const isLogin = ref(false);

isLoginApi().then((res) => {
  isLogin.value = res.data;
})

</script>

<template>
  <a-button shape="round" @click="props.coll" class="collapse-btn">
    <IconCaretRight v-if="props.collapsed"/>
    <IconCaretLeft v-else/>
  </a-button>

  <a-space size="large" class="tx">
    <a-button type="text" class="e-button" @click="router.push('/')">
      <IconHome :size="25"/>
      首页
    </a-button>
    <a-avatar :size="40" shape="square" :image-url="store.user.avatar"></a-avatar>
    <a-dropdown>
      <span>{{ store.user.nickName == null ? store.user.userName : store.user.nickName }}</span>
      <template #content>
        <a-doption @click="handleLogout()">退出登录</a-doption>
      </template>
    </a-dropdown>
  </a-space>
</template>

<style scoped lang="scss">
.collapse-btn {
  margin-left: 10px;
}

span {
  &:hover {
    cursor: pointer;
  }
}

.e-button {
  color: rgb(var(--color-fill-2));

  &:hover {
    background-color: rgb(var(--primary-1));
    color: rgb(var(--primary-7));
  }
}
</style>