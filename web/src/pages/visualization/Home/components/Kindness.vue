<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {kindnessAPI} from "@/api/visualization/home.js";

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
  kindnessAPI().then(res => {
    data.value = res.data;
    data.bullying_incidence = Math.floor(res.data.bullying_incidence);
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

  chart.coordinate({type: 'theta', outerRadius: 0.8, innerRadius: 0.5});

  chart.title({
    size: 1,
    title: "受帮助和善意对霸凌发生的差异比例"
  })

  chart
      .interval()
      .data(data)
      .transform({type: 'stackY'})
      .encode('y', 'bullied_count')
      .encode('color', 'kindnesshelp')
      .legend('color', {position: 'bottom', layout: {justifyContent: 'center'}})
      .animate('enter', {type: 'waveIn', duration: 1000})
      .tooltip((data) => ({
        name: `${data.kindnesshelp}次`,
        value: `${data.bullying_incidence}%`,
      }));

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