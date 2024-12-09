<script setup>
import Menu from './components/Menu.vue'
import {router} from "@/router/index.js";
import HomeMenu from "@/components/mobile/menu/HomeMenu.vue";
import {shallowReactive} from "vue";

const status = shallowReactive({
  menu: true,
  active: false
})
</script>

<template>
  <Menu v-model:active="status.active"></Menu>
  <HomeMenu direction="right" v-model:active="status.active" :menu="status.menu"></HomeMenu>
  <div class="content">
    <van-button class="start-btn" type="primary" size="small" round @click="router.push('/m/page')">开始使用
    </van-button>
  </div>
</template>

<style scoped lang="scss">
.content {
  margin-top: 50px;
  height: calc(100vh - 70px);
  width: calc(100vw - 20px);
  padding: 10px;
}

.start-btn {
  width: 30vw;
  position: absolute;
  bottom: 15vh;
  left: 35vw;
}
</style>