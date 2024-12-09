<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';

let chart;
const container = ref(null);

onMounted(() => {
  chart = renderBarChart(container.value);
});

function onClick() {
  updateBarChart(chart);
}

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });
  const sex = [
    { city: 'A', sex: '男', value: 52 },
    { city: 'A', sex: '女', value: 48 },
    { city: 'B', sex: '男', value: 130 },
    { city: 'B', sex: '女', value: 70 },
  ];

  const keyframe = chart.timingKeyframe();

  keyframe
      .interval()
      .data(sex)
      .transform({ type: 'groupX', y: 'sum' })
      .encode('x', 'city')
      .encode('y', 'value')
      .encode('key', 'city');

  keyframe
      .interval()
      .data(sex)
      .transform({ type: 'dodgeX' })
      .encode('x', 'city')
      .encode('y', 'value')
      .encode('color', 'sex')
      .encode('groupKey', 'city');


  chart.title({
    size: 1,
    title: "数据分布图",
    style: {
      fill: '#ffffff' // 设置标题颜色为白色
    }
  });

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
  <div class="item-center" style="height: 33vh" ref="container"></div>
</template>

<style scoped>
div {
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>

