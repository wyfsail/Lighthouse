<template>
  <div class="chat-page">
    <!-- 补充返回按钮，让标题栏布局对称 -->


    <section class="chat-area">
      <div class="bubble ai">
        <p>{{ chatContent || '与数字人聊聊你的日常，或直接发起视频通话，感受真实陪伴。' }}</p>
      </div>
    </section>

    <footer class="chat-footer">
      <div class="input-wrapper">
        <Input 
          class="wechat-input" 
          v-model:value="textInput" 
          placeholder="分享你的心情，我在这里听～" 
        />
        <button class="send-btn" @click="handleTextSend">
          <span>发送</span>
        </button>
      </div>
    </footer>

    <div v-if="videoActive" class="video-overlay">
      <div class="video-frame">
        <video ref="localVideoRef" class="local-video" autoplay playsinline muted />
        <div v-if="statusVisible" class="video-status">{{ callStatus }}</div>
      </div>
      <div class="video-controls">
        <button class="circle-btn" :class="{ active: isMuted }" @click="toggleMute">
          <Icon :name="isMuted ? 'mobile-voiceClose' : 'mobile-voice'" size="20" />
        </button>
        <button class="circle-btn hangup" @click="endVideo">
          <Icon name="mobile-stop" size="20" />
        </button>
        <button class="circle-btn" @click="switchCamera">
          <Icon name="mobile-switch" size="20" />
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import {ref, computed, onUnmounted} from 'vue';
import Icon from "@/components/global/Icon/index.vue";
import {Input} from "@/components/mobile/components";
import GLMRealtimeClient from "@/utils/realtimeClient.js";
import {fetchRealtimeUrl} from "@/api/aiRealtime.js";

const chatContent = ref('');
const textInput = ref('');
const isMuted = ref(false);
const videoActive = ref(false);
const statusVisible = ref(false);
const callStatus = ref('准备连接');
const callLoading = ref(false);
const localVideoRef = ref(null);
let realtimeClient = null;
let statusTimer = null;
let accumulatedText = '';

const tooltipText = computed(() => (videoActive.value ? '通话中，点击按钮结束' : '发起视频通话'));

const handleTextSend = () => {
  if (!textInput.value.trim()) return;
  chatContent.value = textInput.value.trim();
  textInput.value = '';
};

const showStatus = (message) => {
  callStatus.value = message;
  statusVisible.value = true;
  if (statusTimer) {
    clearTimeout(statusTimer);
  }
  statusTimer = setTimeout(() => {
    statusVisible.value = false;
  }, 3000);
};

const startVideoCall = async () => {
  if (callLoading.value || videoActive.value) return;
  callLoading.value = true;
  showStatus('连接中...');
  realtimeClient = new GLMRealtimeClient({
    urlFetcher: async () => {
      const result = await fetchRealtimeUrl();
      return result?.url;
    }
  });
  realtimeClient.on('text.delta', (delta) => {
    if (!delta) return;
    accumulatedText += delta;
    chatContent.value = accumulatedText;
  });
  realtimeClient.on('text.done', (text) => {
    if (text) {
      accumulatedText = `${accumulatedText}${text}`;
      chatContent.value = accumulatedText;
    }
  });
  realtimeClient.on('status', showStatus);
  realtimeClient.on('error', (error) => {
    console.error('realtime error', error);
    showStatus('通话异常，请稍后重试');
  });

  try {
    await realtimeClient.start({ videoElement: localVideoRef.value });
    videoActive.value = true;
    showStatus('数字人已连接');
  } catch (error) {
    console.error(error);
    showStatus('链接失败，请检查权限');
    if (realtimeClient) {
      await realtimeClient.stop();
    }
  } finally {
    callLoading.value = false;
  }
};

const endVideo = async () => {
  if (realtimeClient) {
    await realtimeClient.stop();
    realtimeClient = null;
  }
  videoActive.value = false;
  showStatus('通话已结束');
};

const toggleMute = () => {
  isMuted.value = !isMuted.value;
};

const switchCamera = () => {
  showStatus('切换摄像头');
};

onUnmounted(() => {
  if (realtimeClient) {
    realtimeClient.stop();
    realtimeClient = null;
  }
});
</script>

<style scoped lang="scss">
  // 核心：适配全屏，删除固定高度/最大高度限制
  .chat-page {
    min-height: 100vh; // 占满屏幕高度
    height: 100%; // 自适应屏幕
    background: linear-gradient(180deg, #f8f8ff 0%, #ffeef2 100%); // 渐变覆盖全屏
    display: flex;
    flex-direction: column;
    position: relative;
    padding: 0; // 删除外层padding，避免留白
    margin: 0; // 取消居中，占满屏幕
    border-radius: 0; // 取消圆角，适配全屏
    box-shadow: none; // 取消阴影
  }

  // 标题栏优化：对称布局，高度适配
  .chat-header {
    display: flex;
    align-items: center;
    justify-content: space-between; // 两端对齐，布局对称
    padding: 12px 16px; // 合理内边距
    height: auto; // 取消固定高度
    background: rgba(255, 255, 255, 0.8); // 半透明白底，增强层次感
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05); // 轻微阴影
  }

  .back-btn {
    width: 36px;
    height: 36px;
    border-radius: 50%;
    border: none;
    background: #f5f5f5;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    color: #333;
  }

  .header-title {
    font-size: 18px;
    font-weight: 600;
    color: #2f2f2f;
    margin: 0;
  }

  // 视频通话按钮优化：更精致的胶囊按钮
  .video-btn {
    width: auto;
    height: 36px; // 适度增高，更易点击
    padding: 0 16px;
    border-radius: 18px; // 胶囊圆角
    border: none;
    background: linear-gradient(135deg, #9f86ff, #6344ff); // 柔和紫渐变，适配心理类产品
    color: #fff;
    box-shadow: 0 4px 12px rgba(102, 68, 255, 0.2);
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    transition: all 0.2s ease;
    gap: 6px;
    font-size: 14px;
  }

  .video-btn.disabled {
    pointer-events: none;
    opacity: 0.5;
    background: #e0e0e0; // 禁用态浅灰，更柔和
  }

  .video-btn:hover {
    transform: translateY(-1px); // 轻微上移，更自然
    box-shadow: 0 6px 16px rgba(102, 68, 255, 0.3);
  }

  .video-btn-text {
    white-space: nowrap;
  }

  .tooltip {
    position: absolute;
    right: 88px; // 精准适配按钮位置
    top: 12px;
    padding: 4px 10px;
    border-radius: 999px;
    background: rgba(0, 0, 0, 0.7);
    color: #fff;
    font-size: 12px;
    z-index: 10;
  }

  // 聊天区域优化：合理间距，适配全屏
  .chat-area {
    flex: 1; // 占满剩余高度
    padding: 20px 16px;
    display: flex;
    justify-content: flex-start; // 左对齐，更符合聊天习惯
    align-items: flex-start;
    overflow-y: auto;
  }

  .bubble {
    padding: 16px 20px;
    border-radius: 20px 20px 20px 4px; // 聊天气泡圆角，更自然
    background: #fff;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
    max-width: 85%;
    font-size: 15px;
    color: #333;
  }

  // 底部输入区优化
  .chat-footer {
    padding: 12px 16px 20px; // 底部留足间距，适配手机底部
    background: rgba(255, 255, 255, 0.8);
  }

  .input-wrapper {
    display: flex;
    gap: 0; // 取消间距，让输入框和按钮无缝衔接
    align-items: center;
    border-radius: 20px; // 整体圆角
    overflow: hidden; // 裁剪内部元素圆角
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  }

  .wechat-input {
    flex: 1;
    border-radius: 0; // 取消单独圆角
    background: #fff;
    border: none; // 取消边框
    padding: 0 16px;
    height: 44px; // 增高输入框，更易输入
    font-size: 15px;
    color: #333;
    // 清除Input组件默认样式
    &:focus {
      outline: none;
      box-shadow: none;
    }
  }

  // 发送按钮优化：与视频按钮同色系，样式统一
  .send-btn {
    border: none;
    border-radius: 0; // 取消单独圆角
    padding: 0 20px;
    height: 44px; // 与输入框等高
    background: linear-gradient(135deg, #9f86ff, #6344ff);
    color: #fff;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    font-size: 15px;
    font-weight: 500;
    transition: background 0.2s ease;

    &:hover {
      background: linear-gradient(135deg, #8e76ee, #5436e0);
    }
  }

  // 视频弹窗样式优化
  .video-overlay {
    position: fixed;
    inset: 0;
    background: rgba(0, 0, 0, 0.8);
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    z-index: 20;
  }

  .video-frame {
    width: 100%;
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;
  }

  .local-video {
    width: 90%;
    height: 80%;
    border-radius: 20px;
    object-fit: cover;
    background: rgba(0, 0, 0, 0.2);
  }

  .video-status {
    position: absolute;
    top: 20px;
    right: 20px;
    padding: 6px 12px;
    border-radius: 12px;
    background: rgba(255, 255, 255, 0.2);
    color: #fff;
    font-size: 12px;
  }

  .video-controls {
    width: 100%;
    padding: 16px 20px 24px;
    display: flex;
    justify-content: center;
    gap: 24px;
    background: rgba(0, 0, 0, 0.4);
  }

  .circle-btn {
    width: 56px;
    height: 56px;
    border-radius: 50%;
    border: none;
    background: rgba(255, 255, 255, 0.15);
    color: #fff;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.3);
    transition: background 0.2s ease;

    &:hover {
      background: rgba(255, 255, 255, 0.25);
    }

    &.active {
      background: rgba(255, 80, 80, 0.3);
    }
  }

  .circle-btn.hangup {
    background: linear-gradient(135deg, #ff8a8a, #ff4d4d);

    &:hover {
      background: linear-gradient(135deg, #ff7878, #ff3333);
    }
  }
</style>




