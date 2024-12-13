<!--
 * @Author: lin 3186513948@qq.com
 * @Date: 2024-09-03 23:54:28
 * @LastEditors: lin 3186513948@qq.com
 * @LastEditTime: 2024-11-11 14:27:40
 * @FilePath: \project\Web\src\App.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<template>
  <RouterView></RouterView>
</template>

<script setup>
import {onMounted} from 'vue';
import {isMobile} from "@/utils/device"
import {putKeyApi} from "@/api/key.js";
import {useDataStore} from "@/stores/index.js";
import {router} from "@/router/index.js";
import {Message} from "@arco-design/web-vue";
import {handleLogin} from "@/utils/auth.js";

const store = useDataStore()
/**
 * @description 加载页面时处理不同设备的路由
 */
onMounted(() => {
  putKeyApi(store)
  if (isMobile()) {
    if (!window.location.pathname.startsWith("/m"))
      window.location.pathname = window.location.pathname === '/' ? '/m' : '/m' + window.location.pathname
  } else {
    if (window.location.pathname.startsWith("/m"))
      window.location.pathname = window.location.pathname.replace("/m", "")
  }
})
</script>