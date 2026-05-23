<script setup>
import { ref, onUnmounted, computed } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, Slider } from 'vant';

// 音频资源库
const scenes = [
  { 
    id: 'rain', 
    name: '雨打窗棂', 
    icon: 'http://img.tukuppt.com/png_preview/00/04/23/cI2r0A6XwR.jpg!/fw/780', 
    audio: 'https://assets.mixkit.co/active_storage/sfx/1138/1138-preview.mp3',
    color: '#8ec5fc'
  },
  { 
    id: 'forest', 
    name: '清晨森林', 
    icon: 'https://img.lovepik.com/element/45000/2855.png_860.png', 
    audio: 'https://assets.mixkit.co/active_storage/sfx/2436/2436-preview.mp3',
    color: '#b8f1cc'
  },
  { 
    id: 'ocean', 
    name: '海浪轻拍', 
    icon: 'https://img.lovepik.com/element/40149/6775.png_860.png', 
    audio: 'https://assets.mixkit.co/active_storage/sfx/1190/1190-preview.mp3',
    color: '#a0c4ff'
  },
  { 
    id: 'night', 
    name: '夏夜虫鸣', 
    icon: 'https://img.lovepik.com/element/40170/5049.png_860.png', 
    audio: 'https://assets.mixkit.co/active_storage/sfx/2063/2063-preview.mp3',
    color: '#bdb2ff'
  }
];

const currentScene = ref(null);
const isPlaying = ref(false);
const volume = ref(50);
const audioPlayer = ref(new Audio());
const loading = ref(false);

// 切换场景
const toggleScene = async (scene) => {
  if (currentScene.value?.id === scene.id) {
    // 点击当前场景，切换播放/暂停
    togglePlay();
  } else {
    // 切换新场景
    loading.value = true;
    audioPlayer.value.pause();
    currentScene.value = scene;
    audioPlayer.value.src = scene.audio;
    audioPlayer.value.loop = true;
    audioPlayer.value.volume = volume.value / 100;
    
    try {
      await audioPlayer.value.play();
      isPlaying.value = true;
    } catch (e) {
      console.error(e);
    } finally {
      loading.value = false;
    }
  }
};

// 播放/暂停控制
const togglePlay = () => {
  if (audioPlayer.value.paused) {
    audioPlayer.value.play();
    isPlaying.value = true;
  } else {
    audioPlayer.value.pause();
    isPlaying.value = false;
  }
};

// 音量控制
const handleVolumeChange = (val) => {
  audioPlayer.value.volume = val / 100;
};

// 销毁时停止播放
onUnmounted(() => {
  audioPlayer.value.pause();
  audioPlayer.value = null;
});

const currentBgColor = computed(() => currentScene.value?.color || '#f7f8fa');

</script>

<template>
  <div class="whitenoise-container" :style="{ background: `linear-gradient(to bottom, ${currentBgColor} 0%, #f7f8fa 100%)` }">
    <div class="main-content">
      <!-- 播放状态展示 -->
      <div class="player-circle" :class="{ 'playing': isPlaying }">
        <div class="wave-ring"></div>
        <div class="wave-ring delay"></div>
        <div class="center-icon">
          <Icon v-if="loading" name="loading" class="spin" size="40" color="#fff" />
          <Icon v-else :name="isPlaying ? 'pause' : 'play'" size="40" color="#fff" @click="togglePlay" />
        </div>
        <div class="scene-name">{{ currentScene?.name || '选择一个场景' }}</div>
      </div>

      <!-- 场景选择网格 -->
      <div class="scene-grid">
        <div 
          v-for="scene in scenes" 
          :key="scene.id"
          class="scene-card"
          :class="{ active: currentScene?.id === scene.id }"
          @click="toggleScene(scene)"
        >
          <div class="icon-box">
             <!-- 这里的 icon 用简单的 emoji 代替图片以防链接失效，实际项目可用图片 -->
             <span class="emoji-icon" v-if="scene.id === 'rain'">🌧️</span>
             <span class="emoji-icon" v-if="scene.id === 'forest'">🌲</span>
             <span class="emoji-icon" v-if="scene.id === 'ocean'">🌊</span>
             <span class="emoji-icon" v-if="scene.id === 'night'">🦗</span>
          </div>
          <span class="name">{{ scene.name }}</span>
          <div class="playing-indicator" v-if="currentScene?.id === scene.id && isPlaying">
            <span></span><span></span><span></span>
          </div>
        </div>
      </div>

      <!-- 音量控制 -->
      <div class="volume-control" v-if="currentScene">
        <Icon name="volume-o" size="20" color="#666" />
        <van-slider v-model="volume" @change="handleVolumeChange" bar-height="4px" active-color="#fff" inactive-color="rgba(255,255,255,0.5)">
          <template #button>
            <div class="custom-button">{{ volume }}</div>
          </template>
        </van-slider>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.whitenoise-container {
  min-height: 100vh;
  transition: background 1s ease;
  
  .main-content {
    padding: 40px 20px;
    display: flex;
    flex-direction: column;
    align-items: center;
  }

  .player-circle {
    width: 200px;
    height: 200px;
    position: relative;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    margin-bottom: 60px;
    
    .center-icon {
      width: 80px;
      height: 80px;
      background: rgba(0,0,0,0.2);
      border-radius: 50%;
      display: flex;
      justify-content: center;
      align-items: center;
      z-index: 2;
      cursor: pointer;
      backdrop-filter: blur(5px);
    }
    
    .scene-name {
      margin-top: 15px;
      font-size: 18px;
      font-weight: bold;
      color: #333;
      z-index: 2;
    }

    .wave-ring {
      position: absolute;
      top: 50%;
      left: 50%;
      transform: translate(-50%, -50%);
      width: 100%;
      height: 100%;
      border-radius: 50%;
      border: 2px solid rgba(255,255,255,0.5);
      opacity: 0;
      z-index: 1;
      
      &.delay {
        width: 80%;
        height: 80%;
      }
    }

    &.playing {
      .wave-ring {
        animation: ripple 2s linear infinite;
      }
      .wave-ring.delay {
        animation: ripple 2s linear infinite 1s;
      }
    }
  }

  .scene-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
    width: 100%;
    margin-bottom: 40px;

    .scene-card {
      background: rgba(255,255,255,0.6);
      border-radius: 16px;
      padding: 15px;
      display: flex;
      align-items: center;
      gap: 10px;
      cursor: pointer;
      transition: all 0.3s;
      position: relative;
      overflow: hidden;

      &.active {
        background: white;
        box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        transform: translateY(-2px);
      }

      .icon-box {
        width: 40px;
        height: 40px;
        background: #f0f2f5;
        border-radius: 10px;
        display: flex;
        justify-content: center;
        align-items: center;
        
        .emoji-icon {
            font-size: 24px;
        }
      }

      .name {
        font-size: 14px;
        color: #333;
        font-weight: 500;
      }
      
      .playing-indicator {
        position: absolute;
        right: 15px;
        display: flex;
        gap: 2px;
        align-items: flex-end;
        height: 15px;
        
        span {
          width: 3px;
          background: #ff9a9e;
          animation: dance 1s ease-in-out infinite;
          
          &:nth-child(1) { height: 60%; animation-delay: 0s; }
          &:nth-child(2) { height: 100%; animation-delay: 0.2s; }
          &:nth-child(3) { height: 40%; animation-delay: 0.4s; }
        }
      }
    }
  }

  .volume-control {
    width: 100%;
    background: rgba(0,0,0,0.1);
    padding: 15px 20px;
    border-radius: 30px;
    display: flex;
    align-items: center;
    gap: 15px;

    .van-slider {
      flex: 1;
    }

    .custom-button {
      width: 26px;
      color: #fff;
      font-size: 10px;
      line-height: 18px;
      text-align: center;
      background-color: #ff9a9e;
      border-radius: 100px;
    }
  }
}

@keyframes ripple {
  0% { transform: translate(-50%, -50%) scale(0.5); opacity: 1; border-width: 4px; }
  100% { transform: translate(-50%, -50%) scale(1.5); opacity: 0; border-width: 0px; }
}

@keyframes dance {
  0%, 100% { height: 40%; }
  50% { height: 100%; }
}

.spin {
  animation: rotate 1s linear infinite;
}
@keyframes rotate {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}
</style>
