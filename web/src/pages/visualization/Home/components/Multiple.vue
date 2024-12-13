<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {multipleAPI} from "@/api/visualization/home.js";

let chart;
const container = ref(null);

const data = ref([])
onMounted(() => {
  multipleAPI().then(res => {
    data.value = res.data;
  }).then(() => {
    chart = renderBarChart(container.value);
  })
});

// 渲染条形图
function renderBarChart(container) {
  const chart = new Chart({
    container,
    autoFit: true,
    theme: 'custom',
  });

  chart.title({
    size: 1,
    title: "同时受不同霸凌类型分析"
  })

  const transformedData = data.value.flatMap(item => {
    const total_count = item.total_count;
    const all_bullied_count = item.all_bullied_count;
    const in_and_out_bullied_count = item.in_and_out_bullied_count;
    const in_and_cyber_bullied_count = item.in_and_cyber_bullied_count;
    const out_and_cyber_bullied_count = item.out_and_cyber_bullied_count;

    return [
        {name: '校外和网络', 指标名称: '校外和网络', 数量: out_and_cyber_bullied_count},
        {name: '校内和网络', 指标名称: '校内和网络', 数量: in_and_cyber_bullied_count},
        {name: '校内和校外', 指标名称: '校内和校外', 数量: in_and_out_bullied_count},
        {name: '受三种霸凌', 指标名称: '受三种霸凌', 数量: all_bullied_count},
    ];
  });

  chart
      .interval()
      .data(transformedData)
      .encode('x', '指标名称')
      .encode('y', '数量')
      .encode('color', 'name')
      .transform({type: 'dodgeX'})
      .interaction('elementHighlight', {background: true})
      //添加过渡动画
      .animate('enter', {type: 'scaleInY', duration: 3000})
      .tooltip((data) => ({
        name: '人数',
        value: `${data.数量}人`  // 显示总人数或受霸凌人数
      }));


  chart.render();

  return chart;
}

</script>

<template>
  <div ref="container" class="item"></div>
</template>

<style scoped>
div {
  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
  background-size: 100% 100%;
}
</style>