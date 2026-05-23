<script setup>
import { ref, onMounted, onUnmounted, watch } from 'vue';
import { showToast } from 'vant';
import { useRouter } from 'vue-router';

const router = useRouter();
const emit = defineEmits(['back']);
const count = ref(0);
const score = ref(0);
const isPlaying = ref(false);
const holes = ref(new Array(9).fill(false)); // 3x3 grid
const activeIndex = ref(-1);
const gameInterval = ref(null);
const speed = ref(1000);
const merits = ref([]); // Floating texts
const encourageText = ref('');
const showEncourage = ref(false);

// Default mole image (Local SVG to avoid network delay)
const defaultMoleSvg = `data:image/svg+xml;utf8,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><circle cx="50" cy="50" r="45" fill="%238B4513"/><circle cx="35" cy="40" r="5" fill="black"/><circle cx="65" cy="40" r="5" fill="black"/><ellipse cx="50" cy="60" rx="10" ry="5" fill="%23FFC0CB"/><path d="M 30 70 Q 50 85 70 70" stroke="black" stroke-width="3" fill="none"/></svg>`;
const moleImage = ref(defaultMoleSvg);
const uploader = ref([]);

// 鼓励语库
const encouragingMessages = [
  "漂亮！打飞它！",
  "烦恼退散！",
  "你比想象中更强大！",
  "干得好！",
  "释放压力，拥抱快乐！",
  "没什么能打倒你！",
  "能量回满中...",
  "今天也是棒棒的一天！"
];

onMounted(() => {
  const saved = localStorage.getItem('merit_count');
  if (saved) count.value = parseInt(saved);
});

watch(count, (newVal) => {
  localStorage.setItem('merit_count', newVal);
});

const uploadProgress = ref(0);
const isUploading = ref(false);

const afterRead = (file) => {
  // 模拟上传进度
  isUploading.value = true;
  uploadProgress.value = 0;
  
  const timer = setInterval(() => {
    if (uploadProgress.value >= 100) {
      clearInterval(timer);
      isUploading.value = false;
      // 确保使用 base64 或 blob url
      moleImage.value = file.content || URL.createObjectURL(file.file);
      showToast('目标头像设置成功！');
    } else {
      uploadProgress.value += 10;
    }
  }, 50); // 50ms * 10 = 500ms 模拟耗时
};

// --- New Features ---
const showConfig = ref(true); // Start with config
const troubleInput = ref('');
const troubleKeywords = ref([]);
const currentMoleText = ref('');
const showReport = ref(false);
const aiReport = ref('');
const reportLoading = ref(false);

const startStressMode = () => {
    // 允许不输入关键词直接开始，此时只打地鼠头像
    if (troubleInput.value.trim()) {
        troubleKeywords.value = troubleInput.value.split(/[,， ]+/).filter(t => t.trim());
    } else {
        troubleKeywords.value = [];
    }
    showConfig.value = false;
    startGame();
};

// Mock AI Report Generation
const generateReport = async () => {
    reportLoading.value = true;
    showReport.value = true;
    
    // Simulate API call delay
    setTimeout(() => {
        const killCount = score.value;
        const keywords = troubleKeywords.value.join("、");
        
        const templates = [
            `经过检测，你本次重拳出击了 ${killCount} 次！把“${keywords}”统统打飞！你的压力指数已下降 80%，建议奖励自己一杯奶茶。`,
            `太强了！你击碎了 ${killCount} 个烦恼！现在的你已经无坚不摧，区区“${keywords}”根本不是对手！`,
            `本次释放能量 ${killCount * 100} 焦耳！你的心态正在迅速回血。面对“${keywords}”，你选择正面硬刚，为你点赞！`
        ];
        
        aiReport.value = templates[Math.floor(Math.random() * templates.length)];
        reportLoading.value = false;
    }, 1500);
};

const startGame = () => {
  // 暂时移除功德限制，允许用户随时玩，如果需要限制可以后续再开启
  // if (count.value <= 0) {
  //   showToast('功德不足，请先去敲木鱼积累功德！');
  //   return;
  // }
  isPlaying.value = true;
  score.value = 0;
  nextMole();
  gameInterval.value = setInterval(nextMole, speed.value);
};

import { recordGameAPI } from "@/api/mobile/game";

const stopGame = () => {
  isPlaying.value = false;
  clearInterval(gameInterval.value);
  activeIndex.value = -1;
  // Show report when game stops
  if (score.value > 0) {
      generateReport();
      // 上报游戏数据
      try {
          recordGameAPI({
              gameName: 'whac-a-mole',
              score: score.value,
              detail: JSON.stringify({
                  keywords: troubleKeywords.value,
                  report: aiReport.value
              })
          });
      } catch (e) {
          console.error('Game record failed', e);
      }
  }
};

const nextMole = () => {
  // 移除游戏过程中的功德耗尽检查
  // if (count.value <= 0) {
  //   stopGame();
  //   showToast('功德耗尽！');
  //   return;
  // }
  
  // Random hole
  let nextIndex;
  do {
    nextIndex = Math.floor(Math.random() * 9);
  } while (nextIndex === activeIndex.value);
  
  activeIndex.value = nextIndex;
  
  // Assign random keyword
  if (troubleKeywords.value.length > 0) {
      currentMoleText.value = troubleKeywords.value[Math.floor(Math.random() * troubleKeywords.value.length)];
  }
};

const showRandomEncouragement = () => {
    encourageText.value = encouragingMessages[Math.floor(Math.random() * encouragingMessages.length)];
    showEncourage.value = true;
    setTimeout(() => {
        showEncourage.value = false;
    }, 1500);
};

const hitMole = (index, e) => {
  if (!isPlaying.value) return;
  
  if (index === activeIndex.value) {
    // Hit!
    score.value++;
    // count.value--; // Decrease merit (暂时不扣除功德)
    
    // 每击打 5 次，显示一次鼓励语
    if (score.value % 5 === 0) {
        showRandomEncouragement();
    }

    // Visual feedback
    const x = e.clientX;
    const y = e.clientY;
    merits.value.push({
      id: Date.now(),
      x, y,
      text: '暴击 +1'
    });
    
    setTimeout(() => {
      merits.value.shift();
    }, 1000);

    // Speed up slightly
    if (score.value % 5 === 0 && speed.value > 600) {
      clearInterval(gameInterval.value);
      speed.value -= 50;
      gameInterval.value = setInterval(nextMole, speed.value);
    }
    
    // Immediate next mole
    clearInterval(gameInterval.value);
    nextMole();
    gameInterval.value = setInterval(nextMole, speed.value);
  }
};

const goBack = () => {
  stopGame();
  // 尝试触发 emit，如果没效果则使用路由返回
  emit('back');
  router.back();
};

onUnmounted(() => {
  stopGame();
});
</script>

<template>
  <div class="game-container">
    <header class="custom-header">
      <div class="back-btn" @click="goBack">
        <van-icon name="arrow-left" /> 返回
      </div>
      <div class="title">功德大作战</div>
      <div class="placeholder"></div>
    </header>

    <div class="stats-bar">
      <div class="stat-item">
        <span class="label">剩余功德</span>
        <span class="value">{{ count }}</span>
      </div>
      <div class="stat-item">
        <span class="label">本次得分</span>
        <span class="value highlight">{{ score }}</span>
      </div>
    </div>
    
    <!-- 鼓励语弹幕区域 -->
    <transition name="fade">
        <div v-if="showEncourage" class="encouragement-banner">
            {{ encourageText }}
        </div>
    </transition>

    <div class="game-area">
      <div class="grid">
        <div 
          v-for="(hole, index) in holes" 
          :key="index" 
          class="hole"
          @click="(e) => hitMole(index, e)"
        >
          <div class="hole-bg"></div>
          <transition name="pop">
            <div v-if="activeIndex === index" class="mole-container">
                 <img :src="moleImage" class="mole-img" />
                 <div v-if="troubleKeywords.length > 0" class="mole-text">{{ currentMoleText }}</div>
            </div>
          </transition>
          <!-- Hammer effect could go here -->
        </div>
      </div>
    </div>

    <!-- Config Dialog -->
    <van-dialog v-model:show="showConfig" title="压力释放模式" :show-cancel-button="false" :show-confirm-button="false">
        <div style="padding: 20px;">
            <p style="margin-bottom: 10px; color: #666;">最近有什么烦心事？写下来，狠狠地揍它！</p>
            <van-field
              v-model="troubleInput"
              rows="2"
              autosize
              label="烦恼"
              type="textarea"
              placeholder="例如：考试、加班、失恋 (用逗号分隔)"
              border
              style="background: #f5f5f5; border-radius: 8px;"
            />
            <div class="hint-text" style="font-size: 12px; color: #999; margin-top: 10px;">
                * 也可以不输入，直接开始暴揍地鼠！
            </div>
            <van-button type="primary" block round style="margin-top: 20px;" @click="startStressMode">
                开始宣泄
            </van-button>
        </div>
    </van-dialog>

    <!-- Report Dialog -->
    <van-dialog v-model:show="showReport" title="✨ 压力评估报告 ✨" confirm-button-text="收到能量">
        <div style="padding: 20px; text-align: center;">
            <div v-if="reportLoading">
                <van-loading type="spinner" color="#1989fa" />
                <p style="margin-top: 10px;">AI 正在分析你的战斗力...</p>
            </div>
            <div v-else>
                <div style="font-size: 40px; margin-bottom: 10px;">🌈</div>
                <p style="font-size: 16px; line-height: 1.6; color: #333; font-weight: 500;">{{ aiReport }}</p>
                <p style="font-size: 12px; color: #999; margin-top: 20px;">记得要对自己好一点哦 ❤️</p>
            </div>
        </div>
    </van-dialog>

    <div class="controls">
      <div v-if="!isPlaying" class="start-panel">
        <!-- 当前目标预览 -->
        <div class="target-preview">
            <img :src="moleImage" class="preview-img" alt="当前目标" />
            <div class="preview-tag">当前打击对象</div>
        </div>

        <van-uploader :after-read="afterRead" reupload>
          <van-button icon="photo" type="default" round size="small" class="upload-btn">换个头像揍</van-button>
        </van-uploader>
        
        <!-- 上传进度条 -->
        <transition name="fade">
            <div v-if="isUploading" class="upload-progress-container">
                <div class="progress-text">头像装载中 {{ uploadProgress }}%</div>
                <van-progress 
                    :percentage="uploadProgress" 
                    :show-pivot="false" 
                    color="#ff4d4f"
                    track-color="#f5f5f5"
                    stroke-width="4"
                />
            </div>
        </transition>

        <div class="spacer"></div>
        <van-button type="primary" round block color="#ff4d4f" @click="startGame" class="start-btn" :disabled="isUploading">
          {{ isUploading ? '头像装载中...' : '开始解压' }}
        </van-button>
        <!-- 
        <div v-if="count <= 0" style="margin-top: 10px; font-size: 12px; color: #999;">
            功德不足，快去敲木鱼积攒吧！
        </div>
        -->
      </div>
      <div v-else>
        <van-button type="warning" round block @click="stopGame">暂停游戏</van-button>
      </div>
    </div>

    <!-- Floating Text -->
    <div 
      v-for="m in merits" 
      :key="m.id"
      class="merit-popup"
      :style="{ left: m.x + 'px', top: m.y + 'px' }"
    >
      {{ m.text }}
    </div>
  </div>
</template>

<style scoped lang="scss">
.game-container {
    min-height: 100vh;
    background-color: #f0f2f5;
    display: flex;
    flex-direction: column;
    z-index: 200; // 提升层级，覆盖底部导航和可能的顶部遮挡
    position: relative;
    
    .custom-header {
      background: white;
      padding: 10px 15px;
      padding-top: max(10px, env(safe-area-inset-top));
      display: flex;
      justify-content: space-between;
      align-items: center;
      box-shadow: 0 2px 8px rgba(0,0,0,0.05);
      position: relative; // 确保不被遮挡
      z-index: 21;
      
      .back-btn {
      display: flex;
      align-items: center;
      font-size: 16px;
      color: #333;
      z-index: 20; // 确保按钮可点击
      cursor: pointer;
    }
    .title {
      font-size: 18px;
      font-weight: bold;
    }
    .placeholder { width: 40px; }
  }

  .stats-bar {
    display: flex;
    justify-content: space-around;
    padding: 20px;
    
    .stat-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      background: white;
      padding: 10px 20px;
      border-radius: 12px;
      box-shadow: 0 2px 6px rgba(0,0,0,0.05);
      min-width: 100px;
      
      .label {
        font-size: 12px;
        color: #666;
        margin-bottom: 4px;
      }
      .value {
        font-size: 24px;
        font-weight: bold;
        color: #333;
        &.highlight { color: #ff4d4f; }
      }
    }
  }

  .encouragement-banner {
      position: absolute;
      top: 140px;
      left: 50%;
      transform: translateX(-50%);
      background: rgba(255, 77, 79, 0.9);
      color: white;
      padding: 8px 20px;
      border-radius: 20px;
      font-size: 16px;
      font-weight: bold;
      z-index: 50;
      box-shadow: 0 4px 12px rgba(255, 77, 79, 0.3);
      white-space: nowrap;
  }

  .game-area {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 20px;
    
    .grid {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 15px;
      width: 100%;
      max-width: 350px;
      
      .hole {
        aspect-ratio: 1;
        background: #e0e0e0;
        border-radius: 50%;
        position: relative;
        overflow: hidden;
        border: 4px solid #ccc;
        box-shadow: inset 0 4px 8px rgba(0,0,0,0.2);
        cursor: pointer;
        
        .hole-bg {
          width: 100%;
          height: 100%;
          background: radial-gradient(circle at 30% 30%, #f0f0f0, #ccc);
        }

        .mole-container {
            width: 100%;
            height: 100%;
            position: absolute;
            top: 0;
            left: 0;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .mole-img {
          width: 80%;
          height: 80%;
          border-radius: 50%;
          object-fit: cover;
          user-select: none;
        }
        
        .mole-text {
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            background: rgba(255, 255, 255, 0.9);
            padding: 2px 5px;
            border-radius: 4px;
            font-size: 12px;
            font-weight: bold;
            color: #ff4d4f;
            white-space: nowrap;
            max-width: 90%;
            overflow: hidden;
            text-overflow: ellipsis;
            pointer-events: none;
        }
      }
    }
  }

  .controls {
    padding: 30px 20px;
    background: white;
    border-top-left-radius: 20px;
    border-top-right-radius: 20px;
    
    .start-panel {
      display: flex;
      flex-direction: column;
      align-items: center;
      gap: 15px;
      
      .target-preview {
          position: relative;
          width: 80px;
          height: 80px;
          margin-bottom: 10px;
          border-radius: 50%;
          border: 3px solid #ff4d4f;
          overflow: visible;
          
          .preview-img {
              width: 100%;
              height: 100%;
              border-radius: 50%;
              object-fit: cover;
              box-shadow: 0 4px 10px rgba(0,0,0,0.1);
          }
          
          .preview-tag {
              position: absolute;
              bottom: -10px;
              left: 50%;
              transform: translateX(-50%);
              background: #ff4d4f;
              color: white;
              font-size: 10px;
              padding: 2px 6px;
              border-radius: 10px;
              white-space: nowrap;
          }
      }

      .upload-btn {
        margin-bottom: 10px;
      }
      
      .upload-progress-container {
          width: 100%;
          margin-bottom: 15px;
          
          .progress-text {
              font-size: 12px;
              color: #666;
              margin-bottom: 5px;
              text-align: center;
          }
      }
      
      .start-btn {
        height: 50px;
        font-size: 18px;
      }
    }
  }

  .merit-popup {
    position: fixed;
    color: #ff4d4f;
    font-weight: bold;
    font-size: 24px;
    pointer-events: none;
    animation: floatUp 0.5s ease-out forwards;
    z-index: 100;
    transform: translateX(-50%);
    text-shadow: 1px 1px 0 #fff;
  }
}

.pop-enter-active, .pop-leave-active {
  transition: transform 0.1s;
}
.pop-enter-from, .pop-leave-to {
  transform: translateY(100%);
}

.fade-enter-active, .fade-leave-active {
  transition: opacity 0.5s ease;
}
.fade-enter-from, .fade-leave-to {
  opacity: 0;
}

@keyframes floatUp {
  0% { opacity: 1; transform: translate(-50%, 0); }
  100% { opacity: 0; transform: translate(-50%, -50px); }
}
</style>
