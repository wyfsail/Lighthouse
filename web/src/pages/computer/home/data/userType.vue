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
    height: 150,  // 设置图表的高度
    width: 180,  // 设置图表的宽度
  });

  // 准备数据
  const data = [
    {item: '学生', count: 40, percent: 0.4},
    {item: '老师', count: 31, percent: 0.31},
    {item: '家长', count: 29, percent: 0.29},
  ];

  chart.coordinate({type: 'theta'})

  // 声明可视化
  chart
      .interval() // 创建一个 Interval 标记
      .data(data) // 绑定数据
      .transform({type: 'stackY'})
      .encode('y', 'count') // 编码 y 通道
      .encode('color', 'item') // 指定 key
      .legend('color', {position: 'bottom', layout: {justifyContent: 'center'}})
      .animate('enter', {type: 'waveIn', duration: 1000})
      .label({position: 'outside', text: (data) => `${data.percent}`})
      .tooltip((data) => ({name: data.item, value: `${data.count}人`,}));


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
    <span>用户比例</span>

  </div>
</template>

<style scoped>
.chart {
  margin-top: 20px;
  width: 200px;
}

span {
  color: black;
}
</style>