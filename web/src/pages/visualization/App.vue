<script setup>

import {router} from "@/router/index.js";
import {onMounted, onUnmounted, ref} from "vue";

const toPath=(data)=>{
  router.push(data)
}
const nowTime = ref('')
const complement = (value)=> {
  return value < 10 ? `0${value}` : value.toString()
}
const formateDate = () => {
  const time = new Date()
  const year = time.getFullYear()
  const month = complement(time.getMonth() + 1)
  const day = complement(time.getDate())
  const hour = complement(time.getHours())
  const minute = complement(time.getMinutes())
  const second = complement(time.getSeconds())
  const week = '星期' + '日一二三四五六'.charAt(time.getDay());
  return `${year}年${month}月${day}日 ${week} ${hour}:${minute}:${second}`
}
let timer = 0
/**
 * 设置定时器
 */
onMounted(() => {
  timer = setInterval(() => {
    nowTime.value = formateDate()
  }, 1000)
})
/**
 * 取消定时器
 */
onUnmounted(() => {
  clearInterval(timer) //清除定时器
  timer = 0
})

// 定义需要执行的函数
const executeAfterAllResourcesLoaded = () => {
  console.log("Vue 应用中的所有资源已加载完成");
};

// 使用 window 的 load 事件
const handleLoad = () => {
  executeAfterAllResourcesLoaded();
};

// 在组件挂载时添加事件监听器
onMounted(() => {
  window.addEventListener('load', handleLoad);
});

// 在组件卸载前移除事件监听器
onUnmounted(() => {
  window.removeEventListener('load', handleLoad);
});
</script>

<template>
<div class="container visualization">
  <div class="header">
    <div class="left">
      <div class="time">{{nowTime}}</div>
    </div>
    <div class="center">
      <div class="title">
        <span>代号"灯塔"</span>
      </div>
    </div>
    <div class="right">
      <div class="btn home" @click="toPath('/visualization')">首页</div>
      <div class="btn page" @click="toPath('/visualization/page')">页面</div>
      <div class="btn back" @click="toPath('/')">返回</div>
    </div>
  </div>
  <RouterView></RouterView>
</div>
</template>

<style scoped lang="scss">
.container{
  width: 100vw;
  height: 100vh;
  background: url("@/assets/images/visualization/background/mainBackground.gif") no-repeat;
  background-size: 100% 100%;
  .header{
    height:60px;
    width: 100%;
    display: flex;
    align-items: center;
    .left{
      flex:1;
      .time{
        width: 250px;
        text-align: center;
        color:var( --color-white);
      }
    }
    .center{
      flex:2;
      background: url("@/assets/images/visualization/background/header.png") no-repeat;
      background-size: 100% 100%;
      .title{
        width: 100%;
        height:40px;
        line-height: 40px;
        color:var( --color-white);
        cursor: pointer;
        text-align: center;
        font-size: 25px;
      }
    }
    .right{
      flex:1;
      display: flex;
      justify-content: end;

      .btn{
        width: 100px;
        height:40px;
        margin: 0 5px;
        text-align: center;
        line-height: 40px;
        color:var( --color-white);
        cursor: pointer;
      }
      .back{
        background: url("@/assets/images/visualization/border/border4.png") no-repeat;
        background-size: 100% 100%;
      }
      .page{
        background: url("@/assets/images/visualization/border/border4.png") no-repeat;
        background-size: 100% 100%;
      }
      .home{
        background: url("@/assets/images/visualization/border/border4.png") no-repeat;
        background-size: 100% 100%;
      }
    }
    .info{
      width: 100px;
      height:40px;
    }
  }
}
</style>