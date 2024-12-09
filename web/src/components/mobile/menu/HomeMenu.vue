<script setup>
const props = defineProps({
  direction: {
    type: String,
    required: true,
    default: "right"
  },
  menu: {
    type: Boolean,
    default: true
  }
})
const show = defineModel("active", {required: true, type: Boolean, default: false})
</script>

<template>
  <div class="hover-menu" v-if="show">
    <div class="over" v-bind:class="props.menu?'top-50':'top-0'" @click="show=!show">
    </div>
    <Transition :name="`mobile-header-menu-${props.direction}`">
      <div class="navbar-menu" v-bind:class="`${props.direction} ${props.menu?'top-50':'top-0'}`">
        <slot></slot>
      </div>
    </Transition>
  </div>
</template>

<style scoped lang="scss">

.over {
  width: 100vw;
  position: fixed;
  z-index: 1500;
  backdrop-filter: blur(2px) brightness(90%);
  background-color: rgba(255, 255, 255, 0.12);
}

.navbar-menu {
  position: fixed;
  top: 0;
  z-index: 2000;
  width: 40vw;
  height: calc(100% - 100px);
  padding: 10px 0;
  overflow-y: hidden;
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

.left {
  left: 0;
}

.right {
  right: 0;
}

.top-50 {
  top: 50px;
  height: calc(100vh - 50px);
}

.top-0 {
  top: 0;
  height: calc(100vh - 5px);
}
</style>