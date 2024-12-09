<script setup>

</script>

<template>
  <div class="content">
    <RouterView>
    </RouterView>
  </div>
</template>

<style scoped lang="less">
.content {
  margin: 15px;
  height: calc(100% - 30px);
  width: calc(100% - 30px);
  border-radius: 5px;
  //background-color: var(--td-bg-color-container);
}
</style>