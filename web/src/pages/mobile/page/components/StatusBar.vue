<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {computed,ref} from "vue"
import {addPageApi} from "@/api/appPages.js";

const handleAddPage=()=>{
  router.push("/m/editor")
}
const popoverShow=ref(false)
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
const onSelect=()=>{

}
</script>

<template>
<div class="status-bar">
  <div class="back-btn">

  </div>
  <div class="logo">

  </div>
  <div class="add-btn">
    <van-popover v-model:show="popoverShow" @select="onSelect" placement="bottom-end">
      <div class="popover-item" @click="handleAddPage">
        <Icon name="mobile-editor" :size="25"></Icon>
        <span>编辑</span>
      </div>
      <div class="popover-item" @click="handleAddPage">
        <Icon name="mobile-editor" :size="25"></Icon>
        <span>编辑</span>
      </div>
      <template #reference>
        <Icon :size="25" name="mobile-addRound" v-if="currentShow"></Icon>
      </template>
    </van-popover>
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
.popover-item{
  width: 80px;
  height: 30px;
  padding: 5px;
  display: flex;
  justify-content: center;
  align-items: center;
  span{
    padding:5px 10px;
  }
}
</style>