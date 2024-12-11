<script setup>
import {ref} from "vue";
import LoginMobile from "@/views/LoginMobile.vue";
import SignMobile from "@/views/SignMobile.vue";

const handelQQLogin=()=>{
  window.location.href='/oauth/qq/render'
}
const handelGitHubLogin=()=>{
  window.location.href='/oauth/github/render'
}
const show=ref("login")
</script>

<template>
  <div class="login-mobile">
    <div class="logo">
      <img class="img" src="@/static/logo.svg" alt="logo">
    </div>
    <h4>TECGUI</h4>
    <h5>SSO认证中心</h5>
    <div class="login-form">
      <LoginMobile v-if="show==='login'"></LoginMobile>
      <SignMobile v-if="show==='sign'"></SignMobile>
  </div>
    <div class="link">
      <span>忘记密码？</span>
      <span v-if="show==='login'" @click="show='sign'">注册账号</span>
      <span v-if="show==='sign'" @click="show='login'">返回登录</span>
    </div>
    <div class="auth">
      <div class="auth-login"  @click="handelQQLogin">
        <img class="img" src="@/static/qq.png" alt="qq登录"/>
        <span class="tip-text">QQ登录</span>
      </div>
      <div class="auth-login"  @click="handelGitHubLogin">
        <img class="img" src="@/static/GitHub.svg" alt="github登录"/>
        <span class="tip-text">GitHub登录</span>
      </div>
    </div>
  </div>
</template>

<style scoped lang="less">
.login-mobile{
  background: url("@/static/mobile-bg.webp") no-repeat 100% 100%;
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  flex-direction: column;
  overflow: hidden;
  h4,h5{
    margin-block-start: 0;
    margin-block-end: 0;
    text-align: center;
  }
  h4{
    font-size: 18px;
  }
  h5{
    font-size: 16px;
  }
  .login-form{
    display: flex;
    justify-content: center;
  }
}

.auth{
  display: flex;
  justify-content: space-between;
  width: 80vw;
  margin: 10px 10vw;
}
.auth-login{
  width: 120px;
  display: flex;
  align-items: center;
  color: black;
  cursor: pointer;
  .img{
    width: 20px;
    height: 24px;
    margin-right: 10px;
  }
}
.link{
  margin: 10px 10vw;
  display: flex;
  justify-content: space-between;
  span{
    padding:0 5px;
  }
}
.logo{
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
  .img{
    width: 25vw;
  }
}
</style>