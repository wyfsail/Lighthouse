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
    {日期: '1', type: '访问人次', 数量: 47},
    {日期: '2', type: '访问人次', 数量: 76},
    {日期: '3', type: '访问人次', 数量: 55},
    {日期: '4', type: '访问人次', 数量: 71},
    {日期: '5', type: '访问人次', 数量: 66},
    {日期: '6', type: '访问人次', 数量: 83},
    {日期: '7', type: '访问人次', 数量: 60},
  ];

  // 声明可视化
  chart
      .line()
      .data(data)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('shape', 'smooth')
      .style('stroke', '#f5576c')
      .style('lineWidth', 3)
      .style('lineCap', 'round')
      .style('lineJoin', 'round')
      .animate('enter', {type: 'pathIn', duration: 1500})
      .axis("x", false)   // 隐藏 x 轴
      .axis("y", false)   // 隐藏 y 轴
  
  // 添加渐变区域
  chart
      .area()
      .data(data)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('shape', 'smooth')
      .style('fill', 'l(90) 0:#f5576c 1:rgba(245, 87, 108, 0.1)')
      .style('fillOpacity', 0.4)
      .animate('enter', {type: 'fadeIn', duration: 1500})
      .axis("x", false)
      .axis("y", false)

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