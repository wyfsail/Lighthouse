<script setup>
import {ref} from "vue"
import Menu from "./components/Header.vue"
import Footer from "./components/Footer.vue"
import Home from "./components/Home.vue"
import Icon from "@/components/global/Icon/index.vue"
import AIDialog from "@/pages/computer/index/components/AIDialog.vue";

const show=ref(false)
</script>

<template>
  <Menu></Menu>
  <div class="content">
    <Home></Home>
  </div>
  <div class="dialog-icon" v-if="!show">
    <Icon name="mobile-home-customer" @click="show=true"></Icon>
  </div>
  <div class="dialog" v-if="show">
    <div class="close">
      <Icon name="mobile-close" @click="show=false"></Icon>
    </div>
    <AIDialog></AIDialog>
  </div>
  <Footer></Footer>
</template>

<style scoped>
.content {
  position: relative;
  top: 60px;
  background-image: linear-gradient(to top, #f3e7e9 0%, #e3eeff 99%, #e3eeff 100%);
}
.dialog{
  .close{
    display: flex;
    justify-content: right;
    color:black;
    background-color: white;
    border-radius: 10px 10px 0 0;
  }
  border-radius: 10px;
  height: 400px;
  width: 500px;
  position: fixed;
  right: 50px;
  bottom:100px;
}
.dialog-icon{
  position: fixed;
  right: 50px;
  border-radius: 25px;
  bottom: 50px;
  height: 50px;
  width: 50px;
  background: #fff;
  display: flex;
  justify-content: center;
  align-items: center;
  border: 1px solid var(--color-fill-3) !important;
  box-shadow: 0 2px 12px #0000001a;
}
</style>