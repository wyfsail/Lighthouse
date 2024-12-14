<script setup>
import {onMounted, ref} from 'vue';
import {Chart} from '@antv/g2';
import {genderNumberAPI} from "@/api/visualization/home.js";

let chart;
const container = ref(null);

const data = ref([])
onMounted(() => {
  genderNumberAPI().then(res => {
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
    title: "性别在霸凌上的表现"
  })

  chart
      .interval()
      .data(data.value)
      .coordinate({transform: [{type: 'transpose'}]})
      .encode('x', 'gender')
      .encode('y', 'bullied')
      .encode('color', 'gender')
      // .scale('color', {
      //   range: ['#6966B6','#F8CED7'],  // 设置颜色
      // })
      .legend('color', {position: 'right', layout: {justifyContent: 'center'}})
      .animate('enter', {type: 'scaleInY', duration: 3000}) //添加过渡动画
      .label({
        position: 'outside',
        text: (data) => `${data.gender}: ${data.bullied}`,
      })
      .tooltip((data) => ({
        name: data.gender,
        value: `${data.bullied}`,
      }))
      .style('radius', 30)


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