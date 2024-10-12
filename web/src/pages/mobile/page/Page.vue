<script setup>
import Navbar from "@/pages/mobile/page/components/Navbar.vue";
import StatusBar from "@/pages/mobile/page/components/StatusBar.vue"
import HomeMenu from "@/components/mobile/menu/HomeMenu.vue";
</script>

<template>
  <StatusBar class="status-bar-wrapper">
  </StatusBar>
  <div class="content">
    <RouterView></RouterView>
  </div>
  <Navbar class="navbar-wrapper">
  </Navbar>
</template>

<style scoped>
.status-bar-wrapper{
  width: 100%;
  height: 50px;
  position: fixed;
  z-index: 401;
  background: var(--color-bg-1);
}
.content{
  position: absolute;
  top: 50px;
  bottom: 60px;
  width: 100%;
  height: calc(100vh + 110px);
  background: var(--color-fill-1);
  overflow-y: scroll;
  z-index: 1;
}
.navbar-wrapper{
  width: 100%;
  height: 40px;
  position: fixed;
  bottom: 0;
  z-index:400;
  background: var(--color-bg-1);
}
</style>