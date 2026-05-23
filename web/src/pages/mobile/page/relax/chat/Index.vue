<script setup>
import { ref, nextTick, onMounted, watch, onUnmounted } from 'vue';
import { useRoute } from 'vue-router';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { chatWithCompanion } from "@/api/chat.js";
import { showToast, ActionSheet, Field, Icon } from 'vant';
import GLMRealtimeClient from "@/utils/realtimeClient.js";
import { fetchRealtimeUrl } from "@/api/aiRealtime.js";

const route = useRoute();
const modes = [
  { id: 'digital', label: '数字人交流' },
  { id: 'video', label: '视频通话' }
];
const currentMode = ref('digital');

const messages = ref([
  { id: 1, type: 'ai', content: '你好呀！我是你的AI陪伴助手。今天想聊点什么？' }
]);
const inputText = ref('');
const loading = ref(false);
const scrollRef = ref(null);

const videoMessages = ref([
  { id: 0, role: 'ai', content: '视频通话门户已准备好，点击“发起视频呼叫”为你专属的数字人搭建实时空间。' }
]);
const videoInput = ref('');
const callLoading = ref(false);
const localVideoRef = ref(null);
const videoActive = ref(false);
const callStatus = ref('准备就绪');
let realtimeClient = null;
let aiMessageId = null;
let aiMessageBuffer = '';
let statusTimer = null;

// 角色设置
const showRoleSheet = ref(false);
const currentRole = ref({ name: '知心伙伴 (暖暖)', value: 'warm', desc: '温柔体贴，善解人意' });
const showCustomPrompt = ref(false);
const customPromptText = ref('');

const roles = [
  { name: '知心伙伴 (暖暖)', value: 'warm', desc: '温柔体贴，善解人意' },
  { name: '理性导师 (智者)', value: 'rational', desc: '逻辑严密，一针见血' },
  { name: '自定义角色', value: 'custom', desc: '由你定义它的性格' }
];

const scrollToBottom = () => {
  nextTick(() => {
    if (scrollRef.value) {
      scrollRef.value.scrollTop = scrollRef.value.scrollHeight;
    }
  });
};

const stopVideoCall = async () => {
  if (statusTimer) {
    clearTimeout(statusTimer);
  }
  callStatus.value = '通话已结束';
  if (realtimeClient) {
    await realtimeClient.stop();
    realtimeClient = null;
  }
  videoActive.value = false;
  aiMessageId = null;
  aiMessageBuffer = '';
};

const showStatus = (message) => {
  callStatus.value = message;
  if (statusTimer) {
    clearTimeout(statusTimer);
  }
  statusTimer = setTimeout(() => {
    callStatus.value = videoActive.value ? '通话中' : '准备就绪';
  }, 3000);
};

onUnmounted(async () => {
  await stopVideoCall();
});

const onSelectRole = (item) => {
  currentRole.value = item;
  showRoleSheet.value = false;
  if (item.value === 'custom') {
    showCustomPrompt.value = true;
  } else {
    messages.value = [{ id: Date.now(), type: 'ai', content: `已切换为【${item.name}】模式。` }];
  }
};

const confirmCustomRole = () => {
  if (!customPromptText.value) return showToast('请输入角色设定');
  showCustomPrompt.value = false;
  messages.value = [{ id: Date.now(), type: 'ai', content: `已切换为自定义角色模式。` }];
};

onMounted(() => {
  if (route.query.mode === 'custom') {
    const { name, gender, constellation, personality, other } = route.query;
    
    // 构建 Prompt
    let prompt = `你现在扮演一个角色。`;
    if (name) prompt += `你的名字是${name}。`;
    if (gender) prompt += `性别：${gender}。`;
    if (constellation) prompt += `星座：${constellation}。`;
    if (personality) prompt += `性格特征：${personality}。`;
    if (other) prompt += `其他特征：${other}。`;
    prompt += `请一直保持这个设定与我对话。不要暴露你是AI。`;
    
    customPromptText.value = prompt;
    
    currentRole.value = { 
        name: name || '自定义角色', 
        value: 'custom', 
        desc: personality || '专属定制角色' 
    };
    
    // 更新初始问候语
    messages.value = [
        { 
            id: 1, 
            type: 'ai', 
            content: `你好！我是${name || '你的专属伴侣'}。${personality ? '（' + personality + '）' : ''}很高兴见到你。` 
        }
    ];
  }
});

const sendMessage = async () => {
  if (!inputText.value.trim()) return;
  if (loading.value) return;

  const content = inputText.value;
  inputText.value = '';
  
  messages.value.push({ id: Date.now(), type: 'user', content });
  scrollToBottom();

  loading.value = true;
  messages.value.push({ id: Date.now() + 1, type: 'ai', content: '...', loading: true });

  try {
    const res = await chatWithCompanion({
      message: content,
      role: currentRole.value.value,
      customPrompt: currentRole.value.value === 'custom' ? customPromptText.value : undefined
    });

    // Remove loading message
    messages.value.pop();

    if (res.code === 200) {
      messages.value.push({ id: Date.now() + 2, type: 'ai', content: res.data });
    } else {
      messages.value.push({ id: Date.now() + 2, type: 'ai', content: '抱歉，我稍微走神了，请再试一次。' });
    }
  } catch (e) {
    messages.value.pop();
    messages.value.push({ id: Date.now() + 2, type: 'ai', content: '网络连接异常。' });
  } finally {
    loading.value = false;
    scrollToBottom();
  }
};

const appendAIMessage = (content, done = false) => {
  if (!aiMessageId) {
    aiMessageId = Date.now();
    videoMessages.value.push({ id: aiMessageId, role: 'ai', content: '' });
  }
  aiMessageBuffer = `${aiMessageBuffer}${content}`;
  const target = videoMessages.value.find((entry) => entry.id === aiMessageId);
  if (target) {
    target.content = aiMessageBuffer;
  }
  if (done) {
    aiMessageId = null;
    aiMessageBuffer = '';
  }
};

const startVideoCall = async () => {
  const content = videoInput.value.trim();
  if (!content) {
    return showToast('请输入你想和视频数字人说的话');
  }
  if (callLoading.value) return;

  videoMessages.value.push({ id: Date.now(), role: 'user', content });
  videoInput.value = '';
  callLoading.value = true;
  await stopVideoCall();

  realtimeClient = new GLMRealtimeClient({
    urlFetcher: async () => {
      const result = await fetchRealtimeUrl();
      return result?.url;
    }
  });
  realtimeClient.on('status', showStatus);
  realtimeClient.on('error', (error) => {
    console.error(error);
    showStatus('通话出现异常');
  });
  realtimeClient.on('response.text.delta', (text) => {
    appendAIMessage(text || '');
  });
  realtimeClient.on('response.text.done', (text) => {
    appendAIMessage(text || '', true);
  });
  callStatus.value = '正在建立连接';

  try {
    await realtimeClient.start({ videoElement: localVideoRef.value });
    videoActive.value = true;
    showStatus('数字人已连接');
  } catch (error) {
    console.error(error);
    videoMessages.value.push({
      id: Date.now() + 1,
      role: 'ai',
      content: '视频通话连接失败，请检查权限。',
    });
  } finally {
    callLoading.value = false;
  }
};
</script>

<template>
  <div class="chat-container">
    <div class="header">
      <BackStatusBar title="AI 陪伴助手" />
      <div class="header-controls">
        <div class="mode-switch">
          <button
            v-for="modeOption in modes"
            :key="modeOption.id"
            :class="{ active: currentMode === modeOption.id }"
            @click="currentMode = modeOption.id"
          >
            {{ modeOption.label }}
          </button>
        </div>
        <div class="role-switch" @click="showRoleSheet = true">
          <span class="role-name">{{ currentRole.name.split(' ')[0] }}</span>
          <Icon name="arrow-down" />
        </div>
      </div>
    </div>

    <div v-if="currentMode === 'digital'" class="digital-mode">
      <div class="message-list" ref="scrollRef">
        <div 
          v-for="msg in messages" 
          :key="msg.id" 
          class="message-item"
          :class="{ 'user': msg.type === 'user', 'ai': msg.type === 'ai' }"
        >
          <div class="avatar" v-if="msg.type === 'ai'">
            <img src="https://api.dicebear.com/7.x/bottts/svg?seed=companion" />
          </div>
          <div class="bubble">
            <span v-if="!msg.loading">{{ msg.content }}</span>
            <div v-else class="typing-indicator">
              <span></span><span></span><span></span>
            </div>
          </div>
          <div class="avatar" v-if="msg.type === 'user'">
            <img src="https://api.dicebear.com/7.x/miniavs/svg?seed=user" />
          </div>
        </div>
      </div>

      <div class="input-area">
        <input 
          v-model="inputText" 
          type="text" 
          placeholder="想聊点什么..." 
          @keyup.enter="sendMessage"
        />
        <button @click="sendMessage" :disabled="loading || !inputText">发送</button>
      </div>
    </div>

    <div v-else class="video-mode">
      <div class="video-stage">
        <video ref="localVideoRef" autoplay playsinline muted></video>
        <div class="video-overlay" v-if="videoActive">
          <p>{{ callStatus }}</p>
          <button class="end-call" @click="stopVideoCall">结束通话</button>
        </div>
      </div>
      <div class="video-log">
        <div 
          class="video-message" 
          v-for="entry in videoMessages" 
          :key="entry.id" 
          :class="entry.role"
        >
          <div class="label">{{ entry.role === 'user' ? '我说' : '视频数字人' }}</div>
          <p>{{ entry.content }}</p>
        </div>
      </div>
      <div class="video-input-area">
        <input 
          v-model="videoInput" 
          type="text" 
          placeholder="告诉视频数字人你的心情"
          @keyup.enter="startVideoCall"
        />
        <button 
          @click="startVideoCall" 
          :disabled="callLoading || videoActive"
        >
          {{ callLoading ? '建立连接...' : videoActive ? '通话进行中' : '发起视频通话' }}
        </button>
      </div>
    </div>

    <!-- 角色选择 -->
    <van-action-sheet
      v-model:show="showRoleSheet"
      :actions="roles"
      description="选择陪伴你的角色"
      cancel-text="取消"
      close-on-click-action
      @select="onSelectRole"
    />

    <!-- 自定义角色弹窗 -->
    <van-dialog v-model:show="showCustomPrompt" title="自定义角色设定" show-cancel-button @confirm="confirmCustomRole">
      <div class="custom-prompt-input">
        <van-field
          v-model="customPromptText"
          rows="3"
          autosize
          type="textarea"
          placeholder="例如：你是一个傲娇的猫娘..."
        />
      </div>
    </van-dialog>
  </div>
</template>

<style scoped lang="scss">
.chat-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f7f8fa;
  overflow: hidden;

  .header {
    background: white;
    position: relative;
    padding-bottom: 10px;

    .header-controls {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-top: 4px;
      padding: 0 10px;
    }

    .mode-switch {
      display: flex;
      gap: 6px;

      button {
        padding: 4px 10px;
        border-radius: 999px;
        border: 1px solid #eee;
        background: #f5f5f5;
        font-size: 12px;
        color: #666;
        transition: all 0.2s;

        &.active {
          background: #ff7d00;
          color: #fff;
          border-color: transparent;
        }
      }
    }

    .role-switch {
      display: flex;
      align-items: center;
      gap: 4px;
      font-size: 13px;
      color: #666;
      background: #f0f0f0;
      padding: 4px 10px;
      border-radius: 12px;
    }
  }

  .digital-mode {
    flex: 1;
    display: flex;
    flex-direction: column;
    min-height: 0; // 让内部滚动区域正确分配高度

    .message-list {
      flex: 1;
      overflow-y: auto;
      padding: 15px;
      display: flex;
      flex-direction: column;
      gap: 15px;

    .message-item {
      display: flex;
      gap: 10px;
      max-width: 85%;
      
      &.ai {
        align-self: flex-start;
        .bubble {
          background: white;
          color: #333;
          border-top-left-radius: 2px;
        }
      }
      
      &.user {
        align-self: flex-end;
        flex-direction: row-reverse;
        .bubble {
          background: #ff7d00;
          color: white;
          border-top-right-radius: 2px;
        }
      }

      .avatar {
        width: 36px;
        height: 36px;
        flex-shrink: 0;
        img {
          width: 100%;
          height: 100%;
          border-radius: 50%;
          background: #ddd;
        }
      }

      .bubble {
        padding: 10px 14px;
        border-radius: 12px;
        font-size: 15px;
        line-height: 1.5;
        box-shadow: 0 1px 2px rgba(0,0,0,0.05);
        word-break: break-all;
      }
    }
    }

    .input-area {
      padding: 10px 15px;
      background: white;
      display: flex;
      gap: 10px;
      align-items: center;
      border-top: 1px solid #eee;

      input {
        flex: 1;
        height: 40px;
        border: none;
        background: #f5f5f5;
        border-radius: 20px;
        padding: 0 15px;
        font-size: 15px;
        &:focus {
          outline: none;
        }
      }

      button {
        width: 60px;
        height: 36px;
        border: none;
        background: #ff7d00;
        color: white;
        border-radius: 18px;
        font-size: 14px;
        font-weight: bold;
        &:disabled {
          opacity: 0.5;
        }
      }
    }
  }
}

.typing-indicator {
  display: flex;
  gap: 4px;
  span {
    width: 6px;
    height: 6px;
    background: #ccc;
    border-radius: 50%;
    animation: bounce 1.4s infinite ease-in-out both;
    &:nth-child(1) { animation-delay: -0.32s; }
    &:nth-child(2) { animation-delay: -0.16s; }
  }
}

.video-mode {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 10px 15px 0;

    .video-stage {
    position: relative;
    background: #000;
    border-radius: 20px;
    overflow: hidden;
    min-height: 220px;

    video {
      width: 100%;
      height: 220px;
      object-fit: cover;
      display: block;
    }

      .video-overlay {
      position: absolute;
      inset: 0;
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      text-align: center;
      color: rgba(255, 255, 255, 0.9);
      background: linear-gradient(180deg, rgba(0, 0, 0, 0.1), rgba(0, 0, 0, 0.65));
      padding: 20px;
      font-size: 14px;
      line-height: 1.5;
        gap: 12px;

        .end-call {
          border: none;
          border-radius: 999px;
          padding: 6px 18px;
          background: rgba(255, 77, 77, 0.9);
          color: white;
          font-size: 13px;
        }
    }
  }

  .video-log {
    margin-top: 12px;
    max-height: 240px;
    overflow-y: auto;
    display: flex;
    flex-direction: column;
    gap: 10px;

    .video-message {
      padding: 10px 14px;
      border-radius: 14px;
      background: #fff;
      box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);

      &.user {
        background: #ffefe8;
      }

      &.ai {
        background: #eef8ff;
      }

      .label {
        font-size: 11px;
        color: #999;
        margin-bottom: 4px;
      }

      p {
        margin: 0;
        font-size: 14px;
        color: #333;
      }
    }
  }

  .video-input-area {
    margin-top: auto;
    display: flex;
    align-items: center;
    gap: 10px;
    background: white;
    padding: 12px 15px;
    border-radius: 24px;
    border: 1px solid #eee;

    input {
      flex: 1;
      border: none;
      height: 40px;
      border-radius: 20px;
      background: #f5f5f5;
      padding: 0 14px;
      font-size: 14px;
      outline: none;
    }

    button {
      border: none;
      background: #ff7d00;
      color: #fff;
      border-radius: 999px;
      padding: 0 16px;
      height: 40px;
      font-size: 14px;
    }
  }
}
@keyframes bounce {
  0%, 80%, 100% { transform: scale(0); }
  40% { transform: scale(1); }
}

.custom-prompt-input {
  padding: 15px;
}
</style>
