<script setup>
import { onMounted, ref } from 'vue';
import { Chart } from '@antv/g2';

let chart;
const container = ref(null);

onMounted(() => {
  chart = renderBarChart(container.value);
});

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit:true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title:"性别在霸凌上的表现"
  })

  const data = [
    { 性别: '男',  霸凌总数: 75730 },
    { 性别: '女',  霸凌总数: 84889 },
  ];

  chart
      .interval()
      .data(data)
      .coordinate({ transform: [{ type: 'transpose' }] })
      .encode('x', '性别')
      .encode('y', '霸凌总数')
      .encode('color', '性别')
      .legend('color', { position: 'right', layout: { justifyContent: 'center' } })
      .animate('enter', { type: 'scaleInY', duration: 1000 }) //添加过渡动画
      .label({
        position: 'outside',
        text: (data) => `${data.性别}: ${data.霸凌总数}`,
      })
      .tooltip((data) => ({
        name: data.性别,
        value: `${data.霸凌总数}`,
      }));


  chart.render();

  return chart;
}

</script>

<template>
    <div class="item-center" ref="container"></div>
</template>

<style scoped>
div{
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>