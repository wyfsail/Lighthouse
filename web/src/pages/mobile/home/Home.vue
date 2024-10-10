<script setup>
import Menu from './components/Menu.vue'
</script>

<template>
    <Menu></Menu>
    <div class="content"></div>
</template>

<style scoped lang="scss">
.content{
    margin-top: 50px;
    height: calc(100vh - 50px);
    width: 100vw;
}
</style>