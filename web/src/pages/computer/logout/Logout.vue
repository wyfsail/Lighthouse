<script setup>
import {onMounted} from "vue";
import {handleLogout} from "@/utils/auth.js";

onMounted(()=>{
    handleLogout()
})
</script>

<template>

</template>

<style scoped>

</style>