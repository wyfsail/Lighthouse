<script setup>
import { onMounted, ref } from 'vue';
import { Chart } from '@antv/g2';
let chart;
const globalFontSize = 18;
const container = ref(null);

onMounted(() => {
  chart = renderBarChart(container.value);
});

function renderBarChart(container) {
  const chart = new Chart({
    container,
    theme: 'custom',
    autoFit: true,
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
    title:"霸凌问题显示"
  })

  chart
      .interval()
      .data(data)
      .transform({ type: 'stackY' })
      .encode('y', 'percent')
      .encode('color', 'item')
      .legend('color', {
        color: "#ffffff",
        position: 'left',
        layout: { justifyContent: 'center' }
      })
      .label({
        position: 'outside',
        fontColor:"#ffffff",
        text: (data) => `${data.item}: ${data.percent * 100}%`,
      })
      .tooltip((data) => ({
        name: data.item,
        value: `${data.percent * 100}%`,
        style: {
          fontSize: 20,
          fill: '#ffffff',
        },
      }));

  chart
      .text()
      .style('text', '主机')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dy', -25)
      .style('fill', '#ffffff')
      .style('textAlign', 'center');

  chart
      .text()
      .style('text', '200')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dx', -25)
      .style('dy', 25)
      .style('fill', '#ffffff')
      .style('textAlign', 'center');

  chart
      .text()
      .style('text', '台')
      // Relative position
      .style('x', '50%')
      .style('y', '50%')
      .style('dx', 35)
      .style('dy', 25)
      .style('fill', '#ffffff')
      .style('textAlign', 'center');
  chart.render();

  return chart;
}

</script>

<template>
  <div ref="container" class="item"></div>
</template>

<style scoped>
div{
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>