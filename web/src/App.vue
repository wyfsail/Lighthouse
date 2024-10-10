<template>
  <RouterView></RouterView>
</template>

<script setup>
import { onMounted } from 'vue';
import {isMobile} from "@/utils/device"
import {router} from "@/router/index.js";

/**
 * @description 加载页面时处理不同设备的路由
 */
onMounted(()=>{
    if(isMobile()){
      if(!window.location.pathname.startsWith("/m"))
        window.location.pathname=window.location.pathname==='/'?'/m':'/m'+window.location.pathname
    }else{
      if(window.location.pathname.startsWith("/m"))
        window.location.pathname=window.location.pathname.replace("/m","")
    }
})
</script>