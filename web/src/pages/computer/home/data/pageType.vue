<script setup>
import {ref,onMounted,useTemplateRef} from "vue";
import {Chart} from '@antv/g2';

let chart;
const container = useTemplateRef("pc-home-common-echarts");
// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
  });

  // 准备数据
  const data = [
    { name: '文本类', 星期: '周一', 数量: 18 },
    { name: '文本类', 星期: '周二', 数量: 28 },
    { name: '文本类', 星期: '周三', 数量: 39 },
    { name: '文本类', 星期: '周四', 数量: 41 },
    { name: '文本类', 星期: '周五', 数量: 47 },
    { name: '文本类', 星期: '周六', 数量: 20 },
    { name: '文本类', 星期: '周日', 数量: 24 },
    { name: '图文类', 星期: '周一', 数量: 35 },
    { name: '图文类', 星期: '周二', 数量: 12 },
    { name: '图文类', 星期: '周三', 数量: 23 },
    { name: '图文类', 星期: '周四', 数量: 34 },
    { name: '图文类', 星期: '周五', 数量: 29 },
    { name: '图文类', 星期: '周六', 数量: 32 },
    { name: '图文类', 星期: '周日', 数量: 35 },
  ];

  // 声明可视化
  chart
      .interval()
      .data(data)
      .encode('x', '星期')
      .encode('y', '数量')
      .encode('color', 'name')
      .transform({ type: 'dodgeX' , duration: 1000 })
      .interaction('elementHighlight', { background: true });


  // 渲染可视化
  chart.render();

  return chart;
}

onMounted(() => {
  chart = renderBarChart(container.value);
});
</script>

<template>
  <div ref="pc-home-common-echarts" class="chart">
    <span>内容发布比例</span>

  </div>
</template>

<style scoped>
.chart {
  width: 1000px;
  height: 300px;
}
span{
  color: black;
}
</style>