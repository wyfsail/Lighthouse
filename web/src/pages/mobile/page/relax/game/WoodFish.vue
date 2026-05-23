<script setup>
import { ref, onMounted, watch } from 'vue';
import { showToast } from 'vant';
import { useRouter } from 'vue-router';

const router = useRouter();
const emit = defineEmits(['back']);
const count = ref(0);
const merits = ref([]); 
const showZenText = ref(false);
const zenText = ref('');

// 禅语库
const zenQuotes = [
  "心若冰清，天塌不惊。",
  "一念放下，万般自在。",
  "凡所有相，皆是虚妄。",
  "应无所住，而生其心。",
  "本来无一物，何处惹尘埃。",
  "行到水穷处，坐看云起时。",
  "心安即是归处。",
  "万物皆有裂痕，那是光照进来的地方。"
];

// 音效引擎 (Web Audio API)
const audioContext = new (window.AudioContext || window.webkitAudioContext)();

const playWoodFishSound = () => {
  if (audioContext.state === 'suspended') {
    audioContext.resume();
  }
  
  const oscillator = audioContext.createOscillator();
  const gainNode = audioContext.createGain();
  
  oscillator.connect(gainNode);
  gainNode.connect(audioContext.destination);
  
  // 模拟木鱼声音：短促的低频正弦波/方波，快速衰减
  oscillator.type = 'sine';
  oscillator.frequency.setValueAtTime(800, audioContext.currentTime); // 初始频率
  oscillator.frequency.exponentialRampToValueAtTime(100, audioContext.currentTime + 0.1); // 频率快速下降
  
  gainNode.gain.setValueAtTime(1, audioContext.currentTime);
  gainNode.gain.exponentialRampToValueAtTime(0.01, audioContext.currentTime + 0.1); // 音量快速衰减
  
  oscillator.start();
  oscillator.stop(audioContext.currentTime + 0.1);
};

onMounted(() => {
  const saved = localStorage.getItem('merit_count');
  if (saved) count.value = parseInt(saved);
});

// 防抖写入 LocalStorage
let saveTimeout = null;
watch(count, (newVal) => {
  if (saveTimeout) clearTimeout(saveTimeout);
  saveTimeout = setTimeout(() => {
      localStorage.setItem('merit_count', newVal);
  }, 1000); // 1秒后写入，避免高频 IO
  
  // 每敲击 10 次，显示一句禅语
  if (newVal > 0 && newVal % 10 === 0) {
    showZenQuote();
  }
});

const showZenQuote = () => {
  zenText.value = zenQuotes[Math.floor(Math.random() * zenQuotes.length)];
  showZenText.value = true;
  setTimeout(() => {
    showZenText.value = false;
  }, 3000);
};

let lastTap = 0;
const addMerit = (e) => {
  const now = Date.now();
  if (now - lastTap < 120) return; // 简单节流，避免过快点击
  lastTap = now;
  count.value++;
  
  // 播放合成音效
  try {
    playWoodFishSound();
  } catch (err) {
      console.error(err);
  }

  const id = Date.now();
  // 如果是点击事件，使用点击位置；如果是自动触发或键盘，使用中心位置
  const x = e && e.clientX ? e.clientX : window.innerWidth / 2;
  const y = e && e.clientY ? e.clientY : window.innerHeight / 2;
  
  merits.value.push({
    id,
    x: x, 
    y: y - 50, 
    opacity: 1
  });

  setTimeout(() => {
    merits.value = merits.value.filter(m => m.id !== id);
  }, 1000);
};

const goBack = () => {
  emit('back');
  router.back();
};
</script>

<template>
  <div class="game-container" @click="addMerit">
    <div class="custom-header">
      <div class="back-btn" @click.stop="goBack">
        <van-icon name="arrow-left" /> 返回
      </div>
      <div class="title">电子木鱼</div>
      <div class="placeholder"></div>
    </div>
    
    <div class="merit-counter">
      <div class="label">当前功德</div>
      <div class="count">{{ count }}</div>
    </div>

    <!-- 禅语展示区 -->
    <transition name="fade">
      <div v-if="showZenText" class="zen-quote">
        {{ zenText }}
      </div>
    </transition>

    <div class="woodfish-area">
      <div class="woodfish-img" @click.stop="addMerit">
        <div class="fish-icon">🐟</div>
        <!-- 简单的敲击动画效果通过 CSS active 实现 -->
        <div class="stick-icon">🥢</div>
      </div>
      <p class="hint">点击屏幕 积攒功德 (可用于打地鼠消耗)</p>
    </div>

    <div 
      v-for="merit in merits" 
      :key="merit.id"
      class="merit-popup"
      :style="{ left: merit.x + 'px', top: merit.y + 'px' }"
    >
      功德 +1
    </div>
  </div>
</template>

<style scoped lang="scss">
.game-container {
  min-height: 100vh;
  background-color: #1a1a1a; /* 稍微柔和一点的黑色 */
  color: #e0e0e0;
  display: flex;
  flex-direction: column;
  align-items: center;
  overflow: hidden;
  position: relative;
  touch-action: manipulation; 

  .custom-header {
    width: 100%;
    padding: 10px 15px;
    padding-top: max(10px, env(safe-area-inset-top)); 
    display: flex;
    justify-content: space-between;
    align-items: center;
    position: absolute;
    top: 0;
    left: 0;
    z-index: 10;
    background: transparent; 
    
    .back-btn {
      display: flex;
      align-items: center;
      font-size: 16px;
      color: #e0e0e0;
      gap: 4px;
      z-index: 20; 
      cursor: pointer;
    }
    .title {
      font-size: 18px;
      font-weight: bold;
      letter-spacing: 2px;
    }
    .placeholder {
      width: 40px;
    }
  }

  .merit-counter {
    margin-top: 120px;
    text-align: center;
    
    .label {
      font-size: 14px;
      color: #888;
      margin-bottom: 5px;
      letter-spacing: 1px;
    }
    
    .count {
      font-size: 48px;
      font-weight: bold;
      font-family: 'Courier New', monospace;
      color: #ffd700;
      text-shadow: 0 0 10px rgba(255, 215, 0, 0.3);
    }
  }

  .zen-quote {
    margin-top: 20px;
    height: 30px;
    font-size: 16px;
    color: #fff;
    font-family: "KaiTi", serif; /* 楷体更有禅意 */
    text-shadow: 0 0 5px rgba(255, 255, 255, 0.5);
  }

  .woodfish-area {
    flex: 1;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding-bottom: 50px;
    
    .woodfish-img {
      width: 220px;
      height: 180px;
      background: #3e3e3e;
      border-radius: 50% 50% 45% 45%; /* 更像木鱼的形状 */
      display: flex;
      align-items: center;
      justify-content: center;
      position: relative;
      cursor: pointer;
      box-shadow: 0 10px 30px rgba(0, 0, 0, 0.5);
      border-bottom: 8px solid #2a2a2a;
      transition: transform 0.05s;
      
      &:active {
        transform: scale(0.96) translateY(2px);
        box-shadow: 0 5px 15px rgba(0, 0, 0, 0.5);
        border-bottom-width: 4px;
        
        .stick-icon {
            transform: rotate(25deg) translate(-10px, 10px);
        }
      }

      .fish-icon {
        font-size: 80px;
        filter: grayscale(1) brightness(1.5);
        opacity: 0.8;
      }
      
      .stick-icon {
        position: absolute;
        right: -60px;
        top: -60px;
        font-size: 80px;
        transform: rotate(45deg);
        transition: transform 0.1s;
        filter: drop-shadow(5px 5px 5px rgba(0,0,0,0.5));
      }
    }

    .hint {
      margin-top: 50px;
      color: #666;
      font-size: 12px;
      letter-spacing: 1px;
    }
  }

  .merit-popup {
    position: fixed;
    color: #ffd700;
    font-weight: bold;
    font-size: 24px;
    pointer-events: none;
    animation: floatUp 0.8s ease-out forwards;
    z-index: 100;
    transform: translateX(-50%);
    text-shadow: 0 0 5px rgba(0,0,0,0.5);
  }
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.5s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

@keyframes floatUp {
  0% {
    opacity: 1;
    transform: translate(-50%, 0) scale(1);
  }
  100% {
    opacity: 0;
    transform: translate(-50%, -80px) scale(1.2);
  }
}
</style>
