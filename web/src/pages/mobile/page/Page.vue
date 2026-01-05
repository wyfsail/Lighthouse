<script setup>
import Navbar from "@/pages/mobile/page/components/Navbar.vue";
import StatusBar from "@/pages/mobile/page/components/StatusBar.vue"
import {computed, onMounted, ref} from "vue";
import {getUserInfo, isLoginApi} from "@/api/auth.js";
import {getExtPath, handleLogin, handleLoginM} from "@/utils/auth.js";
import {useDataStore} from "@/stores/index.js";
import {useEventStore} from "@/stores/event.js";
import {myMessageListAPI} from "@/api/appMessage.js";
import {router} from "@/router/index.js";
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";

const eventStore = useEventStore();
const store = useDataStore()
const topHidePaths = ref(["/m/page/setting", "/m/page/detail", "/m/page/my", "/m/page/editor", "/m/page/vr", "/m/page/survey", "/m/page/chat", "/m/page/question", "/m/page/relax", "/m/page/relax-test", "/m/page/relax/whitenoise", "/m/page/relax/game/wood-fish", "/m/page/relax/game/whac-a-mole", "/m/page/scan"])
const bottomHidePaths = ref(["/m/page/setting", "/m/page/detail", "/m/page/my", "/m/page/editor", "/m/page/vr", "/m/page/survey", "/m/page/chat", "/m/page/question", "/m/page/relax", "/m/page/relax-test", "/m/page/relax/whitenoise", "/m/page/relax/game/wood-fish", "/m/page/relax/game/whac-a-mole", "/m/page/scan"])

const matchesHidePath = (currentPath, hidePath) => {
  return currentPath === hidePath || currentPath.startsWith(`${hidePath}/`);
}

const getCurrentBottomShow = computed(() => {
  const currentPath = router.currentRoute.value.path;
  return !bottomHidePaths.value.some((path) => matchesHidePath(currentPath, path));
})
const getCurrentTopShow = computed(() => {
  const currentPath = router.currentRoute.value.path;
  return !topHidePaths.value.some((path) => matchesHidePath(currentPath, path));
})
onMounted(() => {
  isLoginApi().then((res) => {
    if (!res.data.isLogin && getExtPath()) {
      handleLoginM()
      console.log(res.data.isLogin)
    } else if (res.data.isLogin) {
      getUserInfo()
          .then(res => {
            store.setUser(res.data)
          })
          .then(() => {
            myMessageListAPI().then(res => {
              eventStore.setMessageList(res.data)
            })
          })
          .then(() => {
            eventStore.createEventSource(store)
          })
    }
  })
})
</script>

<template>
  <StatusBar class="status-bar-wrapper" v-if="getCurrentTopShow"></StatusBar>
  <BackStatusBar :title="router.currentRoute.value.meta.title" v-else></BackStatusBar>
  <div class="content" :id="getCurrentBottomShow?'content':'full-content'">
    <RouterView></RouterView>
  </div>
  <Navbar class="navbar-wrapper" v-if="getCurrentBottomShow"></Navbar>
</template>

<style scoped>
.status-bar-wrapper {
  height: 50px;
  position: fixed;
  z-index: 401;
  background: var(--color-bg-1);
}

.content {
  position: absolute;
  top: 50px;
  bottom: 60px;
  width: 100%;
  background: var(--color-fill-1);
  overflow-y: scroll;
  z-index: 100;
}

#content {
  height: calc(100vh - 100px);
}

#full-content {
  height: calc(100vh - 50px);
}

.navbar-wrapper {
  width: 100%;
  height: 30px;
  position: fixed;
  bottom: 0;
  z-index: 400;
  background: var(--color-bg-1);
}
</style>