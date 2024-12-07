<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";

const itemList=ref([
  {
    name:"心理自测",
    icon:"mobile-selftest",
    color:"",
    url:""
  },
  {
    name:"预设测试",
    icon:"mobile-systest",
    color:"",
    url:""
  },
  {
    name:"调查问卷",
    icon:"mobile-questions",
    color:"",
    url:"/m/page/survey"
  },
  {
    name:"模拟交流",
    icon:"mobile-chat",
    color:"",
    url:"/m/page/vr"
  },
])

const handleToPath=(data)=>{
  router.push(data)
}
</script>

<template>
<div class="app-container">
  <div class="item-list">
    <div class="item" v-for="(item,index) in itemList" :key="index" @click="handleToPath(item.url)">
      <Icon :size="40" :name="item.icon"></Icon>
      <span>{{item.name}}</span>
    </div>
  </div>
</div>
</template>

<style scoped lang="scss">
.app-container {
  margin:20px 10px;
  width: calc(100% - 20px);
  border-radius: 10px;
  background:var(--color-bg-1);
  .item-list{
    padding:5px;
    display: flex;
    flex-wrap: wrap;
    .item{
      width:calc((100vw - 35px)/2);
      height: 80px;
      text-align: center;
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      color:rgb(var(--arcoblue-6));
      span{
        margin: 10px;
        color:var(--color-neutral-10);
      }
    }
  }
}
</style>