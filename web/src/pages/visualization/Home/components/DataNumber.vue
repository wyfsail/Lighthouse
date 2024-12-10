<script setup>

</script>

<template>
  <div class="number" style="font-family: 'GoodfonT-NET-XS08',serif">
    <span>数据总量</span>
    <a-statistic :value="160000" :start="true" style="color: #fff" :value-from="0" animation/>
  </div>
</template>

<style scoped lang="scss">
.number {
  width: 100%;
  height: 100%;
  display: flex;
  padding: 10px 10px 20px 10px;
  justify-content: center;
  align-items: center;
  background: url("@/assets/images/visualization/border/border9.png") no-repeat;
  background-size: 100% 100%;

  span {
    line-height: 40px;
    color: white;
    font-size: 20px;
  }
}

:deep(.arco-statistic-value) {
  color: white;
  font-size: 20px;
}
</style>