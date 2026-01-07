<script setup>
import "@/coze/base.js"
import {onMounted, onUnmounted, ref, computed} from "vue";
import {useDataStore} from "@/stores/index.js";
import { showToast } from 'vant';
import {appKeyAPI} from "@/api/ai.js";
import { useRouter } from "vue-router";
import CustomChat from "./CustomChat.vue"; // 引入自定义聊天组件
import defaultAvatar from "@/assets/images/computer/avatar.png";

const router = useRouter();

// 默认角色列表
const defaultChatList = [{
  name: "罗夏",
  uid: "7446354345811689535",
  url: "https://p6-flow-product-sign.byteimg.com/tos-cn-i-13w3uml6bg/d329f79cec1441c68a39d215c8986cff~tplv-13w3uml6bg-image.image?rk3s=2e2596fd&x-expires=1736333699&x-signature=PBMNYi7ifPcUtX3GZOC5H3%2FgMVY%3D",
  description: "罗夏，来自北京的大学生，班长，喜欢打篮球和弹吉他；阳光开朗、真诚善良，是大学校园的风云人物。",
  type: 'coze'
}, {
  name: "苏瑶",
  uid: "7446353621371011123",
  url: "https://p9-flow-product-sign.byteimg.com/tos-cn-i-13w3uml6bg/b07226dfc981479597ea5453b211d320~tplv-13w3uml6bg-image.image?rk3s=2e2596fd&x-expires=1736335204&x-signature=xcq5r%2BiEfDsR1L87DZx%2B9zwvi1E%3D",
  description: "苏瑶，长发乌黑亮丽，有明亮眼睛和小酒窝",
  type: 'coze'
}];

const customChatList = ref([]);

// 合并后的列表
const chatList = computed(() => {
  return [...defaultChatList, ...customChatList.value];
});

const showCustomSetup = ref(false)
const customConfig = ref({
  name: '',
  gender: '女',
  constellation: '',
  personality: '',
  other: ''
})

const current = ref(null)
const showSelector = ref(true)
const store = useDataStore()
const webChat = ref()
const config=ref({
  token:"",
})

// 加载自定义角色
onMounted(() => {
  const saved = localStorage.getItem('custom_roles');
  if (saved) {
    customChatList.value = JSON.parse(saved);
  }
});

const initWebChat = () => {
  if (!current.value) {
    showToast('请先选择对话角色')
    return
  }

  // 如果是自定义角色，不需要初始化 Coze
  if (current.value.type === 'custom') {
    showSelector.value = false;
    return;
  }

  webChat.value = new CozeWebSDK.WebChatClient({
    config: {
      bot_id: current.value.uid,
    },
    auth: {
      type: 'token',
      token: config.value.token,
      // 使用后端接口动态刷新，避免前端硬编码过期令牌
      onRefreshToken: async () => {
        try {
          const res = await appKeyAPI();
          return res?.data?.access_token || '';
        } catch (e) {
          console.error('refresh coze token failed', e);
          return '';
        }
      },
    },
    componentProps: {
      title: current.value.name,
    },
    userInfo: {
      id: store.user.uid,
      url: store.user.avatar || defaultAvatar,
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
  
  if (character.type === 'custom') {
    showSelector.value = false;
    return;
  }
  
  appKeyAPI().then(res=>{
    config.value.token=res.data.access_token
    initWebChat();
  })
}

const openSetup = () => {
  showCustomSetup.value = true;
}

const confirmCustomSetup = () => {
  if (!customConfig.value.name) {
    showToast('请给TA起个名字吧');
    return;
  }
  
  // 构建 Prompt
  let prompt = `你现在扮演一个角色。`;
  const { name, gender, constellation, personality, other } = customConfig.value;
  if (name) prompt += `你的名字是${name}。`;
  if (gender) prompt += `性别：${gender}。`;
  if (constellation) prompt += `星座：${constellation}。`;
  if (personality) prompt += `性格特征：${personality}。`;
  if (other) prompt += `其他特征：${other}。`;
  prompt += `请一直保持这个设定与我对话。不要暴露你是AI。`;

  const newRole = {
    name: name,
    uid: 'custom_' + Date.now(),
    url: '', // 头像在 CustomChat 组件里自动生成
    description: personality || '专属定制角色',
    type: 'custom',
    prompt: prompt,
    ...customConfig.value
  };

  customChatList.value.push(newRole);
  localStorage.setItem('custom_roles', JSON.stringify(customChatList.value));
  
  showCustomSetup.value = false;
  // 重置表单
  customConfig.value = { name: '', gender: '女', constellation: '', personality: '', other: '' };
  
  // 自动选中新角色
  selectCharacter(newRole);
}

const switchRole = () => {
  if (webChat.value) {
    webChat.value.destroy();
    webChat.value = null;
  }
  current.value = null;
  showSelector.value = true;
}

onUnmounted(() => {
  if (webChat.value) {
    webChat.value.destroy()
  }
})
</script>

<template>
  <div class="page-container">
    <!-- Coze 聊天容器 -->
    <div id="chat-container" v-show="current?.type === 'coze'"></div>
    
    <!-- 自定义聊天容器 -->
    <div class="custom-chat-wrapper" v-if="current?.type === 'custom'">
      <div class="custom-header">
         <span @click="switchRole" class="back-text"><van-icon name="arrow-left" /> 切换角色</span>
         <span class="title">{{ current.name }}</span>
         <span class="placeholder"></span>
      </div>
      <CustomChat :character="current" />
    </div>

    <!-- 角色选择器 -->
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
                <img :src="character.url || 'https://api.dicebear.com/7.x/bottts/svg?seed=' + character.name" :alt="character.name">
              </div>
              <div class="character-info">
                <h3>{{ character.name }}</h3>
                <p>{{ character.description }}</p>
              </div>
            </div>
            
            <!-- 添加按钮 -->
            <div class="add-card" @click="openSetup">
              <van-icon name="plus" />
              <span>定制新角色</span>
            </div>
          </div>
        </div>
      </div>
    </transition>

    <!-- 自定义角色设置弹窗 -->
    <van-dialog v-model:show="showCustomSetup" title="定制你的专属伴侣" show-cancel-button @confirm="confirmCustomSetup">
      <div class="custom-setup-form">
        <van-field v-model="customConfig.name" label="名字" placeholder="给TA起个名字" required />
        
        <van-field name="radio" label="性别">
          <template #input>
            <van-radio-group v-model="customConfig.gender" direction="horizontal">
              <van-radio name="男">男</van-radio>
              <van-radio name="女">女</van-radio>
            </van-radio-group>
          </template>
        </van-field>

        <van-field v-model="customConfig.constellation" label="星座" placeholder="例如：天蝎座" />
        
        <van-field
          v-model="customConfig.personality"
          rows="2"
          autosize
          label="性格"
          type="textarea"
          placeholder="例如：温柔体贴、傲娇、高冷..."
        />
        
        <van-field
          v-model="customConfig.other"
          rows="2"
          autosize
          label="其他特征"
          type="textarea"
          placeholder="例如：喜欢猫、爱吃甜食、口头禅是..."
        />
      </div>
    </van-dialog>
  </div>
</template>

<style scoped lang="scss">
.page-container {
  height: 100vh;
  width: 100vw;
  position: relative;
  background: #f7f8fa;
}

#chat-container {
  height: calc(100vh - 50px);
  width: 100vw;
}

.custom-chat-wrapper {
  height: 100vh;
  display: flex;
  flex-direction: column;
  
  .custom-header {
    height: 46px;
    background: white;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 15px;
    border-bottom: 1px solid #eee;
    z-index: 100;
    
    .back-text {
      color: #666;
      font-size: 14px;
      display: flex;
      align-items: center;
    }
    .title {
      font-weight: bold;
      font-size: 16px;
    }
    .placeholder {
      width: 60px;
    }
  }
}

.character-selector {
  position: fixed;
  top: 0;
  left: 0;
  padding: 0 20px;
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
  max-height: 80vh;
  overflow-y: auto;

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
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }
  }
}

.add-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px;
  border: 2px dashed #ddd;
  border-radius: 12px;
  color: #999;
  cursor: pointer;
  gap: 8px;
  
  &:active {
    background: #f5f5f5;
  }
  
  .van-icon {
    font-size: 24px;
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
.custom-setup-form {
  padding: 10px 0;
}
</style>