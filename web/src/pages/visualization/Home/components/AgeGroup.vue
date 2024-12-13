<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {ageGroupAPI} from "@/api/visualization/home.js";

let chart;
const container = ref(null);

const data=ref([]);
onMounted(() => {
  ageGroupAPI().then(res => {
    data.value = res.data;
  }).then(() => {
    chart = renderBarChart(container.value);
  })
});

function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title: "年龄数据",
  });

  // 将 total_count 和 bullied_count 转换为堆叠数据格式
  const transformedData = data.value.flatMap(item => {
    const totalCount = item.total_count;
    const bulliedCount = item.bullied_count;
    return [
      { 年龄: item.age, type: '总人数', 人数: totalCount},
      { 年龄: item.age, type: '受霸凌人数', 人数: bulliedCount}
    ];
  });

  chart
      .line()
      .data(transformedData)
      .encode('x', '年龄')
      .encode('y', '人数')
      .encode('color', 'type')
      .encode('shape', 'smooth')
      .animate('enter', { type: 'pathIn', duration: 3000 })

  chart
      .point()
      .data(transformedData)
      .encode('x', '年龄')
      .encode('y', '人数')
      .encode('color', 'type')
      .encode('shape', 'circle')  // 设置数据点为圆形
      .encode('size', 3)  // 点的大小
      .encode('shape', 'point')
      .tooltip(false);


  // 渲染可视化
  chart.render();

  return chart;
}

// 更新条形图的数据
function updateBarChart(chart) {
  chart.render();
}
</script>

<template>
  <div class="item-center" ref="container"></div>
</template>

<style scoped lang="scss">
div {
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>

