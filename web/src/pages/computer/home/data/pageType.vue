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
    width: 1200,
    height: 320,
  });

  // 准备数据
  const data = [
    { 日期: '1', type: '访问人次', 数量: 70 },
    { 日期: '2', type: '访问人次', 数量: 39 },
    { 日期: '3', type: '访问人次', 数量: 69 },
    { 日期: '4', type: '访问人次', 数量: 42 },
    { 日期: '5', type: '访问人次', 数量: 55 },
    { 日期: '6', type: '访问人次', 数量: 67 },
    { 日期: '7', type: '访问人次', 数量: 45 },
    { 日期: '1', type: '内容发布量', 数量: 25 },
    { 日期: '2', type: '内容发布量', 数量: 67 },
    { 日期: '3', type: '内容发布量', 数量: 45 },
    { 日期: '4', type: '内容发布量', 数量: 64 },
    { 日期: '5', type: '内容发布量', 数量: 45 },
    { 日期: '6', type: '内容发布量', 数量: 82 },
    { 日期: '7', type: '内容发布量', 数量: 77 },
    { 日期: '1', type: '评论总量', 数量: 41 },
    { 日期: '2', type: '评论总量', 数量: 56 },
    { 日期: '3', type: '评论总量', 数量: 75 },
    { 日期: '4', type: '评论总量', 数量: 41 },
    { 日期: '5', type: '评论总量', 数量: 68 },
    { 日期: '6', type: '评论总量', 数量: 66 },
    { 日期: '7', type: '评论总量', 数量: 81 },
  ];

  // 声明可视化
  // 使用 line 和 point 组合绘制折线和点
  chart
      .line()
      .data(data)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('color', 'type')
      .encode('shape', 'smooth')
      .scale('x', { nice: true })
      .scale('y', { nice: true })
      .animate('enter', { type: 'pathIn', duration: 1500 })

  chart
      .point()  // 添加散点
      .data(data)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('color', 'type')
      .encode('shape', 'circle')  // 设置数据点为圆形
      .encode('size', 3)  // 点的大小
      .encode('shape', 'point')
      .tooltip(false);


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
    <span>内容数据</span>
  </div>
</template>

<style scoped>
.chart {
  width: 1200px;
  height: 320px;
}
span{
  color: black;
}
</style>