<script setup>

import PageViewCounterSort from "./components/PageViewCounterSort.vue";
import WordCloud from "./components/WordCloud.vue";
</script>

<template>
  <div class="container">
    <div class="item">
      <PageViewCounterSort/>
    </div>
    <div class="item">
    </div>
<!--    中部-->
    <div class="item"></div>
    <div class="item"></div>
    <div class="item"></div>
    <div class="item"></div>
<!--    底部-->
    <div class="item"></div>
    <div class="item"></div>
    <div class="item">
      <WordCloud></WordCloud>
    </div>

  </div>
</template>

<style scoped lang="scss">
.container {
  display: flex;
  justify-content: center;
}
.item {
  height: calc((100% - 60px ) / 3);
}
.item:nth-child(1),
.item:nth-child(3) {
  width:calc((100% - 20px)/3);
}
.item:nth-child(2) {
  flex: 1.5;
}
</style>