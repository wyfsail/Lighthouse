<script setup>
import Icon from "@/components/global/Icon/index.vue"

const handleBack = () => {
  window.history.back()
}
const props = defineProps({
  title: {
    type: String
  }
})
</script>

<template>
  <div class="status-bar">
    <div class="back-btn">
      <Icon name="mobile-back" :size="25" @click="handleBack"></Icon>
    </div>
    <div class="logo">
      {{ props.title }}
    </div>
    <div class="option"></div>
  </div>
</template>

<style scoped>
.status-bar {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 50px;
  background: var(--color-bg-1);
  z-index: 1000;

  .back-btn {
    width: 33%;
  }

  .logo {
    width: 33%;
    text-align: center;
    font-size: 16px;
    font-weight: 500;
  }

  .option {
    width: 33%;
  }
}
</style>