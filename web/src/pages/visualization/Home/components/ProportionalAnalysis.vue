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

  const data = [
    { item: '事例一', count: 40, percent: 0.4 },
    { item: '事例二', count: 21, percent: 0.21 },
    { item: '事例三', count: 17, percent: 0.17 },
    { item: '事例四', count: 13, percent: 0.13 },
    { item: '事例五', count: 9, percent: 0.09 },
  ];

  chart.coordinate({ type: 'theta', outerRadius: 0.8, innerRadius: 0.5 });

  chart.title({
    size:1,
    title:"比例分析"
  })

  chart
      .interval()
      .data(data)
      .transform({ type: 'stackY' })
      .encode('y', 'percent')
      .encode('color', 'item')
      .legend('color', { position: 'bottom', layout: { justifyContent: 'center' } })
      .label({
        position: 'outside',
        text: (data) => `${data.item}: ${data.percent * 100}%`,
      })
      .legend('color', {
        color: "#ffffff",
        position: 'right',
        layout: { justifyContent: 'center' }
      })
      .tooltip((data) => ({
        name: data.item,
        value: `${data.percent * 100}%`,
      }));

  chart
      .text()
      .style('text', '主机')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dy', -25)
      .style('fontSize', 20)
      .style('textAlign', 'center');

  chart
      .text()
      .style('text', '200')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dx', -25)
      .style('dy', 25)
      .style('fontSize', 10)
      .style('textAlign', 'center');

  chart
      .text()
      .style('text', '台')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dx', 35)
      .style('dy', 25)
      .style('fontSize', 20)
      .style("fontColor", "#ffffff")
      .style('textAlign', 'center');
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