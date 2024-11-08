<!--帖子管理-->
<template>

  <div class="ss">

    <Find></Find>

    <div class="set">
      <a-button status="danger">批量删除</a-button>
      <a-button type="primary">设为精华帖</a-button>
      <a-button type="primary">设为置顶</a-button>
    </div>

    <Form></Form>

  </div>

</template>

<script setup>
import Find from "@/pages/computer/prime/pages/find/Find.vue";
import Form from "@/pages/computer/prime/pages/form/Form.vue";


</script>

<style scoped>
.ss{
  margin: 30px;
}

.set{
  margin-right: 60vw;
  margin-top: 5vh;
  width: 30vw;
  button{
    margin-left: 20px;
  }
}

</style>