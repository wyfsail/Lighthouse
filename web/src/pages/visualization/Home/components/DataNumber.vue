<script setup>

import {onMounted, ref} from "vue";
import {dataNumberAPI, eventNumberAPI, logNumberAPI} from "@/api/visualization/home.js";

const total=ref(0)
const oldTotal=ref(0)
const totalLog=ref(0)
const oldLog=ref(0)
const eventTotal=ref(0)
const oldEvent=ref(0)
onMounted(()=>{
  dataNumberAPI().then((res)=>{
    total.value=res.data
  })
  eventNumberAPI().then((res)=>{
    eventTotal.value=res.data
  })
  logNumberAPI().then(res=>{
    totalLog.value=res.data
  })
  setInterval(()=>{
    oldTotal.value=total.value;
    total.value+=Math.round(Math.random() * (30 - 0) + 0)

    eventNumberAPI().then((res)=>{
      oldEvent.value=eventTotal.value
      eventTotal.value=res.data
    })

    logNumberAPI().then(res=>{
      oldLog.value=totalLog.value;
      totalLog.value=res.data
    })
  },3000)
})
</script>

<template>
  <div class="number" style="font-family: 'GoodfonT-NET-XS08',serif">
    <div class="number-item">
      <span>数据总量</span>
      <a-statistic :value="total" :start="true" style="color: #fff" :value-from="oldTotal" animation/>
    </div>
    <div class="number-item">
      <span>总日志数</span>
      <a-statistic :value="totalLog" :start="true" style="color: #fff" :value-from="oldLog" animation/>
    </div>
    <div class="number-item">
      <span>总事件数</span>
      <a-statistic :value="eventTotal" :start="true" style="color: #fff" :value-from="oldEvent" animation/>
    </div>
  </div>
</template>

<style scoped lang="scss">
.number {
  width: 100%;
  height: 100%;
  display: flex;
  padding: 10px 10px 20px 10px;
  justify-content: space-between;
  align-items: center;
  background: url("@/assets/images/visualization/border/border9.png") no-repeat;
  background-size: 100% 100%;
  .number-item {
    padding: 0 20px;
    text-align: center;
  }

  span {
    line-height: 40px;
    color: white;
    font-size: 20px;
  }
}

:deep(.arco-statistic-value) {
  color: white;
  font-size: 20px;
}
</style>