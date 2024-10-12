<script setup>
import {MenuButton} from "@/components/mobile/components";
</script>

<template>
<div class="status-bar">
  <div class="back-btn">

  </div>
  <div class="logo">

  </div>
  <MenuButton direction="left" :menu="false"></MenuButton>
</div>
</template>

<style scoped lang="scss">
.status-bar{
  position: fixed;
  top: 0;
  display: flex;
  align-items: center;
}
</style>