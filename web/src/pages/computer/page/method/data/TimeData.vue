<script setup>
import {ref, onMounted, useTemplateRef,watch} from "vue";
import {Chart} from '@antv/g2';

// 接收父组件传递的 props 数据
const props = defineProps({
  TimeData: {
    type: Array,
    default:()=>({
      min: 0,
      avg: 0,
      max: 0
    })
  }
});

let chart;
const container = useTemplateRef("pc-home-common-echarts");

// 监听 props.TimeData 的变化，动态更新图表数据
watch(() => props.TimeData, (newData) => {
  if (chart) {
    chart.changeData(transformData(newData));  // 更新图表数据
  }
}, { immediate: true });

// 将 props.TimeData 转换为图表需要的格式
function transformData(data) {
  return [
    { item: '最小值', 数量: data.min, 占比: (data.min / (data.min + data.avg + data.max)) },
    { item: '平均值', 数量: data.avg, 占比: (data.avg / (data.min + data.avg + data.max))},
    { item: '最大值', 数量: data.max, 占比: (data.max / (data.min + data.avg + data.max)) }
  ];
}

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    height: 150,  // 设置图表的高度
    width: 200,  // 设置图表的宽度
  });

  chart.coordinate({type: 'theta', outerRadius: 0.8, innerRadius: 0.4})

  // 声明可视化
  chart
      .interval() // 创建一个 Interval 标记
      .data(transformData(props.TimeData)) // 绑定数据
      .transform({type: 'stackY'})
      .encode('y', '数量') // 编码 y 通道
      .encode('color', 'item') // 指定 key
      .legend('color', {position: 'right', layout: {justifyContent: 'center'}})
      .animate('enter', {type: 'waveIn', duration: 1000})

  // 渲染可视化
  chart.render();

  return chart;
}

onMounted(() => {
  chart = renderBarChart(container.value);
});
</script>

<template>
  <div ref="pc-home-common-echarts" class="chart">
  </div>
</template>

<style scoped>
.chart {
  margin-top: -10px;
}

span {
  color: black;
}
</style>