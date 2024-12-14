<script setup>
import { onMounted, ref } from 'vue';
import { Chart } from '@antv/g2';
import { kindnessAPI } from "@/api/visualization/home.js";

let chart;
const container = ref(null);

const data = ref([]);
onMounted(() => {
  kindnessAPI().then(res => {
    data.value = res.data;
  }).then(() => {
    chart = renderBarChart(container.value);
  })
});

// 渲染堆叠条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title: "受帮助和善意对霸凌发生的差异比例"
  });

  // 将 total_count 和 bullied_count 转换为堆叠数据格式
  const transformedData = data.value.flatMap(item => {
    const totalCount = item.total_count;
    const bulliedCount = item.bullied_count;

    return [
      { 受帮助次数: item.kindnesshelp, type: '总人数', 人数: totalCount},
      { 受帮助次数: item.kindnesshelp, type: '受霸凌人数', 人数: bulliedCount}
    ];
  });

  chart
      .interval()
      .data(transformedData)  // 使用转换后的堆叠数据
      .encode('x', '受帮助次数')  // x 轴使用 kindnesshelp
      .encode('y', '人数')  // y 轴使用堆叠的 count
      .encode('color', 'type')  // 使用 type 来映射颜色
      .scale('x', { padding: 0.5 })
      .style('width', 20)
      .legend('color', {position: 'right', layout: {justifyContent: 'center'}})
      // .scale('color', {
      //   domain: ['总人数', '受霸凌人数'],
      //   range: ['#003C75','#AFD0F2'],  // 设置颜色
      // })
      .animate('enter', { type: 'scaleInY', duration: 2000 })  // 入口动画
      .tooltip((data) => ({
        name: `${data.type}`,
        value: `${data.人数}人`  // 显示总人数或受霸凌人数
      }));

  // 在柱形图渲染完成后再渲染折线图
  chart.on('afterrender', () => {
    chart
        .line()
        .data(transformedData)
        .encode('x', '受帮助次数')
        .encode('y', '人数')
        .encode('color', 'type')
        .scale('x', { padding: 0.5 })
        .animate('enter', { type: 'pathIn', duration: 2000 })  // 折线图加载动画
        .tooltip(false);

    chart.render();
  });

  chart.render();

  return chart;
}
</script>

<template>
  <div class="item" ref="container"></div>
</template>

<style scoped>
div {
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>
