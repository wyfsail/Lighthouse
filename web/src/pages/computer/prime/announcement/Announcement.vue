<template>

  <div class="ss">
    <Find></Find>

    <div class="set">
      <a-button type="primary" @click="handleClick">发布</a-button>
      <a-modal v-model:visible="visible" @cancel="handleCancel" @ok="handleOk">
        <template #title>
          发布内容
        </template>
        <Publish></Publish>
      </a-modal>
    </div>

    <Form></Form>

  </div>

</template>

<script setup>
import {ref} from "vue";
import Publish from "@/pages/computer/prime/announcement/publish/Publish.vue";
import Find from "@/pages/computer/prime/announcement/find/Find.vue";
import Form from "@/pages/computer/prime/announcement/form/Form.vue";

/*表单创建*/
const visible = ref(false);
const handleClick = () => {
  visible.value = true;
};
const handleOk = () => {
  visible.value = false;
};
const handleCancel = () => {
  visible.value = false;
}


</script>

<style scoped>
.ss {
  margin: 30px;
}

.set {
  margin-right: 70vw;
  margin-top: 5vh;
}

</style>