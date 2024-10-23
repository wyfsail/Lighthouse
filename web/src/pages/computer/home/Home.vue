<script setup>
import { ref } from 'vue'
import {isLoginApi} from '@/api/auth.js'

// 单点登录地址
const loginUrl =  '/login?back=' + encodeURIComponent(location.href);
// 单点注销地址
const logoutUrl ='/api/sso/logout?cn-tecgui=' + localStorage.getItem("cn-tecgui") + '&back=' + location.href+"login";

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
      <router-link :to="loginUrl">登录</router-link>&nbsp;&nbsp;
      <a :href="logoutUrl">注销</a>
    </p>
    <p>
      <router-link to="system">后台管理系统</router-link>
    </p>
</template>

<style scoped>

</style>
