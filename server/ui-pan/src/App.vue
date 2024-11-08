<template>
  <el-config-provider :locale="zhCn">
    <FileView></FileView>
  </el-config-provider>
</template>

<script setup>
import FileView from "@/views/files/index.vue"
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
</script>