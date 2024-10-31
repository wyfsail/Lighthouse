<script setup>
import Icon from "@/components/global/Icon/index.vue"
const handleBack=()=>{
  window.history.back()
}
</script>

<template>
  <div class="status-bar">
    <div class="back-btn">
      <Icon name="mobile-back" @click="handleBack"></Icon>
    </div>
    <div class="logo">

    </div>
  </div>
</template>

<style scoped>
.status-bar{
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  display: flex;
  align-items: center;
  height: 50px;
  background: var(--color-bg-1);
}
</style>