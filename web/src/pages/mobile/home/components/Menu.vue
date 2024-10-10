<script setup>
import {MenuButton} from "@/components/mobile/components";
</script>

<template>
  <div class="header">
    <div class="logo">
<!--      <img src="@/assets/images/logo.png" alt="logo">-->
    </div>
    <MenuButton></MenuButton>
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
        overflow: hidden;

        img {
            height: 40px;
            padding: 5px 0;
        }
    }
}
</style>