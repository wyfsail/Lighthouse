<script setup>
import {ref, onMounted, useTemplateRef, watch} from "vue";
import { Icon } from '@arco-design/web-vue';

// 接收父组件传递的 props 数据
const props = defineProps({
  TimeData: {
    type: Object,
    default: () => ({
      min: 0,
      avg: 0,
      max: 0
    })
  }
});

// 转换秒数为 "时:分:秒" 格式
function formatTime(ms) {
  // 如果没有传入值（undefined 或 null），则设置默认值为 0
  if (ms == null) {
    ms = 0;
  }
  //将毫秒转换为秒
  const seconds = Math.floor(ms / 1000);

  const hours = Math.floor(seconds / 3600); // 获取小时
  const minutes = Math.floor((seconds % 3600) / 60); // 获取分钟
  const sec = seconds % 60; // 获取秒数

  // 动态拼接时间，只有大于零的部分才显示
  let timeString = '';

  if (hours > 0) {
    timeString += `${hours}时`; // 显示小时
  }
  if (minutes > 0 || hours > 0) { // 如果有小时或分钟不为零
    timeString += `${minutes}分`; // 显示分钟
  }

  // 始终显示秒
  timeString += sec + '秒';

  return timeString;
}

</script>

<template>
  <div class="chart">
    <div class="time min">
      <span>最小时长</span>
      <div><icon-history class="icon"/></div>
      <div>{{ formatTime(TimeData.min) }}</div>
    </div>
    <div class="time max">
      <span>最大时长</span>
      <div><icon-history class="icon"/></div>
      <div>{{ formatTime(TimeData.max) }}</div>
    </div>
    <div class="time avg">
      <span>平均时长</span>
      <div><icon-history class="icon"/></div>
      <div>{{ formatTime(TimeData.avg) }}</div>
    </div>
  </div>
</template>

<style scoped>
.chart {
  margin-top: 10px;
  display: flex;
  flex-direction: row; /* 设置为 row，使子元素水平排列 */
  align-items: flex-start; /* 向左对齐 */

  div {
    margin-top: 10px;
  }
  .time{
    height: 100px;
    width: 100px;
    margin: 2px;
  }
  .icon{
    width: 30px;
    height: 30px;
  }
  .min{

  }
  .max{

  }
  .avg{

  }
}



</style>