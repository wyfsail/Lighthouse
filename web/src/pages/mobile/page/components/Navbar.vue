<script setup>
import {Icon} from "@/components/global/components"
import {shallowReactive, shallowRef} from "vue";

const active=shallowRef("mobile-home")
/**
 * @description navbar列表
 */
const navBarList=shallowReactive([
  {
    label:"主页",
    path:"/m/page/home",
    type:"route",
    name:"mobile-home"
  },
  {
    label:"求助",
    path:"/m/page/insert",
    type:"route",
    name:"mobile-insert"
  },
  {
    label:"消息",
    path:"/m/page/message",
    type:"route",
    name:"mobile-message"
  },
  {
    label:"我的",
    path:"/m/page/insert",
    type:"route",
    name:"mobile-me"
  },
])
</script>

<template>
  <div class="navbar">
    <div class="navbar-item" v-for="(item,index) in navBarList" :key="index" v-bind:class="active===item.name?'active':''" @click="active=item.name">
      <Icon :name="item.name" class="icon" color="#57A9FB" width="30" height="30"></Icon>
      <span>{{item.label}}</span>
    </div>
  </div>
</template>

<style scoped lang="scss">
.navbar {
  display: flex;
  padding-bottom: 10px;

  .navbar-item {
    width: 25%;
    height: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    margin:0 15px 0 15px;
    border-radius: 10px;
    color: #5AAAFB;
    span{
      color: var(--color-text-1);
    }
  }
  .active{
    background: var(--color-primary-light-1);
  }
}
</style>