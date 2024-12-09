<script setup>
import { ref, nextTick } from 'vue'
import { start, outPutValue } from '@/utils/IflytekBigModel.js' // 假设上述代码保存在这个路径
import {useDataStore} from "@/stores/index.js";
import AVATAR from "@/assets/images/computer/avatar.png"
import PEOPLE from "@/assets/images/global/people.png"

const store=useDataStore()
const inputValue = ref('')
const messageList = ref([
  {
    role: 'assistant',
    content: '你好！我是你的智能客服，请问有什么可以帮助您？'
  }
])
const loading = ref(false)
const messageContainer = ref(null)

const handleSend = async () => {
  if (!inputValue.value.trim()) return

  // 添加用户消息
  messageList.value.push({
    role: 'user',
    content: inputValue.value
  })

  loading.value = true
  // 清空上一次的回复
  outPutValue.value = ''

  // 发送消息
  start({
    data: inputValue.value
  })

  // 创建新的助手消息占位
  messageList.value.push({
    role: 'assistant',
    content: ''
  })

  // 监听响应
  const checkResponse = setInterval(() => {
    if (outPutValue.value) {
      // 更新最后一条消息的内容
      messageList.value[messageList.value.length - 1].content = outPutValue.value

      // 滚动到底部
      nextTick(() => {
        scrollToBottom()
      })
    }

    // 当响应停止时
    if (!loading.value) {
      clearInterval(checkResponse)
    }
  }, 100)

  inputValue.value = ''
}

const scrollToBottom = () => {
  if (messageContainer.value) {
    messageContainer.value.scrollTop = messageContainer.value.scrollHeight
  }
}

// 监听 Enter 键
const handleKeypress = (e) => {
  if (e.key === 'Enter' && !e.shiftKey) {
    e.preventDefault()
    handleSend()
  }
}
</script>

<template>
  <div class="spark-dialog">
    <div class="chat-container">
      <!-- 消息列表 -->
      <div class="message-list" ref="messageContainer">
        <div
            v-for="(message, index) in messageList"
            :key="index"
            :class="['message', message.role]"
        >
          <div class="avatar">
            <img :src="message.role === 'assistant' ? PEOPLE : AVATAR" alt="avatar">
          </div>
          <div class="content">
            <div class="bubble">
              {{ message.content }}
              <span v-if="index === messageList.length - 1 && loading" class="cursor">|</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 输入区域 -->
      <div class="input-area">
        <div class="input-wrapper">
          <a-textarea
              v-model="inputValue"
              :disabled="loading"
              placeholder="输入您的问题..."
              :auto-size="{ minRows: 1, maxRows: 4 }"
              @keypress="handleKeypress"
          />
          <a-button
              type="primary"
              :loading="loading"
              @click="handleSend"
              :disabled="!inputValue.trim()"
          >
            发送
          </a-button>
        </div>
        <div class="tips">
          按 Enter 发送，Shift + Enter 换行
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.spark-dialog {
  border-radius: 10px;
  width: 100%;
  height: 100%;
  background: #fff;
  display: flex;
  flex-direction: column;
}

.chat-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
}

.message-list {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #f5f6f7;

  .message {
    display: flex;
    margin-bottom: 20px;
    gap: 12px;

    .avatar {
      width: 40px;
      height: 40px;
      border-radius: 50%;
      overflow: hidden;
      flex-shrink: 0;

      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
      }
    }

    .content {
      max-width: 80%;

      .bubble {
        padding: 12px 16px;
        background: #fff;
        border-radius: 12px;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        line-height: 1.6;
        white-space: pre-wrap;
      }
    }

    &.user {
      flex-direction: row-reverse;

      .bubble {
        background: var(--color-primary);
        color: #fff;
      }
    }
  }
}

.input-area {
  padding: 20px;
  border-top: 1px solid var(--color-border);
  background: #fff;

  .input-wrapper {
    display: flex;
    gap: 12px;

    :deep(.arco-textarea) {
      flex: 1;
    }
  }

  .tips {
    margin-top: 8px;
    font-size: 12px;
    color: var(--color-text-3);
    text-align: right;
  }
}

.cursor {
  animation: blink 1s infinite;
}

@keyframes blink {
  0%, 100% { opacity: 1; }
  50% { opacity: 0; }
}
</style>