<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {absenceAPI} from "@/api/visualization/home.js";

const props = defineProps({
  height: {
    type: String
  },
  width: {
    type: String
  }
})
let chart;
const container = ref(null);

const data = ref([]);
onMounted(() => {
  absenceAPI().then(res => {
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
    title: "缺勤天数与校内校外霸凌比率之间的关系"
  })

  const transformedData = data.value.flatMap(item => {
    const Past12Months = item.Past12Months;
    const OutPast12Months = item.OutPast12Months;

    return [
      { 缺勤天数: item.UnexcusedAbsences, type: '校内霸凌', 人数: Past12Months},
      { 缺勤天数: item.UnexcusedAbsences, type: '校外霸凌', 人数: OutPast12Months}
    ];
  });


  chart
      .point()
      .data(transformedData)
      .encode('x', '缺勤天数')
      .encode('y', '人数')
      .encode('color', 'type')
      .transform({type: 'dodgeX'})
      .animate('enter', {type: 'scaleInY', duration: 1000})
      .tooltip(false);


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