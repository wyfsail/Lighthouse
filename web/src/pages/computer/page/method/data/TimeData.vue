<script setup>
import {ref, onMounted, useTemplateRef, watch} from "vue";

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

  // 格式化为 "时:分:秒" 格式
  return `${hours}小时${minutes}分钟${sec}秒`;
}

</script>

<template>
  <div class="chart">
    <div>
      最小时长：{{ formatTime(TimeData.min) }}
    </div>
    <div>
      最大时长：{{ formatTime(TimeData.max) }}
    </div>
    <div>
      平均时长：{{ formatTime(TimeData.avg) }}
    </div>
  </div>
</template>

<style scoped>
.chart {
  margin-top: 10px;
  margin-left: 20px;
  display: flex;
  flex-direction: column; /* 垂直排列 */
  align-items: flex-start; /* 向左对齐 */

  div {
    margin-top: 10px;

  }
}

</style>