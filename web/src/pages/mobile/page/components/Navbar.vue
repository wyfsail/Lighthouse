<script setup>
import {Icon} from "@/components/global/components"
import {shallowReactive, shallowRef} from "vue";
import {router} from "@/router/index.js";

const active=shallowRef("mobile-homepage")
/**
 * @description navbar列表
 */
const navBarList=shallowReactive([
  {
    label:"主页",
    path:"/m/page",
    type:"route",
    name:"mobile-homepage"
  },
  {
    label:"发布",
    path:"/m/page/insert",
    type:"route",
    name:"mobile-addRound"
  },
  {
    label:"消息",
    path:"/m/page/message",
    type:"route",
    name:"mobile-notice"
  },
  {
    label:"我的",
    path:"/m/page/me",
    type:"route",
    name:"mobile-contactRound"
  },
])
const handleMenuClick=(item)=>{
  active.value=item.name
  router.push(item.path)
}
</script>

<template>
  <div class="navbar">
    <div class="navbar-item" v-for="(item,index) in navBarList" :key="index" @click="handleMenuClick(item)">
      <div class="background" v-bind:class="active===item.name?'active':''">
        <Icon :name="item.name" class="icon" :width="25" :height="25"></Icon>
        <!--      <span>{{item.label}}</span>-->
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.navbar {
  display: flex;
  padding: 10px 10px 10px 10px;

  .navbar-item {
    width: calc((100% - 20px ) /4);
    height: 40px;
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    .background{
      border-radius: 10px;
      padding:5px 10px;
    }
    span{
      color: var(--color-text-1);
      margin-top: 3px;
    }
  }
  .active{
    background: rgb(var(--primary-6));
    color: rgb(var(--primary-1));
  }
}
</style>