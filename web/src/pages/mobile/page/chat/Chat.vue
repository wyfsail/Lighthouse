<script setup>
import "@/coze/base.js"
import {onMounted, onUnmounted, ref} from "vue";
import {config} from "@/coze/base.js";
import {useDataStore} from "@/stores/index.js";

const store = useDataStore()

const webChat = ref()
onMounted(() => {
  webChat.value = new CozeWebSDK.WebChatClient({
    config: {
      bot_id: '7444150950165790760',
    },
    // auth:  {
    //   type: 'token',
    //   token: config.token,
    //   onRefreshToken: async () => 'pat_zxzSAzxawer234zASNElEglZxcmWJ5ouCcq12gsAAsqJGALlq7hcOqMcPFV3wEVDiqjrg****',
    // },
    componentProps: {
      title: 'Coze',
    },
    // 用户信息
    userInfo: {
      id: store.user.uid,
      url: store.user.avatar,
      nickname: store.user.userName || store.user.nickName,
    },
    ui: {
      chatBot: {
        el: document.getElementById('chat-container')
      },
      base: {
        icon: 'https://lf-coze-web-cdn.coze.cn/obj/coze-web-cn/obric/coze/favicon.1970.png',
        layout: 'mobile',
        zIndex: 1000,
      }
    },
  });
})
onUnmounted(() => {
  webChat.value.destroy()
})
</script>

<template>
  <div id="chat-container"></div>
</template>

<style scoped>
#chat-container {
  height: 100%;
  width: 100%;
}
</style>