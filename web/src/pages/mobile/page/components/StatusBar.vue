<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {computed, ref} from "vue"

const handleAddPage = () => {
  router.push("/m/page/editor")
}
const popoverShow = ref(false)
const showPage = ["/m/page"]
const props = defineProps({
  search: {
    type: Boolean,
    default: false
  },
  title: {
    type: String,
    /**
     default: "灯塔"
 */
    
  }
})
const currentShow = computed(() => {
  let flag = false
  for (let i = 0; i < showPage.length; i++) {
    if (router.currentRoute.value.path === showPage[i]) {
      flag = true
    }
  }
  return flag
})
const searchValue = ref("")
const onSelect = () => {

}
const showSearch = ref(false)
</script>

<template>
  <div class="status-bar">
    <div class="back-btn">

    </div>
    <div class="logo">
      <van-search v-if="currentShow" @focus="showSearch=true" @blur="showSearch=false" v-model="searchValue"
                  placeholder="请输入搜索关键词"/>
      <h4 v-else>{{ props.title }}</h4>
    </div>
    <div class="add-btn">
      <van-popover v-model:show="popoverShow" @select="onSelect" placement="bottom-end">
        <div class="popover-item" @click="handleAddPage">
          <Icon name="mobile-editor" :size="20"></Icon>
          <span>发布帖子</span>
        </div>
        <template #reference>
          <Icon :size="20" name="mobile-addRound" v-if="currentShow"></Icon>
        </template>
      </van-popover>
    </div>
  </div>
</template>

<style scoped lang="scss">
.status-bar {
  position: fixed;
  top: 0;
  display: flex;
  align-items: center;
  height: 50px;
  width: calc(100% - 20px);
  padding: 0 10px;
  background: var(--color-bg-1);
}

.add-btn, .back-btn {
  flex: 1;
}

.logo {
  flex: 8;
  text-align: center;
  font-size: 18px;
}

.add-btn {
  text-align: right;
}

.popover-item {
  width: 80px;
  height: 30px;
  padding: 5px;
  display: flex;
  justify-content: center;
  align-items: center;

  span {
    padding: 5px 10px;
  }
}

.search {
  position: fixed;
  top: 50px;
  width: 100%;
  z-index: 1000;
}
</style>