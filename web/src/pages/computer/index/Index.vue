<script setup>
import Menu from "./components/Header.vue"
import Footer from "./components/Footer.vue"
import Home from "./components/Home.vue"
import Description from "./components/Description.vue";
</script>

<template>
<Menu></Menu>
  <div class="content">
    <Home></Home>
    <Description></Description>
  </div>
  <Footer></Footer>
</template>

<style scoped>
.content{
  position: relative;
  top: 60px;
  min-height: 100vh;
  background-image: linear-gradient(to top, #f3e7e9 0%, #e3eeff 99%, #e3eeff 100%);
}
</style>