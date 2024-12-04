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
    { item: '感到孤独', count: 21, percent: 0.21 },
    { item: '体重过重', count: 17, percent: 0.17 },
    { item: '身体攻击', count: 17, percent: 0.17 },
    { item: '身体对抗', count: 17, percent: 0.17 },
    { item: '缺课或旷课', count: 9, percent: 0.09 },
    { item: '肥胖', count: 40, percent: 0.4 },
    { item: '体重过轻', count: 9, percent: 0.09 },
  ];

  chart.coordinate({ type: 'theta', outerRadius: 0.8, innerRadius: 0.5 });

  chart.title({
    size: 1,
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
        position: 'right',
        layout: { justifyContent: 'center' }
      })
      .animate('enter', { type: 'waveIn', duration: 1000 }) //添加过渡动画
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