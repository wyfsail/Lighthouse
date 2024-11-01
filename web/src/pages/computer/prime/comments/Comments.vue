
<template>

  <div class="ss">

    <Find></Find>

    <div class="set">
      <a-button status="danger">批量删除</a-button>
      <a-button type="primary">设为神评</a-button>
      <a-button type="primary">设为置顶</a-button>
    </div>

    <Form></Form>

  </div>

</template>

<script setup>
import {useRowSelection} from "@arco-design/web-vue/es/table/hooks/use-row-selection.js";
import Form from "@/pages/computer/prime/comments/form/Form.vue";
import Find from "@/pages/computer/prime/comments/find/Find.vue";



</script>

<style scoped>
.ss{
  margin: 30px;
}

.set{
  margin-right: 57vw;
  margin-top: 5vh;
  button{
    margin-left: 20px;
  }
}

</style>