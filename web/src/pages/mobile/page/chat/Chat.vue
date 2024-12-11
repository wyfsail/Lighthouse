<script setup>
import "@/coze/base.js"
import {onMounted, onUnmounted, ref} from "vue";
import {useDataStore} from "@/stores/index.js";
import { showToast } from 'vant';
import {appKeyAPI} from "@/api/ai.js";

const chatList = [{
  name: "罗夏",
  uid: "7446354345811689535",
  url: "https://p6-flow-product-sign.byteimg.com/tos-cn-i-13w3uml6bg/d329f79cec1441c68a39d215c8986cff~tplv-13w3uml6bg-image.image?rk3s=2e2596fd&x-expires=1736333699&x-signature=PBMNYi7ifPcUtX3GZOC5H3%2FgMVY%3D",
  description: "罗夏，来自北京的大学生，班长，喜欢打篮球和弹吉他；阳光开朗、真诚善良，是大学校园的风云人物。"
}, {
  name: "苏瑶",
  uid: "7446353621371011123",
  url: "https://p9-flow-product-sign.byteimg.com/tos-cn-i-13w3uml6bg/b07226dfc981479597ea5453b211d320~tplv-13w3uml6bg-image.image?rk3s=2e2596fd&x-expires=1736335204&x-signature=xcq5r%2BiEfDsR1L87DZx%2B9zwvi1E%3D",
  description: "苏瑶，长发乌黑亮丽，有明亮眼睛和小酒窝"
}]

const current = ref(null)
const showSelector = ref(true)
const store = useDataStore()
const webChat = ref()
const config=ref({
  token:"",
})

const initWebChat = () => {
  if (!current.value) {
    showToast('请先选择对话角色')
    return
  }

  webChat.value = new CozeWebSDK.WebChatClient({
    config: {
      bot_id: current.value.uid,
    },
    auth: {
      type: 'token',
      token: config.value.token,
      onRefreshToken: async () => 'pat_tDSkgNhGmj0gDR0t8rZ3tnAKUk3ESoEjx4WpBoLUmZUik0IjOEHvX0zSCfn0rahL',
    },
    componentProps: {
      title: current.value.name,
    },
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
        zIndex: 2000,
      },
      asstBtn: {
        isNeed: false,
      },
      footer: {
        isShow: false,
      }
    },
  });
  webChat.value.showChatBot();
  showSelector.value = false;
}

const selectCharacter = (character) => {
  current.value = character;
  appKeyAPI().then(res=>{
    config.value.token=res.data.access_token
    initWebChat();
  })

}

onUnmounted(() => {
  if (webChat.value) {
    webChat.value.destroy()
  }
})
</script>

<template>
  <div id="chat-container"></div>
  
  <transition name="fade">
    <div class="character-selector" v-if="showSelector">
      <div class="selector-content">
        <h2>选择对话角色</h2>
        <div class="character-list">
          <div
            v-for="character in chatList"
            :key="character.uid"
            class="character-card"
            :class="{ active: current?.uid === character.uid }"
            @click="selectCharacter(character)"
          >
            <div class="character-avatar">
              <img :src="character.url" :alt="character.name">
            </div>
            <div class="character-info">
              <h3>{{ character.name }}</h3>
              <p>{{ character.description }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </transition>
</template>

<style scoped lang="scss">
#chat-container {
  height: calc(100vh - 50px);
  width: 100vw;
}

.character-selector {
  position: fixed;
  top: 0;
  left: 0;
  padding:0 20px ;
  width: calc(100vw - 40px);
  height: 100vh;
  background: rgba(0, 0, 0, 0.6);
  backdrop-filter: blur(8px);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 3000;
}

.selector-content {
  width: 90%;
  max-width: 400px;
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 24px rgba(0, 0, 0, 0.1);

  h2 {
    text-align: center;
    margin-bottom: 24px;
    color: #333;
    font-size: 20px;
  }
}

.character-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.character-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  border-radius: 12px;
  background: #f8f9fa;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  }

  &.active {
    border-color: var(--van-primary-color);
    background: var(--van-primary-color-light);
  }

  .character-avatar {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    overflow: hidden;
    flex-shrink: 0;
    border: 2px solid white;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }
  }

  .character-info {
    flex: 1;

    h3 {
      margin: 0 0 4px;
      font-size: 16px;
      color: #333;
    }

    p {
      margin: 0;
      font-size: 14px;
      color: #666;
      line-height: 1.4;
    }
  }
}

// 过渡动画
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>