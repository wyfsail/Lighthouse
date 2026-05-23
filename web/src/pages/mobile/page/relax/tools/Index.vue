<script setup>
import { ref, computed } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, showToast } from 'vant';

const currentTool = ref('bubble'); // bubble, draw, scratch, shake

// 捏泡泡膜相关
const bubbles = ref(Array.from({ length: 60 }, (_, i) => ({
  id: i,
  popped: false
})));

const poppedCount = ref(0);

const popBubble = (index) => {
  if (bubbles.value[index].popped) return;
  
  bubbles.value[index].popped = true;
  poppedCount.value++;
  
  // 播放音效（使用Web Audio API）
  playPopSound();
  
  // 全部捏完后重置
  if (poppedCount.value === bubbles.value.length) {
    setTimeout(() => {
      showToast({
        message: '太棒了！再来一轮？',
        icon: 'smile-o'
      });
      resetBubbles();
    }, 500);
  }
};

const resetBubbles = () => {
  bubbles.value.forEach(b => b.popped = false);
  poppedCount.value = 0;
};

const playPopSound = () => {
  try {
    const audioContext = new (window.AudioContext || window.webkitAudioContext)();
    const oscillator = audioContext.createOscillator();
    const gainNode = audioContext.createGain();
    
    oscillator.connect(gainNode);
    gainNode.connect(audioContext.destination);
    
    oscillator.type = 'sine';
    oscillator.frequency.setValueAtTime(800, audioContext.currentTime);
    oscillator.frequency.exponentialRampToValueAtTime(400, audioContext.currentTime + 0.05);
    
    gainNode.gain.setValueAtTime(0.3, audioContext.currentTime);
    gainNode.gain.exponentialRampToValueAtTime(0.01, audioContext.currentTime + 0.05);
    
    oscillator.start();
    oscillator.stop(audioContext.currentTime + 0.05);
  } catch (e) {
    console.error('Audio playback failed:', e);
  }
};

// 涂鸦板相关
const canvasRef = ref(null);
const isDrawing = ref(false);
const currentColor = ref('#ff6b6b');
const brushSize = ref(3);
const showColorPicker = ref(false);

const colors = ['#ff6b6b', '#4ecdc4', '#45b7d1', '#f9ca24', '#6c5ce7', '#a29bfe', '#fd79a8', '#fdcb6e'];

let ctx = null;
let lastX = 0;
let lastY = 0;

const initCanvas = () => {
  if (!canvasRef.value) return;
  
  const canvas = canvasRef.value;
  const rect = canvas.getBoundingClientRect();
  canvas.width = rect.width;
  canvas.height = rect.height;
  
  ctx = canvas.getContext('2d');
  ctx.lineCap = 'round';
  ctx.lineJoin = 'round';
};

const startDrawing = (e) => {
  isDrawing.value = true;
  const rect = canvasRef.value.getBoundingClientRect();
  
  if (e.touches) {
    lastX = e.touches[0].clientX - rect.left;
    lastY = e.touches[0].clientY - rect.top;
  } else {
    lastX = e.clientX - rect.left;
    lastY = e.clientY - rect.top;
  }
};

const draw = (e) => {
  if (!isDrawing.value || !ctx) return;
  
  e.preventDefault();
  
  const rect = canvasRef.value.getBoundingClientRect();
  let currentX, currentY;
  
  if (e.touches) {
    currentX = e.touches[0].clientX - rect.left;
    currentY = e.touches[0].clientY - rect.top;
  } else {
    currentX = e.clientX - rect.left;
    currentY = e.clientY - rect.top;
  }
  
  ctx.strokeStyle = currentColor.value;
  ctx.lineWidth = brushSize.value;
  
  ctx.beginPath();
  ctx.moveTo(lastX, lastY);
  ctx.lineTo(currentX, currentY);
  ctx.stroke();
  
  lastX = currentX;
  lastY = currentY;
};

const stopDrawing = () => {
  isDrawing.value = false;
};

const clearCanvas = () => {
  if (!ctx || !canvasRef.value) return;
  ctx.clearRect(0, 0, canvasRef.value.width, canvasRef.value.height);
  showToast('画板已清空');
};

// 刮刮卡相关
const scratchCanvas = ref(null);
const isScratchingRef = ref(false);
const scratchProgress = ref(0);
const prizeText = ref('');
const prizes = ['好运连连 🍀', '心想事成 ✨', '万事如意 🎉', '福星高照 ⭐', '平安喜乐 💫'];

let scratchCtx = null;

const initScratchCard = () => {
  if (!scratchCanvas.value) return;
  
  const canvas = scratchCanvas.value;
  const rect = canvas.getBoundingClientRect();
  canvas.width = rect.width;
  canvas.height = rect.height;
  
  scratchCtx = canvas.getContext('2d');
  
  // 绘制涂层
  scratchCtx.fillStyle = '#c0c0c0';
  scratchCtx.fillRect(0, 0, canvas.width, canvas.height);
  
  // 添加纹理
  scratchCtx.fillStyle = '#a0a0a0';
  for (let i = 0; i < 100; i++) {
    scratchCtx.fillRect(Math.random() * canvas.width, Math.random() * canvas.height, 2, 2);
  }
  
  scratchCtx.globalCompositeOperation = 'destination-out';
  
  // 随机奖品
  prizeText.value = prizes[Math.floor(Math.random() * prizes.length)];
  scratchProgress.value = 0;
};

const startScratching = (e) => {
  isScratchingRef.value = true;
  scratch(e);
};

const scratch = (e) => {
  if (!isScratchingRef.value || !scratchCtx) return;
  
  e.preventDefault();
  
  const rect = scratchCanvas.value.getBoundingClientRect();
  let x, y;
  
  if (e.touches) {
    x = e.touches[0].clientX - rect.left;
    y = e.touches[0].clientY - rect.top;
  } else {
    x = e.clientX - rect.left;
    y = e.clientY - rect.top;
  }
  
  scratchCtx.beginPath();
  scratchCtx.arc(x, y, 20, 0, 2 * Math.PI);
  scratchCtx.fill();
  
  // 计算刮开面积
  calculateScratchProgress();
};

const stopScratching = () => {
  isScratchingRef.value = false;
};

const calculateScratchProgress = () => {
  if (!scratchCanvas.value) return;
  
  const canvas = scratchCanvas.value;
  const imageData = scratchCtx.getImageData(0, 0, canvas.width, canvas.height);
  const pixels = imageData.data;
  
  let transparent = 0;
  for (let i = 0; i < pixels.length; i += 4) {
    if (pixels[i + 3] < 128) {
      transparent++;
    }
  }
  
  scratchProgress.value = Math.round((transparent / (pixels.length / 4)) * 100);
  
  if (scratchProgress.value > 70) {
    setTimeout(() => {
      showToast({
        message: `恭喜获得：${prizeText.value}`,
        icon: 'success',
        duration: 3000
      });
    }, 300);
  }
};

const resetScratchCard = () => {
  initScratchCard();
};

// 摇一摇相关
const shakeCount = ref(0);
const shakeResult = ref('');
const isShaking = ref(false);
const shakeAnimating = ref(false);

let lastShake = Date.now();
let shakeLastX = 0, shakeLastY = 0, shakeLastZ = 0;

const startShakeDetection = () => {
  if (typeof DeviceMotionEvent.requestPermission === 'function') {
    DeviceMotionEvent.requestPermission()
      .then(permissionState => {
        if (permissionState === 'granted') {
          window.addEventListener('devicemotion', handleShake);
          showToast('摇一摇已启动');
        }
      })
      .catch(console.error);
  } else {
    window.addEventListener('devicemotion', handleShake);
    showToast('摇一摇已启动');
  }
};

const handleShake = (e) => {
  const current = Date.now();
  if ((current - lastShake) < 100) return;
  
  const deltaTime = current - lastShake;
  lastShake = current;
  
  const acceleration = e.accelerationIncludingGravity;
  if (!acceleration) return;
  
  const x = acceleration.x || 0;
  const y = acceleration.y || 0;
  const z = acceleration.z || 0;
  
  const deltaX = Math.abs(x - shakeLastX);
  const deltaY = Math.abs(y - shakeLastY);
  const deltaZ = Math.abs(z - shakeLastZ);
  
  shakeLastX = x;
  shakeLastY = y;
  shakeLastZ = z;
  
  const speed = (deltaX + deltaY + deltaZ) / deltaTime * 10000;
  
  if (speed > 3000) {
    onShake();
  }
};

const onShake = () => {
  if (isShaking.value) return;
  
  isShaking.value = true;
  shakeAnimating.value = true;
  shakeCount.value++;
  
  // 模拟随机结果
  const results = [
    '今天适合休息 😴',
    '去做你想做的事 ✨',
    '保持好心情 😊',
    '要多喝水哦 💧',
    '运气爆棚的一天 🍀',
    '适合吃点好吃的 🍰',
    '今天会有好运 🎉',
    '保持微笑 😄'
  ];
  
  setTimeout(() => {
    shakeResult.value = results[Math.floor(Math.random() * results.length)];
    shakeAnimating.value = false;
    isShaking.value = false;
  }, 1000);
};

const stopShakeDetection = () => {
  window.removeEventListener('devicemotion', handleShake);
};

// 工具切换
const switchTool = (tool) => {
  currentTool.value = tool;
  
  if (tool === 'draw') {
    setTimeout(initCanvas, 100);
  } else if (tool === 'scratch') {
    setTimeout(initScratchCard, 100);
  } else if (tool === 'shake') {
    startShakeDetection();
  } else {
    stopShakeDetection();
  }
};

const progress = computed(() => {
  if (currentTool.value === 'bubble') {
    return Math.round((poppedCount.value / bubbles.value.length) * 100);
  } else if (currentTool.value === 'scratch') {
    return scratchProgress.value;
  }
  return 0;
});
</script>

<template>
  <div class="tools-container">
    <BackStatusBar title="解压百宝箱" />
    
    <!-- 工具选择器 -->
    <div class="tool-selector">
      <div 
        class="tool-item" 
        :class="{ active: currentTool === 'bubble' }"
        @click="switchTool('bubble')"
      >
        <div class="icon">🫧</div>
        <span>捏泡泡</span>
      </div>
      
      <div 
        class="tool-item" 
        :class="{ active: currentTool === 'draw' }"
        @click="switchTool('draw')"
      >
        <div class="icon">🎨</div>
        <span>涂鸦板</span>
      </div>
      
      <div 
        class="tool-item" 
        :class="{ active: currentTool === 'scratch' }"
        @click="switchTool('scratch')"
      >
        <div class="icon">🎫</div>
        <span>刮刮卡</span>
      </div>
      
      <div 
        class="tool-item" 
        :class="{ active: currentTool === 'shake' }"
        @click="switchTool('shake')"
      >
        <div class="icon">📱</div>
        <span>摇一摇</span>
      </div>
    </div>
    
    <!-- 捏泡泡膜 -->
    <div v-if="currentTool === 'bubble'" class="bubble-wrap-area">
      <div class="progress-info">
        <span>已捏爆: {{ poppedCount }}/{{ bubbles.length }}</span>
        <van-progress 
          :percentage="progress" 
          :show-pivot="false"
          color="linear-gradient(to right, #ff6b6b, #4ecdc4)"
          stroke-width="8"
        />
      </div>
      
      <div class="bubble-grid">
        <div 
          v-for="bubble in bubbles" 
          :key="bubble.id"
          class="bubble"
          :class="{ popped: bubble.popped }"
          @click="popBubble(bubble.id)"
        >
          <div class="bubble-inner"></div>
        </div>
      </div>
      
      <van-button type="primary" block round @click="resetBubbles" class="reset-btn">
        重新开始
      </van-button>
    </div>
    
    <!-- 涂鸦板 -->
    <div v-if="currentTool === 'draw'" class="draw-area">
      <div class="draw-toolbar">
        <div class="color-picker">
          <div 
            v-for="color in colors" 
            :key="color"
            class="color-item"
            :class="{ active: currentColor === color }"
            :style="{ background: color }"
            @click="currentColor = color"
          ></div>
        </div>
        
        <div class="brush-size">
          <Icon name="brush-o" />
          <input 
            type="range" 
            v-model="brushSize" 
            min="1" 
            max="20" 
            class="slider"
          />
        </div>
        
        <van-button size="small" type="danger" plain @click="clearCanvas">
          清空
        </van-button>
      </div>
      
      <canvas 
        ref="canvasRef"
        class="draw-canvas"
        @mousedown="startDrawing"
        @mousemove="draw"
        @mouseup="stopDrawing"
        @mouseleave="stopDrawing"
        @touchstart="startDrawing"
        @touchmove="draw"
        @touchend="stopDrawing"
      ></canvas>
      
      <div class="draw-hint">
        用手指随意涂鸦，释放你的创意 ✨
      </div>
    </div>
    
    <!-- 刮刮卡 -->
    <div v-if="currentTool === 'scratch'" class="scratch-area">
      <div class="progress-info">
        <span>刮开进度: {{ scratchProgress }}%</span>
        <van-progress 
          :percentage="scratchProgress" 
          :show-pivot="false"
          color="linear-gradient(to right, #ffd93d, #ff6b6b)"
          stroke-width="8"
        />
      </div>
      
      <div class="scratch-card">
        <div class="prize-text">{{ prizeText }}</div>
        <canvas 
          ref="scratchCanvas"
          class="scratch-canvas"
          @mousedown="startScratching"
          @mousemove="scratch"
          @mouseup="stopScratching"
          @mouseleave="stopScratching"
          @touchstart="startScratching"
          @touchmove="scratch"
          @touchend="stopScratching"
        ></canvas>
      </div>
      
      <van-button type="primary" block round @click="resetScratchCard" class="reset-btn">
        再来一张
      </van-button>
    </div>
    
    <!-- 摇一摇 -->
    <div v-if="currentTool === 'shake'" class="shake-area">
      <div class="shake-icon" :class="{ shaking: shakeAnimating }">
        📱
      </div>
      
      <h3>摇一摇</h3>
      <p class="hint">用力摇晃手机，看看会得到什么</p>
      
      <div class="shake-result" v-if="shakeResult">
        <div class="result-text">{{ shakeResult }}</div>
      </div>
      
      <div class="shake-count">
        已摇{{ shakeCount }}次
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.tools-container {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 30px;
  
  .tool-selector {
    display: flex;
    justify-content: space-around;
    padding: 15px;
    background: white;
    margin-bottom: 15px;
    box-shadow: 0 2px 8px rgba(0,0,0,0.05);
    
    .tool-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      gap: 8px;
      padding: 12px 15px;
      border-radius: 12px;
      transition: all 0.3s;
      cursor: pointer;
      
      .icon {
        font-size: 30px;
        transition: transform 0.3s;
      }
      
      span {
        font-size: 12px;
        color: #666;
        font-weight: 500;
      }
      
      &.active {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        
        .icon {
          transform: scale(1.1);
        }
        
        span {
          color: white;
        }
      }
    }
  }
  
  .progress-info {
    margin: 15px;
    padding: 15px;
    background: white;
    border-radius: 12px;
    
    span {
      display: block;
      font-size: 14px;
      color: #666;
      margin-bottom: 10px;
    }
  }
  
  // 捏泡泡膜
  .bubble-wrap-area {
    .bubble-grid {
      display: grid;
      grid-template-columns: repeat(6, 1fr);
      gap: 8px;
      padding: 15px;
      background: white;
      margin: 0 15px 15px;
      border-radius: 12px;
      
      .bubble {
        aspect-ratio: 1;
        padding: 4px;
        cursor: pointer;
        
        .bubble-inner {
          width: 100%;
          height: 100%;
          border-radius: 50%;
          background: radial-gradient(circle at 30% 30%, rgba(255, 255, 255, 0.8), #4ecdc4);
          box-shadow: inset 0 -3px 5px rgba(0,0,0,0.1), 0 3px 8px rgba(78, 205, 196, 0.3);
          transition: all 0.15s;
          
          &:active {
            transform: scale(0.95);
          }
        }
        
        &.popped {
          .bubble-inner {
            background: #f0f0f0;
            box-shadow: none;
            transform: scale(0.7);
            opacity: 0.3;
          }
        }
      }
    }
    
    .reset-btn {
      margin: 0 15px;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      border: none;
    }
  }
  
  // 涂鸦板
  .draw-area {
    .draw-toolbar {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 15px;
      background: white;
      margin: 0 15px 15px;
      border-radius: 12px;
      gap: 15px;
      
      .color-picker {
        display: flex;
        gap: 8px;
        flex: 1;
        overflow-x: auto;
        
        .color-item {
          width: 30px;
          height: 30px;
          border-radius: 50%;
          cursor: pointer;
          transition: transform 0.2s;
          border: 2px solid transparent;
          
          &.active {
            transform: scale(1.2);
            border-color: #333;
          }
        }
      }
      
      .brush-size {
        display: flex;
        align-items: center;
        gap: 8px;
        
        .slider {
          width: 60px;
        }
      }
    }
    
    .draw-canvas {
      width: calc(100% - 30px);
      height: 400px;
      margin: 0 15px 15px;
      background: white;
      border-radius: 12px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.05);
      touch-action: none;
    }
    
    .draw-hint {
      text-align: center;
      font-size: 13px;
      color: #999;
      padding: 0 15px;
    }
  }
  
  // 刮刮卡
  .scratch-area {
    .scratch-card {
      position: relative;
      width: calc(100% - 30px);
      height: 300px;
      margin: 0 15px 15px;
      background: linear-gradient(135deg, #ffd93d 0%, #ff6b6b 100%);
      border-radius: 12px;
      overflow: hidden;
      box-shadow: 0 4px 15px rgba(255, 107, 107, 0.3);
      
      .prize-text {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        font-size: 32px;
        font-weight: bold;
        color: white;
        text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
        z-index: 1;
      }
      
      .scratch-canvas {
        position: absolute;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        z-index: 2;
        touch-action: none;
      }
    }
    
    .reset-btn {
      margin: 0 15px;
      background: linear-gradient(135deg, #ffd93d 0%, #ff6b6b 100%);
      border: none;
    }
  }
  
  // 摇一摇
  .shake-area {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 60px 30px;
    
    .shake-icon {
      font-size: 80px;
      margin-bottom: 30px;
      
      &.shaking {
        animation: shake 0.5s ease-in-out;
      }
    }
    
    h3 {
      margin: 0 0 10px;
      font-size: 24px;
      color: #333;
    }
    
    .hint {
      margin: 0 0 30px;
      font-size: 14px;
      color: #999;
      text-align: center;
    }
    
    .shake-result {
      padding: 30px;
      background: white;
      border-radius: 16px;
      box-shadow: 0 4px 15px rgba(0,0,0,0.1);
      margin-bottom: 30px;
      animation: fadeIn 0.5s ease;
      
      .result-text {
        font-size: 24px;
        font-weight: bold;
        color: #667eea;
        text-align: center;
      }
    }
    
    .shake-count {
      font-size: 13px;
      color: #999;
    }
  }
}

@keyframes shake {
  0%, 100% {
    transform: translateX(0) rotate(0deg);
  }
  25% {
    transform: translateX(-10px) rotate(-5deg);
  }
  75% {
    transform: translateX(10px) rotate(5deg);
  }
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>

