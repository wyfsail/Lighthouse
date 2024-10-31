<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {computed} from "vue"

const handleAddPage=()=>{
  router.push("/m/editor")
}
const showPage=["/m/page"]
const currentShow=computed(()=>{
  let flag=false
  for(let i=0;i<showPage.length;i++){
    if(router.currentRoute.value.path===showPage[i]){
      flag=true
    }
  }
  return flag
})
</script>

<template>
<div class="status-bar">
  <div class="back-btn">

  </div>
  <div class="logo">

  </div>
  <div class="add-btn">
    <Icon name="mobile-addRound" v-if="currentShow" @click="handleAddPage()"></Icon>
  </div>
</div>
</template>

<style scoped lang="scss">
.status-bar{
  position: fixed;
  top: 0;
  display: flex;
  justify-content: end;
  align-items: center;
  height:50px;
  width: calc(100% - 20px);
  padding:0 10px;
  background: var(--color-bg-1);
}
</style>