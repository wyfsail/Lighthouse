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
    autoFit: true,
    paddingTop: 40,
    theme: 'classicDark',
  });

  let data = [43, 2, 5, 24, 53, 78, 82, 63, 49, 6];

  function* insertionSort(arr) {
    const len = arr.length;
    let preIndex, current;
    for (let i = 1; i < len; i++) {
      preIndex = i - 1;
      current = arr[i];
      while (preIndex >= 0 && arr[preIndex] > current) {
        arr[preIndex + 1] = arr[preIndex];
        preIndex--;
      }
      arr[preIndex + 1] = current;
      yield arr.map((a, index) => ({
        value: a,
        swap: index === preIndex + 1 || index === i,
      }));
    }
    return arr;
  }

  const keyframe = chart.timingKeyframe();

  for (const frame of insertionSort(data)) {
    keyframe
        .interval()
        .coordinate({ transform: [{ type: 'transpose', reverse: true }] })
        .data(frame.map((datum, index) => ({ index, ...datum })))
        .encode('x', 'index')
        .encode('y', 'value')
        .encode('key', 'value')
        .encode('color', 'swap')
        .style('radiusTopLeft', 20)
        .style('radiusTopRight', 20)
        .style('radiusBottomRight', 0)
        .style('radiusBottomLeft', 0);
  }
  chart.render();

  return chart;
}

</script>

<template>
  <div>
    <div ref="container"></div>
  </div>
</template>