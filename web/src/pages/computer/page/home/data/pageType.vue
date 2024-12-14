<script setup>
import { ref, onMounted } from "vue";
import { Chart } from '@antv/g2';
import { weeklyCommentsAPI } from "@/api/computer/home.js";

let chart;
const container = ref("null");
const data = ref([]);

// 从API获取数据并转换成适合的格式
onMounted(() => {
  weeklyCommentsAPI().then(res => {
    const rawData = res.data;
    data.value = mergeData(rawData);  // 合并数据
    console.log(data.value);
  }).then(() => {
    chart = renderBarChart(container.value);
  });
});

// 合并数据函数
function mergeData(rawData) {
  const { comments, pages, user } = rawData;
  const mergedData = [];

  comments.forEach((item, index) => {
    const date = item.label;
    mergedData.push(
        { 日期: date, type: '评论', 数量: comments[index].value },
        { 日期: date, type: '页面', 数量: pages[index].value },
        { 日期: date, type: '用户', 数量: user[index].value }
    );
  });

  // 按日期升序排序
  mergedData.sort((a, b) => new Date(a.日期) - new Date(b.日期));

  return mergedData;
}

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    width: 1300,
    height: 350,
  });

  chart.title({
    size: 1,
    title: "七日内数据列表",
    align: 'center', // 设置标题水平居中
  });

  // 转换数据
  const transformedData = data.value;

  // 声明可视化
  chart
      .line()
      .data(transformedData)
      .encode('x', '日期')
      .encode('y', '数量')
      .encode('color', 'type')
      .encode('shape', 'smooth')
      .scale('x', { nice: true })
      .scale('y', { nice: true })
      .animate('enter', { type: 'pathIn', duration: 1500 });

  chart
      .point()  // 添加散点
      .data(transformedData)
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
</script>

<template>
  <div ref="container" class="chart">
  </div>
</template>

<style scoped>
span {
  color: black;
}
</style>
