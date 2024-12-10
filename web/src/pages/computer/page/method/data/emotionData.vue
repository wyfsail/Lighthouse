<script setup>
import {ref} from "vue";
// 接收父组件传递的 props 数据

const props = defineProps({
  emotionData: {
    type: Object,
    default: () => ({
      desc: "无",
      result: "无",
      type: "无",
    })
  }
});

const check = ref(false)
const handleClick = () => {
  check.value = true;
};
</script>

<template>

  <div class="chart">
    <div>
      情感分析结果：{{props.emotionData.result}}
    </div>
    <div>
      文章类型:{{props.emotionData.type}}
    </div>
    <div>
      <a-button class="check" type="primary" @click="handleClick">
        查看分析
      </a-button>

    </div>
  </div>
  <a-modal v-model:visible="check">
    <template #title>
      分析内容
    </template>
    <div>
      {{props.emotionData.desc}}
    </div>
  </a-modal>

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