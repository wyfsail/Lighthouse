<script setup>
import {Icon} from "@/components/global/components"
import {shallowReactive, ref, onMounted} from "vue";
import {router} from "@/router/index.js";
import {useDataStore} from "@/stores/index.js";

const store = useDataStore()
const active = ref(store.mobilePageMenu)
/**
 * @description navbar列表
 */
const navBarList = shallowReactive([
  {
    label: "主页",
    path: "/m/page",
    type: "route",
    name: "mobile-homepage"
  },
  {
    label: "发布",
    path: "/m/page/app",
    type: "route",
    name: "mobile-classify"
  },
  {
    label: "消息",
    path: "/m/page/message",
    type: "route",
    name: "mobile-notice"
  },
  {
    label: "我的",
    path: "/m/page/me",
    type: "route",
    name: "mobile-contactRound"
  },
])
/**
 * @Description 点击按钮
 * @param item
 */
const handleMenuClick = (item) => {
  store.setMobilePageMenu(item.path)
  active.value = item.path
  router.push(item.path)
}
onMounted(() => {
  active.value = router.currentRoute.value.path
})
</script>

<template>
  <div class="navbar">
    <div class="navbar-item" v-for="(item,index) in navBarList" :key="index" @click="handleMenuClick(item)">
      <div class="background" v-bind:class="active===item.path?'active':''">
        <van-badge class="badge" v-if="item.path==='/m/page/message'&&store.mobileMessage!==0"
                   :content="store.mobileMessage"></van-badge>
        <Icon :name="item.name" class="icon" :width="15" :height="25"></Icon>
        <!--              <span>{{store.mobilePageMenu}}</span>-->
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.navbar {
  display: flex;
  padding: 10px 10px 10px 10px;

  .navbar-item {
    width: calc((100% - 20px) / 4);
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;

    .background {
      position: relative;
      border-radius: 10px;
      padding: 2px 5px;

      .badge {
        position: absolute;
        top: 5px;
        right: 5px;
      }
    }

    span {
      color: var(--color-text-1);
      margin-top: 3px;
    }
  }

  .active {
    background: rgb(var(--primary-6));
    color: rgb(var(--primary-1));
  }
}
</style>