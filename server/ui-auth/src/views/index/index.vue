<script setup>
import {onMounted, ref} from "vue";
import {projectListApi} from "@/api/index.js";

const projectList = ref([])

const handleClick = (value) => {
  window.location.href = value;
}

const handleRelaxClick = () => {
  // 跳转到减压空间页面，假设路径为 /mobile/relax
  // 这里需要根据实际的路由或URL进行调整
  window.location.href = "http://localhost:5173/mobile/relax" 
}

onMounted(() => {
  projectListApi().then(res => {
    projectList.value = res.data;
  })
})
</script>

<template>
  <div class="container">
    <div class="project-list">
      <t-card class="item" :title="item.name" :bordered="false" shadow="always" :style="{ width: '230px' }"
              v-for="(item,index) in projectList">
        {{ item.description }}
        <template #actions>
          <t-button theme="primary" size="small" @click="handleClick(item.url)">前往</t-button>
        </template>
      </t-card>
    </div>
    <div class="details">
      <t-card></t-card>
    </div>
  </div>
</template>

<style scoped lang="less">
.container {
  display: flex;

  .project-list {
    flex: 8;
    width: 70%;
    height: 100%;
    display: flex;

    .item {
      margin: 10px;
    }
  }

  .details {
    flex: 2;
    width: 30%;
  }
}
</style>