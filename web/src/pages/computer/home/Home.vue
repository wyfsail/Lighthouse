
<template>

  <a-space size="large">
    <a-card :style="{ width: '200px' }" title="文章发布量" hoverable>
      <a-statistic :value="12670" show-group-separator/><br>
      <span>较昨日 </span>
      <a-statistic :value="50" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
        <template #suffix>
          <icon-arrow-rise/>↑
        </template>
      </a-statistic>
    </a-card>
    <a-card :style="{ width: '200px' }" title="评论总量" hoverable>
      <a-statistic :value="52164" show-group-separator/><br>
      <span>较昨日 </span>
      <a-statistic :value="4625" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
        <template #suffix>
          <icon-arrow-rise/>↑
        </template>
      </a-statistic>
    </a-card>
    <a-card :style="{ width: '200px' }" title="访问总人次" hoverable>
      <a-statistic :value="5843" show-group-separator/><br>
      <span>较昨日 </span>
      <a-statistic :value="213" :value-style="{ color: '#0fbf60',fontSize: '18px' }">
        <template #suffix>
          <icon-arrow-rise/>↑
        </template>
      </a-statistic>
    </a-card>
  </a-space>


</template>

<script setup>


</script>

<style scoped>
s{
  font-size: 15px;
}
</style>
