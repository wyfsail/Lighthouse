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

  const data = [
    { name: '受校外和网络', 指标名称: '受校外和网络', 数量: 19790 },
    { name: '受校内和网络', 指标名称: '受校内和网络', 数量: 16136 },
    { name: '受校内和校外', 指标名称: '受校内和校外', 数量: 11032 },
    { name: '受三种霸凌', 指标名称: '受三种霸凌', 数量: 18073 },
  ];

  chart.title({
    size:1,
    title:"同时受不同霸凌类型比例分析"
  })
  chart
      .interval()
      .data(data)
      .encode('x', '指标名称')
      .encode('y', '数量')
      .encode('color', 'name')
      .transform({ type: 'dodgeX' })
      .interaction('elementHighlight', { background: true })
      //添加过渡动画
      .animate('enter', { type: 'scaleInY', duration: 1000 });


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