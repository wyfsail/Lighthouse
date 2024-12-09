<script setup>

</script>

<template>
  <div class="number">
    <span>数据总量</span>
    <a-statistic :value="160000" :start="true" style="color: #fff" :value-from="0" animation/>
  </div>
</template>

<style scoped lang="scss">
.number {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;

  span {
    line-height: 40px;
    color: white;
    font-size: 15px;
  }
}

:deep(.arco-statistic-value) {
  color: white;
  font-size: 15px;
}
</style>