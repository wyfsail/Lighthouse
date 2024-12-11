<template>
  <div class="login-wrapper">
    <LoginHeader />
    <div class="login-container">
      <div class="title-container">
        <h1 class="title margin-no">登录到</h1>
        <h1 class="title">TECGUI SSO</h1>
        <div class="sub-title">
          <p class="tip">{{ type === 'register' ? "已有账号?":"没有账号吗?" }}</p>
          <p class="tip" @click="switchType(type === 'register' ? 'login' : 'register')">
            {{ type === 'register' ?  "登录到已有账号":"注册新账号" }}
          </p>
        </div>
      </div>

      <login v-if="type === 'login'" />
      <register v-else @register-success="switchType('login')" />
    </div>

    <footer class="copyright">Copyright @ 2023-2024 TECGUI. All Rights Reserved</footer>
  </div>
</template>

<script setup>
import {onMounted, ref} from 'vue';
import LoginHeader from "./Header.vue"
import Login from "./Login.vue";
import register from "./Sign.vue";

const mobile=ref(false)

const type = ref('login');
const switchType = (val => {
  type.value = val;
})
</script>