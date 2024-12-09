<script setup>

import PageViewCounterSort from "./components/PageViewCounterSort.vue";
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
    </div>

  </div>
</template>

<style scoped lang="scss">
.page-container {
  display: flex;
  justify-content: center;
}
</style>