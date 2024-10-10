<script setup>
import {onMounted, useId, useTemplateRef} from 'vue';
import { Chart } from '@antv/g2';

let chart;
const id='charts-container-'+useId()
const container = useTemplateRef(id);

function onClick() {
  updateBarChart(chart);
}

const renderBarChart=(container)=> {
  const chart = new Chart({
    container,
  });
  const data = [
    { genre: 'Sports', sold: 275 },
    { genre: 'Strategy', sold: 115 },
    { genre: 'Action', sold: 120 },
    { genre: 'Shooter', sold: 350 },
    { genre: 'Other', sold: 150 },
  ];
  chart
      .interval() // 创建一个 Interval 标记
      .data(data) // 绑定数据
      .encode('x', 'genre') // 编码 x 通道
      .encode('y', 'sold') // 编码 y 通道
      .encode('key', 'genre') // 指定 key
      .animate('update', { duration: 300 }); // 指定更新动画的时间
  chart.render();
  return chart;
}

const updateBarChart=(chart)=> {
  const interval = chart.getNodesByType('interval')[0];
  const newData = interval.data().map((d) => ({
    ...d,
    sold: Math.random() * 400 + 100,
  }));
  interval.data(newData);
  chart.render();
}
/**
 * @description 渲染图表
 */
onMounted(() => {
  chart = renderBarChart(container.value);
});
</script>

<template>
  <div>
    <div :ref="id" :id="id"></div>
    <button @click="onClick">Update Data</button>
  </div>
</template>