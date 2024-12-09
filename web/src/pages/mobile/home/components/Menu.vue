<script setup>
import {MenuButton} from "@/components/mobile/components";

/**
 * @description 状态数据
 */
const active = defineModel("active", {type: Boolean, default: false, required: true});
</script>

<template>
  <div class="header">
    <div class="logo">
      <img src="@/assets/images/computer/logo/logo2.png" alt="logo">
      <span>代号“灯塔”</span>
    </div>
    <MenuButton v-model:active="active" direction="right"></MenuButton>
  </div>
</template>

<style scoped lang="scss">
.header {
  height: 50px;
  width: 100vw;
  position: fixed;
  top: 0;
  z-index: 1500;
  color: var(--text-color-2);
  border-bottom: var(--color-border-1) 1px solid;
  background: var(--color-bg-1);
  display: flex;
  justify-content: space-between;
  align-items: center;

  .logo {
    height: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    overflow: hidden;

    img {
      height: 40px;
      padding: 5px 0;
    }
  }
}
</style>