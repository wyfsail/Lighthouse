<script setup>

import UserType from "@/pages/computer/home/data/userType.vue";
import PageType from "@/pages/computer/home/data/pageType.vue";
</script>

<template>

  <div class="top">
    <a-space size="large">
      <div class="chart">
        <userType></userType>
      </div>
      <a-card :style="{ width: '200px' }" hoverable title="文章发布量">
        <a-statistic :value="12670" show-group-separator/>
        <br>
        <span>较昨日 </span>
        <a-statistic :value="50" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
          <template #suffix>
            <icon-arrow-rise/>
          </template>
        </a-statistic>
      </a-card>

      <a-card :style="{ width: '200px' }" hoverable title="评论总量">
        <a-statistic :value="52164" show-group-separator/>
        <br>
        <span>较昨日 </span>
        <a-statistic :value="4625" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
          <template #suffix>
            <icon-arrow-rise/>
          </template>
        </a-statistic>
      </a-card>

      <a-card :style="{ width: '200px' }" hoverable title="访问总人次">
        <a-statistic :value="5843" show-group-separator/>
        <br>
        <span>较昨日 </span>
        <a-statistic :value="213" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
          <template #suffix>
            <icon-arrow-rise/>
          </template>
        </a-statistic>
      </a-card>
    </a-space>
  </div>

  <div class="pageType">
    <page-type></page-type>
  </div>

</template>

<style scoped>
.top {
  margin: 20px;
}
.pageType {
  display: flex;
  justify-content: center;
}

</style>
