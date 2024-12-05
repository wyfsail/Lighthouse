<script setup>
import { onMounted, ref } from 'vue';
import { Chart } from '@antv/g2';
const props=defineProps({
  height:{
    type:String
  },
  width:{
    type:String
  }
})
let chart;
const container = ref(null);

onMounted(() => {
  chart = renderBarChart(container.value);
});

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title:"压力等特征分析"
  })

  const data = [
    { 霸凌级别: '0~1', 指标名称: '压力级别', 数量: 36 },
    { 霸凌级别: '0~1', 指标名称: '头痛', 数量: 109 },
    { 霸凌级别: '0~1', 指标名称: '呼吸问题', 数量: 77 },

    { 霸凌级别: '1~2', 指标名称: '压力级别', 数量: 38 },
    { 霸凌级别: '1~2', 指标名称: '头痛', 数量: 405 },
    { 霸凌级别: '1~2', 指标名称: '呼吸问题', 数量: 533 },

    { 霸凌级别: '2~3', 指标名称: '压力级别', 数量: 165 },
    { 霸凌级别: '2~3', 指标名称: '头痛', 数量: 422 },
    { 霸凌级别: '2~3', 指标名称: '呼吸问题', 数量: 489 },

    { 霸凌级别: '3~4', 指标名称: '压力级别', 数量: 197 },
    { 霸凌级别: '3~4', 指标名称: '头痛', 数量: 494 },
    { 霸凌级别: '3~4', 指标名称: '呼吸问题', 数量: 586 },

    { 霸凌级别: '4~5', 指标名称: '压力级别', 数量: 660 },
    { 霸凌级别: '4~5', 指标名称: '头痛', 数量: 1329 },
    { 霸凌级别: '4~5', 指标名称: '呼吸问题', 数量: 1488 },

  ];


  chart
      .interval()
      .data(data)
      .encode('x', '霸凌级别')
      .encode('y', '数量')
      .encode('color', '指标名称')
      .transform({ type: 'dodgeX' })
      .interaction('elementHighlight', { background: true })
      .animate('enter', { type: 'scaleInY', duration: 1000 })
      .tooltip((data) => ({
        name: data.指标名称,
        value: `${data.数量}`,
      }));

  chart.render();

  return chart;
}

</script>

<template>
    <div class="item" ref="container"></div>
</template>

<style scoped>
div{
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>