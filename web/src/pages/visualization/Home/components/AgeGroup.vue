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
    theme: 'custom',
    autoFit: true,
  });

  chart.title({
    size: 1,
    title:"按不同年龄段分组，观察霸凌发生率的变化趋势"
  })

  const data = [
    { 年龄段: '6~9', 霸凌人数: 95, 霸凌发生率: 1.09, 总人数: 177 },
    { 年龄段: '9~12', 霸凌人数: 95, 霸凌发生率: 0.85, 总人数: 219 },
    { 年龄段: '12~15', 霸凌人数: 32683, 霸凌发生率: 1.37, 总人数: 67119 },
    { 年龄段: '15~18', 霸凌人数: 46344, 霸凌发生率: 1.52, 总人数: 91794 },
    { 年龄段: '18~21', 霸凌人数: 758, 霸凌发生率: 0.58, 总人数: 1310 },

  ];

  chart
      .data(data)
      .encode('x', '年龄段')
      .encode('y', '霸凌人数')
      .scale('x', {
        range: [0, 1],
      })

  // 第一条折线（对应第一个 Y 轴）
  chart
      .line()
      .style({
        lineWidth: 2, // 设置折线宽度
        stroke: '#1890ff', // 设置折线颜色
      })
      .label({
        text: '霸凌人数',
        style: {
          dx: -10,
          dy: -12,
        },
      });


  chart
      .point()
      .style('fill', 'white')
      .tooltip(false);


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