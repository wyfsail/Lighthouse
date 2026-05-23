<template>
    <div class="chat-container">
        <BackStatusBar title="AI 心理咨询师" />
        <!-- 聊天记录区域 -->
        <div class="chat-messages" ref="messageContainer">
            <div v-for="(message, index) in historyList" :key="index"
                :class="['message', message.role === 'user' ? 'user-message' : 'ai-message']">
                <!-- 头像 -->
                <div class="avatar">
                    <img
                        :src="message.role === 'user' ? (store.user.avatar || defaultAvatar) : AIAvatar"
                        :alt="message.role"
                        @error="(e) => e.target.src = defaultAvatar"
                    >
                </div>
                <!-- 消息内容 -->
                <div class="message-content">
                    {{ message.content }}
                </div>
            </div>

            <!-- 加载动画 -->
            <div v-if="load" class="message ai-message">
                <div class="avatar">
                    <img :src="AIAvatar" alt="ai">
                </div>
                <div class="message-content loading">
                    <span></span>
                    <span></span>
                    <span></span>
                </div>
            </div>
        </div>

        <!-- 输入区域 -->
        <div class="input-area">
            <div class="input-box">
                <textarea class="textarea" v-model="inputMessage" placeholder="请输入消息..." @keypress.enter.prevent="handleSend"></textarea>
                <button :disabled="load" @click="handleSend" style="height: 40px">
                    {{ load ? '发送中...' : '发送' }}
                </button>
            </div>
        </div>
    </div>
</template>

<script setup>
import {ref, onMounted, nextTick, onUnmounted} from 'vue'
import {useDataStore} from "@/stores/index.js";
import AIAvatar from "@/assets/images/computer/avatar.png"
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {http} from "@/utils/http.js";

const store=useDataStore()
const defaultAvatar = AIAvatar;
const inputMessage = ref('')
const messageContainer = ref(null)
const load = ref(false)
const historyList = ref([])

// 发送消息
const handleSend = async () => {
    if (!inputMessage.value.trim() || load.value) return
    const content = inputMessage.value
    
    // 用户消息上屏
    historyList.value.push({
        role: "user",
        content: content
    })

    // 清空输入框
    inputMessage.value = ''
    load.value = true

    // 滚动到底部
    await nextTick()
    scrollToBottom()
    
    // 调用后端接口
    http.get("/ai/data/psychologist", { content: content }).then(res => {
        historyList.value.push({
            role: "assistant",
            content: res.data
        })
        load.value = false
        nextTick(() => scrollToBottom())
    }).catch(err => {
        historyList.value.push({
            role: "assistant",
            content: "抱歉，我暂时无法回应，请稍后再试。"
        })
        load.value = false
        nextTick(() => scrollToBottom())
    })
}

// 滚动到底部
const scrollToBottom = () => {
    const container = messageContainer.value
    if (container) {
        container.scrollTop = container.scrollHeight
    }
}

onMounted(() => {
    scrollToBottom()
    historyList.value.push({
        "role":"assistant",
        "content":"您好，我是您的专属AI心理咨询师。如果您有任何烦恼或困惑，都可以和我说，我会用心倾听并为您提供帮助。"
    })
})
</script>

<style scoped>
.chat-container {
    height: calc(100vh - 50px);
    display: flex;
    flex-direction: column;
    background-color: #f5f5f5;
}

.chat-messages {
    flex: 1;
    overflow-y: auto;
    padding: 16px;
}

.message {
    margin-bottom: 16px;
    display: flex;
    align-items: flex-start;
    gap: 8px;
}

.avatar {
    width: 40px;
    height: 40px;
    border-radius: 50%;
    overflow: hidden;
    flex-shrink: 0;
}

.avatar img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.message-content {
    max-width: calc(70% - 48px);
    padding: 12px;
    border-radius: 8px;
    word-break: break-word;
}

.user-message {
    flex-direction: row-reverse;
}

.user-message .message-content {
    background-color: #007AFF;
    color: white;
}

.ai-message .message-content {
    background-color: white;
    color: #333;
}

.loading {
    display: flex;
    gap: 4px;
    padding: 16px !important;
    min-width: 60px;
}

.loading span {
    display: inline-block;
    width: 8px;
    height: 8px;
    background-color: #999;
    border-radius: 50%;
    animation: bounce 1.4s infinite ease-in-out both;
}

.loading span:nth-child(1) {
    animation-delay: -0.32s;
}

.loading span:nth-child(2) {
    animation-delay: -0.16s;
}

@keyframes bounce {

    0%,
    80%,
    100% {
        transform: scale(0);
    }

    40% {
        transform: scale(1.0);
    }
}

.input-area {
    padding: 16px;
    background-color: white;
    border-top: 1px solid #eee;
}

.input-box {
    display: flex;
    align-items: center;
    gap: 8px;
}

textarea {
    flex: 1;
    height: 30px;
    padding: 8px;
    border: 1px solid #ddd;
    border-radius: 4px;
    resize: none;
}

button {
    padding: 0 20px;
    background-color: #007AFF;
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
}

button:disabled {
    background-color: #ccc;
}
</style>