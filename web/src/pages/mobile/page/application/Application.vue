<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";

const itemList = ref([
  // {
  //   name:"心理自测",
  //   icon:"mobile-selftest",
  //   color:"",
  //   url:""
  // },
  // {
  //   name:"预设测试",
  //   icon:"mobile-systest",
  //   color:"",
  //   url:""
  // },
  {
    name: "问卷自测",
    icon: "mobile-questions",
    color: "",
    url: "/m/page/survey"
  },
  {
    name: "虚拟交流",
    icon: "mobile-chat",
    color: "",
    url: "/m/page/vr"
  },
  {
    name: "虚拟陪伴",
    icon: "mobile-chat",
    color: "",
    url: "/m/page/chat"
  },
  {
    name: "心理咨询",
    icon: "mobile-chat",
    color: "",
    url: "/m/page/question"
  },
  {
    name: "减压空间",
    icon: "mobile-chat",
    color: "",
    url: "/m/page/relax"
  },
])

const handleToPath = (data) => {
  router.push(data)
}
</script>

<template>
  <div class="app-container">
    <div class="item-list">
      <div :class="`item content${index+1}`" v-for="(item,index) in itemList" :key="index"
           @click="handleToPath(item.url)">
        <Icon :size="40" :name="item.icon"></Icon>
        <span>{{ item.name }}</span>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.app-container {
  margin: 10px 10px;
  width: calc(100% - 20px);
  border-radius: 10px;

  .item-list {
    display: flex;
    flex-wrap: wrap;
    flex-direction: column;
    padding:20px 10px;

    .item {
      width: calc(100% - 20px);
      height: 80px;
      padding:0 10px;
      text-align: center;
      display: flex;
      flex-direction: row;
      align-items: center;
      margin-bottom: 20px;
      border-radius: 10px;

      span {
        margin: 10px;
        color: var(--color-neutral-10);
      }
    }
  }
}

.content1 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);
  color: rgb(var(--arcoblue-6));
}

.content2 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(245, 254, 242) 0%, rgb(230, 254, 238) 100%);
  color: #2CAB40;

}

.content3 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);
  color: rgb(var(--arcoblue-6));
}

.content4 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(247, 247, 255) 0%, rgb(236, 236, 255) 100%);
  color: #A871E3;
}

.content5 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(255, 245, 235) 0%, rgb(255, 235, 220) 100%);
  color: #FF7D00;
}
</style>