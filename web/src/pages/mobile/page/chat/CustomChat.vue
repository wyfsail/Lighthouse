<script setup>
import { ref, nextTick, onMounted, watch } from 'vue';
import { chatWithCompanion } from "@/api/chat.js";
import { useDataStore } from "@/stores/index.js";
import defaultAvatar from "@/assets/images/computer/avatar.png";

const store = useDataStore();

const props = defineProps({
  character: {
    type: Object,
    required: true
  }
});

const messages = ref([
  { id: 1, type: 'ai', content: `你好！我是${props.character.name}。` }
]);

const inputText = ref('');
const loading = ref(false);
const scrollRef = ref(null);

// 初始化 Prompt
const prompt = ref('');

onMounted(() => {
  if (props.character.prompt) {
    prompt.value = props.character.prompt;
    messages.value[0].content = `你好！我是${props.character.name}。${props.character.personality || ''}`;
  }
});

const scrollToBottom = () => {
  nextTick(() => {
    if (scrollRef.value) {
      scrollRef.value.scrollTop = scrollRef.value.scrollHeight;
    }
  });
};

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
      role: 'custom',
      customPrompt: prompt.value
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
</script>

<template>
  <div class="custom-chat-container">
    <div class="message-list" ref="scrollRef">
      <div 
        v-for="msg in messages" 
        :key="msg.id" 
        class="message-item"
        :class="{ 'user': msg.type === 'user', 'ai': msg.type === 'ai' }"
      >
        <div class="avatar" v-if="msg.type === 'ai'">
           <img :src="character.url || 'https://api.dicebear.com/7.x/bottts/svg?seed=' + character.name" />
        </div>
        <div class="bubble">
          <span v-if="!msg.loading">{{ msg.content }}</span>
          <div v-else class="typing-indicator">
            <span></span><span></span><span></span>
          </div>
        </div>
        <div class="avatar" v-if="msg.type === 'user'">
           <img :src="store.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" />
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
</template>

<style scoped lang="scss">
.custom-chat-container {
  height: 100%;
  display: flex;
  flex-direction: column;
  background-color: #f7f8fa;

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

@keyframes bounce {
  0%, 80%, 100% { transform: scale(0); }
  40% { transform: scale(1); }
}
</style>
