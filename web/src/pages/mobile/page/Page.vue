<script setup>
import Navbar from "@/pages/mobile/page/components/Navbar.vue";
import StatusBar from "@/pages/mobile/page/components/StatusBar.vue"
</script>

<template>
  <StatusBar class="status-bar-wrapper"></StatusBar>
  <div class="content">
    <RouterView></RouterView>
  </div>
  <Navbar class="navbar-wrapper"></Navbar>
</template>

<style scoped>
.status-bar-wrapper{
  width: 100%;
  height: 50px;
  position: fixed;
}
.content{
  position: relative;
  top: 50px;
  bottom: 60px;
  width: 100%;
  height: calc(100vh - 110px);
}
.navbar-wrapper{
  width: 100%;
  height: 60px;
  position: fixed;
  bottom: 0;
}
</style>