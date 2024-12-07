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
    {
      "value": 11.739204307083542,
      "text": "水是",
      "name": "泰利斯"
    },
    {
      "value": 9.23723855786,
      "text": "之源",
      "name": "泰利斯"
    },
    {
      "value": 11.3865516372,
      "text": "物质",
      "name": "安纳克西曼德"
    },
    {
      "value": 7.75434839431,
      "text": "万物",
      "name": "安纳克西曼德"
    },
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
    title:"词云"
  })

  chart
      .wordCloud()
      .data(data)
      .layout({
        spiral: 'rectangular',
        fontSize: [20, 50],
      })
      .encode('color', 'text');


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

