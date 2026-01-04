<script setup>
import {ref, onMounted} from "vue";
import {Chart} from '@antv/g2';
import {distributionAPI} from "@/api/computer/home.js";

let chart;
const container = ref(null);

const data = ref([])
onMounted(() => {
  distributionAPI().then(res=>{
    data.value = res.data;
  }).then(()=>{
    chart = renderBarChart(container.value);
  })
});

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    height: 120,  // 设置图表的高度
    width: 170,  // 设置图表的宽度
  });

  chart.coordinate({ type: 'theta', outerRadius: 0.8, innerRadius: 0.5 });

  const transformedData = data.value.flatMap(item => {
    const name = item.name;
    // 将 value 转为数字类型
    const value = parseFloat(item.value);
    // 计算总和
    const totalValue = data.value.reduce((acc, curr) => acc + parseFloat(curr.value), 0);
    // 计算占比
    const percent = (value / totalValue) * 100;
    return {
      item: name,
      value:value,
      percent: percent.toFixed(2), // 保留两位小数
    };
  });

  // 声明可视化
  chart
      .interval()
      .data(transformedData) // 绑定数据
      .transform({ type: 'stackY' })
      .encode('y', 'value')
      .encode('color', 'item')
      .scale('color', { 
        range: ['#4facfe', '#00f2fe', '#43e97b']
      })
      .legend('color', { 
        position: 'right', 
        layout: { justifyContent: 'center' },
        itemMarker: 'circle'
      })
      .style('stroke', '#fff')
      .style('lineWidth', 2)
      .animate('enter', { type: 'waveIn', duration: 1000 })
      .tooltip((data) => ({
        name: `占比`,
        value: `${data.percent}%`  // 显示总人数或受霸凌人数
      }));

  // 渲染可视化
  chart.render();

  return chart;
}

</script>

<template>
  <div ref="container" class="chart">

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