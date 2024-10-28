<script setup>
import { ref } from 'vue'
import {isLoginApi} from '@/api/auth.js'
import {handleLogout} from "@/utils/auth.js";

// 是否登录
const isLogin = ref(false);

isLoginApi().then((res)=>{
  console.log('/isLogin 返回数据：', res);
  isLogin.value = res.data;
})

</script>

<template>
    <h2>应用端（前后端分离版-Vue3） </h2>
    <p>当前是否登录：<b>{{isLogin}}</b></p>
    <p>
      <button @click="handleLogout()">注销</button>
    </p>
</template>

<style scoped>

</style>
