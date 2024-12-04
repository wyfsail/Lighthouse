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
    { item: '0次', count: 7400, percent: 0.4 },
    { item: '1次', count: 18196, percent: 0.21 },
    { item: '2次', count: 21502, percent: 0.17 },
    { item: '3次', count: 21258, percent: 0.13 },
    { item: '4次', count: 11619, percent: 0.19 },
  ];

  chart.coordinate({ type: 'theta', outerRadius: 0.8, innerRadius: 0.5 });

  chart.title({
    size:1,
    title:"受帮助和善意对霸凌发生的差异"
  })

  chart
      .interval()
      .data(data)
      .transform({ type: 'stackY' })
      .encode('y', 'percent')
      .encode('color', 'item')
      .legend('color', { position: 'right', layout: { justifyContent: 'center' } })
      .animate('enter', { type: 'waveIn', duration: 1000 })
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