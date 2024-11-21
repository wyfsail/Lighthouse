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
    height: 120,  // 设置图表的高度
    width: 170,  // 设置图表的宽度
  });

  // 准备数据
  const data = [
    {item: '学生', 数量: 60, 占比: 0.6},
    {item: '老师', 数量: 16, 占比: 0.16},
    {item: '家长', 数量: 24, 占比: 0.24},
  ];

  chart.coordinate({type: 'theta', outerRadius: 0.8, innerRadius: 0.5})

  // 声明可视化
  chart
      .interval() // 创建一个 Interval 标记
      .data(data) // 绑定数据
      .transform({type: 'stackY'})
      .encode('y', '占比') // 编码 y 通道
      .encode('color', 'item') // 指定 key
      .legend('color', {position: 'right', layout: {justifyContent: 'center'}})
      .animate('enter', {type: 'waveIn', duration: 1000})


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
  margin-top: -10px;
  width: 180px;
}

span {
  color: black;
}
</style>