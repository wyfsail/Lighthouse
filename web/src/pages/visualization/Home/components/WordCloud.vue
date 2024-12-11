<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {wordCloudAPI} from "@/api/visualization/home.js";
import WordCloudBackground from "@/assets/images/visualization/wordCloud.png"

let chart;
const data = ref([])
const container = ref(null);

onMounted(() => {
  wordCloudAPI().then(res => {
    let _data = []
    for (let i = 0; i < res.data.length; i++) {
      _data[i] = {
        value: res.data[i].value,
        name: res.data[i].label,
        text: res.data[i].label,
      }
    }
    data.value = _data
  }).then(() => {
    chart = renderBarChart(container.value);
    setInterval(()=>{
      updateBarChart(chart)
    },5000)
  })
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

  chart
      .wordCloud()
      .data(data.value)
      .layout({
        spiral: 'rectangular',
        fontSize: [12,30],
        imageMask: WordCloudBackground,
      })
      .encode('color', 'text')
      .legend(false);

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
  <div class="item-center" style="height: 43vh" ref="container"></div>
</template>

<style scoped>
div {
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>

