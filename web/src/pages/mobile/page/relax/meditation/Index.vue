<script setup>
import { ref, onUnmounted } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Button } from 'vant';

const status = ref('ready'); // ready, inhaling, holding, exhaling
const statusText = ref('点击开始');
const timeRemaining = ref(0);
const totalTime = ref(0);
let timer = null;
let cycleTimer = null;

const INHALE_TIME = 4000;
const HOLD_TIME = 4000; // Simplified 4-4-4 for better UX, or 4-7-8
const EXHALE_TIME = 4000;

// 4-7-8 pattern: Inhale 4, Hold 7, Exhale 8
const PATTERN = [
  { status: 'inhaling', text: '吸气', duration: 4000 },
  { status: 'holding', text: '屏息', duration: 7000 },
  { status: 'exhaling', text: '呼气', duration: 8000 },
];

const startMeditation = () => {
  if (status.value !== 'ready') return stopMeditation();
  
  status.value = 'starting';
  runCycle(0);
  
  // Total timer (just for display)
  timer = setInterval(() => {
    totalTime.value++;
  }, 1000);
};

const stopMeditation = () => {
  status.value = 'ready';
  statusText.value = '点击开始';
  clearTimeout(cycleTimer);
  clearInterval(timer);
  timer = null;
  cycleTimer = null;
};

const runCycle = (index) => {
  if (status.value === 'ready') return;
  
  const step = PATTERN[index % PATTERN.length];
  status.value = step.status;
  statusText.value = step.text;
  
  // Countdown for current step
  let stepTime = step.duration / 1000;
  timeRemaining.value = stepTime;
  
  const stepCountdown = setInterval(() => {
    timeRemaining.value--;
    if (timeRemaining.value <= 0) clearInterval(stepCountdown);
  }, 1000);

  cycleTimer = setTimeout(() => {
    clearInterval(stepCountdown);
    runCycle(index + 1);
  }, step.duration);
};

onUnmounted(() => {
  stopMeditation();
});

const formatTime = (seconds) => {
  const m = Math.floor(seconds / 60);
  const s = seconds % 60;
  return `${m.toString().padStart(2, '0')}:${s.toString().padStart(2, '0')}`;
};
</script>

<template>
  <div class="meditation-container">
    <BackStatusBar title="呼吸冥想" />
    
    <div class="content">
      <div class="circle-container">
        <div class="breathing-circle" :class="status">
          <div class="inner-text">
            <div class="status">{{ statusText }}</div>
            <div class="timer" v-if="status !== 'ready'">{{ timeRemaining }}s</div>
          </div>
        </div>
        <div class="guide-circle"></div>
      </div>

      <div class="info-panel">
        <div class="total-time">本次冥想: {{ formatTime(totalTime) }}</div>
        <p class="desc">
          采用 4-7-8 呼吸法<br>
          帮助你快速放松神经，缓解焦虑
        </p>
      </div>

      <div class="controls">
        <van-button 
          round 
          block 
          :color="status === 'ready' ? '#84fab0' : '#ff9a9e'" 
          @click="startMeditation"
          class="action-btn"
        >
          {{ status === 'ready' ? '开始冥想' : '结束冥想' }}
        </van-button>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.meditation-container {
  min-height: 100vh;
  background: linear-gradient(180deg, #e0c3fc 0%, #8ec5fc 100%);
  display: flex;
  flex-direction: column;

  .content {
    flex: 1;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 30px;
  }

  .circle-container {
    position: relative;
    width: 260px;
    height: 260px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-bottom: 50px;

    .guide-circle {
      position: absolute;
      width: 100%;
      height: 100%;
      border: 2px solid rgba(255, 255, 255, 0.3);
      border-radius: 50%;
    }

    .breathing-circle {
      width: 150px;
      height: 150px;
      background: rgba(255, 255, 255, 0.9);
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      box-shadow: 0 0 30px rgba(255, 255, 255, 0.5);
      transition: all 0.5s ease-in-out;
      z-index: 10;

      .inner-text {
        text-align: center;
        .status {
          font-size: 24px;
          font-weight: bold;
          color: #667eea;
          margin-bottom: 5px;
        }
        .timer {
          font-size: 16px;
          color: #999;
        }
      }

      // Animation states
      &.inhaling {
        width: 240px;
        height: 240px;
        transition: all 4s ease-out; // Match inhale duration
        background: rgba(255, 255, 255, 1);
      }

      &.holding {
        width: 240px;
        height: 240px;
        transition: none; // Stay expanded
      }

      &.exhaling {
        width: 150px;
        height: 150px;
        transition: all 8s ease-in; // Match exhale duration
        background: rgba(255, 255, 255, 0.8);
      }
    }
  }

  .info-panel {
    text-align: center;
    margin-bottom: 40px;
    color: white;

    .total-time {
      font-size: 20px;
      font-weight: bold;
      margin-bottom: 10px;
    }

    .desc {
      font-size: 14px;
      opacity: 0.8;
      line-height: 1.6;
    }
  }

  .controls {
    width: 100%;
    .action-btn {
      height: 50px;
      font-size: 18px;
      box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
    }
  }
}
</style>