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
    theme: 'dark',
  });

  let data = [43, 2, 5, 24, 53, 78, 82, 63, 49, 6];

  // 插入排序 - 降序
  function* insertionSort(arr) {
    const len = arr.length;
    for (let i = 1; i < len; i++) {
      let current = arr[i];
      let preIndex = i - 1;
      while (preIndex >= 0 && arr[preIndex] < current) { // 修改为降序比较
        arr[preIndex + 1] = arr[preIndex];
        preIndex--;
      }
      arr[preIndex + 1] = current;
      yield arr.map((a, index) => ({
        value: a,
        swap: index === preIndex + 1 || index === i,
      }));
    }
  }

  const keyframe = chart.timingKeyframe();

  for (const frame of insertionSort(data)) {
    keyframe
        .interval()
        .title({
          title: '热度最高文章',
        })
        .theme({type:"dark"})
        .coordinate({ transform: [{ type: 'transpose', reverse: true }] })
        .data(frame.map((datum, index) => ({ index, ...datum })))
        .encode('x', 'index')
        .encode('y', 'value')
        .encode('key', 'value')
        .encode('color', 'swap')
        .style('radiusTopLeft', 20)
        .style('radiusTopRight', 20)
        .style('radiusBottomRight', 0)
        .style('radiusBottomLeft', 0)
        .tooltip({
          title: (d)=>`文章:${d.index}`,
          items: [{name:"访问量", channel: 'y' }],
        });
  }
  chart.render();

  return chart;
}

</script>

<template>
    <div class="item" ref="container"></div>
</template>