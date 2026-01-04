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
  margin-left: 16px;
  border: none;
  background: linear-gradient(135deg, #f5f7fa 0%, #e8ecf1 100%);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  
  &:hover {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
    transform: scale(1.05);
    box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
  }
}

span {
  font-weight: 500;
  color: #1d2129;
  transition: color 0.3s ease;
  
  &:hover {
    cursor: pointer;
    color: #667eea;
  }
}

.tx {
  margin-right: 24px;
}

.e-button {
  color: #4e5969;
  font-weight: 500;
  border-radius: 8px;
  padding: 8px 16px;
  transition: all 0.3s ease;

  &:hover {
    background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
    color: #667eea;
    transform: translateY(-2px);
  }
}

:deep(.arco-avatar) {
  border: 2px solid #f0f0f0;
  transition: all 0.3s ease;
  
  &:hover {
    border-color: #667eea;
    transform: scale(1.05);
    box-shadow: 0 4px 12px rgba(102, 126, 234, 0.2);
  }
}

:deep(.arco-dropdown) {
  cursor: pointer;
}
</style>