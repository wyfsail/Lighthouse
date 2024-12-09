<script setup>
import {shallowRef} from "vue";

/**
 * @description 状态数据
 */
const active = defineModel("active", {type: Boolean, default: false, required: true});
/**
 * @description 菜单列表
 */
const menus = [
  {
    label: "登录",
    path: "/login",
    type: "route"
  },
  {
    label: "登录",
    path: "/login",
    type: "route"
  },
]
</script>

<template>
  <div class="btn" @click="active=!active"
       v-bind:class="!active?'header-home':null">
    <div id="btn-item" class="btn-item" v-bind:class="active?'item-top':null"></div>
    <div id="btn-item" class="btn-item" v-if="!active" v-bind:class="active?'item-center':null"></div>
    <div id="btn-item" class="btn-item" v-bind:class="active?'item-bottom':null"></div>
  </div>
</template>

<style scoped lang="scss">
.menu-wrapper {
  display: flex;
  flex-direction: column-reverse;
}

.btn {
  width: 25px;
  height: 20px;
  padding: 10px;

  .btn-item {
    height: 3px;
    width: 25px;
    border-radius: 5px;
    margin-bottom: 5px;
    background: var(--color-black);
  }

  .item-top {
    animation: .5s btnRotateLeft forwards;
  }

  .item-center {
    animation: .5s btnRotateCenter forwards;
  }

  .item-bottom {
    animation: .5s btnRotateRight forwards;
  }
}

.header-home,
#header-home {
  border: none;
  //background: var(--color-bg-5);

  #back-btn {
    background: var(--color-fill-1);
  }
}
</style>