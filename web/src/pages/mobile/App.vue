<script setup>
import {NavBar, NumberKeyboard, ConfigProvider} from "vant";
import {onUnmounted} from "vue";
import {useEventStore} from "@/stores/event.js";

const eventStore = useEventStore();
onUnmounted(() => {
  eventStore.closeEventSource()
})
</script>

<template>
  <div class="container">
    <config-provider>
      <nav-bar safe-area-inset-top/>
      <RouterView></RouterView>
      <number-keyboard safe-area-inset-bottom/>
    </config-provider>
  </div>
</template>

<style scoped lang="scss">
.container {
  background: var(--color-bg-1);
}
</style>