<script setup>
import {reactive} from "vue";

/**
 * @description 状态数据
 * @type {Reactive<{activeNavbar: string, active: boolean}>}
 */
const status=reactive({
  active:false,
  activeNavbar:"home"
})
/**
 * @description 菜单列表
 * @type {Reactive<{activeNavbar: string, active: boolean}>}
 */
const menus=[
  {
    label:"登录",
    path:"/login",
    type:"route"
  },
  {
    label: "登录",
    path: "/login",
    type: "route"
  },
]
</script>

<template>
  <div class="btn" @click="status.active=!status.active"
       v-bind:class="!status.active?'header-home':null">
    <Transition name="mobile-header-menu-rotate-right">
    <div id="btn-item" class="btn-item" v-bind:class="status.active?'item-top':null"></div>
    </Transition>
    <div id="btn-item" class="btn-item" v-if="!status.active" v-bind:class="status.active?'item-center':null"></div>
    <Transition name="mobile-header-menu-rotate-left">
    <div id="btn-item" class="btn-item" v-bind:class="status.active?'item-bottom':null"></div>
    </Transition>
  </div>
  <div class="over" v-if="status.active" @click="status.active=!status.active">
  </div>
  <Transition name="mobile-header-menu">
    <div class="navbar-menu" v-if="status.active">
      <slot></slot>
    </div>
  </Transition>
</template>

<style scoped lang="scss">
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
  background: var(--color-bg-5);

  #back-btn {
    background: var(--color-fill-1);
  }
}

.over {
  height: calc(100vh - 50px);
  width: 100vw;
  position: fixed;
  top: 50px;
  z-index: 1400;
  backdrop-filter: blur(2px) brightness(90%);
  background-color: rgba(255, 255, 255, 0.12);
}

.navbar-menu {
  position: fixed;
  top: 50px;
  z-index: 1500;
  width: 60vw;
  height: calc(100vh - 50px);
  right: 0;
  padding: 10px 0;
  color: var(--text-color-2);
  background: var(--color-bg-5);

  .navbar-item {
    height: 34px;
    padding: 3px 0;
    font-size: 14px;
    line-height: 30px;
    text-align: center;
    margin-bottom: 10px;
    border-bottom: 2px var(--border-color-2) solid;
  }

  .navbar-item-active {
    border-left: 4px var(--primary-color-1) solid;
    color: var(--primary-color-1);
  }
}
</style>