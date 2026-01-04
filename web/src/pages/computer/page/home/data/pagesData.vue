<script setup>
import {ref, onMounted, useTemplateRef} from "vue";
import {Chart} from '@antv/g2';

let chart;
const container = useTemplateRef("pc-home-common-echarts");

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    width: 180,
    height: 100,
  });

  // 准备数据
  const data = [
    {日期: '1', type: '访问人次', 数量: 70},
    {日期: '2', type: '访问人次', 数量: 39},
    {日期: '3', type: '访问人次', 数量: 69},
    {日期: '4', type: '访问人次', 数量: 42},
    {日期: '5', type: '访问人次', 数量: 55},
    {日期: '6', type: '访问人次', 数量: 67},
    {日期: '7', type: '访问人次', 数量: 45},
  ];

  // 声明可视化
  chart
      .interval()
      .data(data)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('size', 10)
      .style('fill', (datum, index) => {
        // 渐变绿色效果
        const gradient = ['#38ef7d', '#11998e', '#0d8a7d', '#38ef7d', '#11998e', '#0d8a7d', '#38ef7d'];
        return gradient[index] || '#11998e';
      })
      .style('radius', 4)
      .animate('enter', {type: 'scaleInY', duration: 1500}) //过渡动画
      .axis("x", false)   // 隐藏 x 轴
      .axis("y", false)   // 隐藏 y 轴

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

  </div>
</template>

<style scoped>
.chart {
  margin-top: 5px;
}

span {
  color: black;
}
</style>