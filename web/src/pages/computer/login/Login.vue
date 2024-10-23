<template>
  <h5>
    {{message}}
  </h5>
</template>

<script setup>
import {onMounted, ref} from "vue";
import {getParam} from '@/utils/method';
import {router} from '@/router';
import {doLoginByTicket, goSsoAuthUrl, isLoginApi} from "@/api/auth.js";

// 获取参数
const back = getParam('back') || router.currentRoute.value.query.back;
const ticket = getParam('ticket') || router.currentRoute.value.query.ticket;

console.log('获取 back 参数：', back)
console.log('获取 ticket 参数：', ticket)

const message=ref("")
// 页面加载后触发
onMounted(() => {
  isLoginApi().then(res=>{
    if(res.data){
      router.push("/")
    }else{
      if(ticket) {
        handleLoginByTicket(ticket);
      } else {
        handleToSsoAuthUrl();
      }
    }
  })
})

// 重定向至认证中心
function handleToSsoAuthUrl() {
  goSsoAuthUrl().then((res)=>{
    console.log('/sso/getSsoAuthUrl 返回数据', res);
    console.log(res.data)
    location.href = res.data;
  })
}

// 根据ticket值登录
function handleLoginByTicket(ticket) {
  doLoginByTicket(ticket).then((res)=> {
    console.log('/sso/doLoginByTicket 返回数据', res);
    if(res.code === 200) {
      localStorage.setItem('cn-tecgui', res.data);
      location.href = decodeURIComponent(back);
    } else {
      message.value=res.msg
      console.log(res.msg);
    }
  })
}

</script>

<style scoped>

</style>
