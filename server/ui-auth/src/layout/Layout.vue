<template>
  <t-layout class="container">
    <t-header>
      <Header></Header>
    </t-header>
    <t-layout>
      <t-aside style="border-top: 1px solid var(--td-border-level-1-color)">
        <Aside></Aside>
      </t-aside>
      <t-layout>
        <t-content>
          <Content/>
        </t-content>
        <t-footer style="padding: 10px;height: 10px"></t-footer>
      </t-layout>
    </t-layout>
  </t-layout>
</template>
<script setup>
import Header from "@/layout/Header.vue";
import Aside from "@/layout/Aside.vue";
import Content from "@/layout/Content.vue";
</script>

<style lang="less" scoped>
.container {
  height: 100vh;
  width: 100vw;
}
</style>