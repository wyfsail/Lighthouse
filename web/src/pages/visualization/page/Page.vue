<script setup>

import PageViewCounterSort from "./components/PageViewCounterSort.vue";
import WordCloud from "./components/WordCloud.vue";
import UserType from "@/pages/visualization/page/components/UserType.vue";
</script>

<template>
  <div class="page-container">
    <div class="item">
      <PageViewCounterSort/>
    </div>
    <div class="item">
      <UserType></UserType>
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
.page-container {
  display: flex;
  justify-content: center;
}
.item {
  height: calc((100% - 60px ) / 3);
}
.item:nth-child(1n),
.item:nth-child(3n) {
  width:calc((100%)/3);
}
.item:nth-child(2n) {
  flex: 1.5;
}
</style>