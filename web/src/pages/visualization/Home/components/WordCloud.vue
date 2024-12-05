<script setup>
import { onMounted, ref } from 'vue';
import { Chart } from '@antv/g2';

let chart;
const container = ref(null);

onMounted(() => {
  chart = renderBarChart(container.value);
});

function onClick() {
  updateBarChart(chart);
}

const data=[
  { 体重状态: '正常',  被攻击记录数: 11731 },
  { 体重状态: '过重',  被攻击记录数: 2712 },
  { 体重状态: '过轻',  被攻击记录数: 159 },
]

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title:"不同身体类型受霸凌情况"
  })

  chart
      .interval()
      .data(data)
      .encode('x', '体重状态')
      .encode('y', '被攻击记录数')
      .encode('color', '体重状态')
      .legend('color', { position: 'right', layout: { justifyContent: 'center' } })
      .animate('enter', { type: 'scaleInY', duration: 1000 }) //添加过渡动画
      .tooltip((data) => ({
        name: '数量',
        value: `${data.被攻击记录数}`,
      }));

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
    <div class="item" ref="container"></div>
</template>

<style scoped>
div{
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>

