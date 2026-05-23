<script setup>
import { ref, computed, onMounted } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, Progress, showToast } from 'vant';

const userPoints = ref(0);
const userLevel = ref(1);
const checkedDays = ref(0);
const treeholeCount = ref(0);
const gameCount = ref(0);

// 成就列表
const achievements = ref([
  {
    id: 1,
    title: '初来乍到',
    desc: '首次使用减压空间',
    icon: '👋',
    requirement: 1,
    current: 0,
    type: 'visit',
    points: 10,
    unlocked: false
  },
  {
    id: 2,
    title: '情绪管理者',
    desc: '连续打卡7天',
    icon: '📅',
    requirement: 7,
    current: 0,
    type: 'checkin',
    points: 50,
    unlocked: false
  },
  {
    id: 3,
    title: '倾诉达人',
    desc: '发布10条树洞',
    icon: '💬',
    requirement: 10,
    current: 0,
    type: 'treehole',
    points: 30,
    unlocked: false
  },
  {
    id: 4,
    title: '游戏高手',
    desc: '玩游戏20次',
    icon: '🎮',
    requirement: 20,
    current: 0,
    type: 'game',
    points: 40,
    unlocked: false
  },
  {
    id: 5,
    title: '冥想大师',
    desc: '完成冥想30次',
    icon: '🧘',
    requirement: 30,
    current: 0,
    type: 'meditation',
    points: 60,
    unlocked: false
  },
  {
    id: 6,
    title: '音乐爱好者',
    desc: '听音乐50首',
    icon: '🎵',
    requirement: 50,
    current: 0,
    type: 'music',
    points: 40,
    unlocked: false
  },
  {
    id: 7,
    title: '心理探索家',
    desc: '完成所有心理测试',
    icon: '📝',
    requirement: 3,
    current: 0,
    type: 'test',
    points: 70,
    unlocked: false
  },
  {
    id: 8,
    title: '解压达人',
    desc: '使用所有解压工具',
    icon: '🛠️',
    requirement: 4,
    current: 0,
    type: 'tools',
    points: 50,
    unlocked: false
  },
  {
    id: 9,
    title: '社交之星',
    desc: 'AI陪伴聊天100次',
    icon: '🤖',
    requirement: 100,
    current: 0,
    type: 'chat',
    points: 80,
    unlocked: false
  },
  {
    id: 10,
    title: '坚持之王',
    desc: '连续打卡30天',
    icon: '👑',
    requirement: 30,
    current: 0,
    type: 'checkin',
    points: 100,
    unlocked: false
  }
]);

onMounted(() => {
  loadProgress();
  calculateLevel();
});

const loadProgress = () => {
  // 从 localStorage 加载进度
  const saved = localStorage.getItem('achievementProgress');
  if (saved) {
    const data = JSON.parse(saved);
    userPoints.value = data.points || 0;
    checkedDays.value = data.checkedDays || 0;
    treeholeCount.value = data.treeholeCount || 0;
    gameCount.value = data.gameCount || 0;
    
    // 更新成就进度
    achievements.value.forEach(a => {
      if (a.type === 'visit') {
        a.current = 1;
        a.unlocked = true;
      } else if (a.type === 'checkin') {
        a.current = checkedDays.value;
        a.unlocked = a.current >= a.requirement;
      } else if (a.type === 'treehole') {
        a.current = treeholeCount.value;
        a.unlocked = a.current >= a.requirement;
      } else if (a.type === 'game') {
        a.current = gameCount.value;
        a.unlocked = a.current >= a.requirement;
      }
    });
  }
};

const calculateLevel = () => {
  // 根据积分计算等级
  if (userPoints.value < 50) {
    userLevel.value = 1;
  } else if (userPoints.value < 150) {
    userLevel.value = 2;
  } else if (userPoints.value < 300) {
    userLevel.value = 3;
  } else if (userPoints.value < 500) {
    userLevel.value = 4;
  } else {
    userLevel.value = 5;
  }
};

const getProgress = (achievement) => {
  return Math.min(Math.round((achievement.current / achievement.requirement) * 100), 100);
};

const totalAchievements = computed(() => achievements.value.length);
const unlockedAchievements = computed(() => achievements.value.filter(a => a.unlocked).length);
const achievementProgress = computed(() => {
  return Math.round((unlockedAchievements.value / totalAchievements.value) * 100);
});

const levelNames = ['新手', '初级', '中级', '高级', '大师'];
const levelIcons = ['🌱', '🌿', '🌳', '🌟', '👑'];

const nextLevelPoints = computed(() => {
  const thresholds = [50, 150, 300, 500, 1000];
  return thresholds[userLevel.value - 1] || 1000;
});

const pointsToNext = computed(() => {
  return nextLevelPoints.value - userPoints.value;
});

const claimReward = (achievement) => {
  if (!achievement.unlocked) {
    showToast('成就尚未达成');
    return;
  }
  
  showToast({
    message: `恭喜获得 ${achievement.points} 积分！`,
    icon: 'success'
  });
};
</script>

<template>
  <div class="achievements-container">
    <BackStatusBar title="成就系统" />
    
    <!-- 用户等级卡片 -->
    <div class="level-card">
      <div class="level-header">
        <div class="level-icon">{{ levelIcons[userLevel - 1] }}</div>
        <div class="level-info">
          <h3>{{ levelNames[userLevel - 1] }}</h3>
          <p>Lv.{{ userLevel }}</p>
        </div>
        <div class="points-display">
          <div class="points">{{ userPoints }}</div>
          <div class="label">积分</div>
        </div>
      </div>
      
      <div class="level-progress">
        <div class="progress-label">
          <span>距离下一级还需 {{ pointsToNext }} 积分</span>
          <span>{{ userPoints }}/{{ nextLevelPoints }}</span>
        </div>
        <van-progress 
          :percentage="Math.round((userPoints / nextLevelPoints) * 100)" 
          :show-pivot="false"
          color="linear-gradient(to right, #667eea, #764ba2)"
          stroke-width="10"
        />
      </div>
    </div>
    
    <!-- 成就总览 -->
    <div class="overview-card">
      <div class="overview-item">
        <div class="icon">🏆</div>
        <div class="info">
          <div class="value">{{ unlockedAchievements }}/{{ totalAchievements }}</div>
          <div class="label">已解锁成就</div>
        </div>
      </div>
      
      <div class="divider"></div>
      
      <div class="overview-item">
        <div class="icon">📊</div>
        <div class="info">
          <div class="value">{{ achievementProgress }}%</div>
          <div class="label">完成度</div>
        </div>
      </div>
    </div>
    
    <!-- 成就列表 -->
    <div class="achievements-list">
      <div class="section-title">
        <Icon name="award-o" />
        <span>成就列表</span>
      </div>
      
      <div 
        v-for="achievement in achievements" 
        :key="achievement.id"
        class="achievement-item"
        :class="{ unlocked: achievement.unlocked }"
        @click="claimReward(achievement)"
      >
        <div class="achievement-icon">
          {{ achievement.icon }}
          <div v-if="achievement.unlocked" class="unlock-badge">✓</div>
        </div>
        
        <div class="achievement-content">
          <div class="achievement-header">
            <h4>{{ achievement.title }}</h4>
            <span class="points">+{{ achievement.points }}</span>
          </div>
          <p class="achievement-desc">{{ achievement.desc }}</p>
          
          <div class="achievement-progress">
            <van-progress 
              :percentage="getProgress(achievement)" 
              :show-pivot="false"
              :color="achievement.unlocked ? '#6bcf7f' : '#e0e0e0'"
              stroke-width="6"
            />
            <span class="progress-text">{{ achievement.current }}/{{ achievement.requirement }}</span>
          </div>
        </div>
        
        <Icon 
          v-if="achievement.unlocked" 
          name="success" 
          class="unlock-icon" 
          color="#6bcf7f" 
          size="24"
        />
      </div>
    </div>
    
    <!-- 提示信息 -->
    <div class="tip-card">
      <Icon name="info-o" size="18" color="#667eea" />
      <span>完成任务即可自动解锁成就，获得积分提升等级</span>
    </div>
  </div>
</template>

<style scoped lang="scss">
.achievements-container {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 30px;
  
  .level-card {
    margin: 15px;
    padding: 25px 20px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 16px;
    box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
    
    .level-header {
      display: flex;
      align-items: center;
      gap: 15px;
      margin-bottom: 20px;
      
      .level-icon {
        width: 60px;
        height: 60px;
        background: rgba(255, 255, 255, 0.2);
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 32px;
        backdrop-filter: blur(10px);
      }
      
      .level-info {
        flex: 1;
        
        h3 {
          margin: 0 0 5px;
          font-size: 22px;
          color: white;
          font-weight: bold;
        }
        
        p {
          margin: 0;
          font-size: 14px;
          color: rgba(255, 255, 255, 0.8);
        }
      }
      
      .points-display {
        text-align: center;
        padding: 10px 15px;
        background: rgba(255, 255, 255, 0.15);
        border-radius: 12px;
        backdrop-filter: blur(10px);
        
        .points {
          font-size: 24px;
          font-weight: bold;
          color: #ffd93d;
          line-height: 1;
        }
        
        .label {
          font-size: 11px;
          color: rgba(255, 255, 255, 0.9);
          margin-top: 4px;
        }
      }
    }
    
    .level-progress {
      .progress-label {
        display: flex;
        justify-content: space-between;
        margin-bottom: 8px;
        
        span {
          font-size: 12px;
          color: rgba(255, 255, 255, 0.9);
        }
      }
    }
  }
  
  .overview-card {
    margin: 15px;
    padding: 20px;
    background: white;
    border-radius: 16px;
    display: flex;
    box-shadow: 0 2px 12px rgba(0,0,0,0.05);
    
    .overview-item {
      flex: 1;
      display: flex;
      align-items: center;
      gap: 12px;
      
      .icon {
        font-size: 40px;
      }
      
      .info {
        .value {
          font-size: 22px;
          font-weight: bold;
          color: #333;
          line-height: 1.2;
        }
        
        .label {
          font-size: 12px;
          color: #999;
          margin-top: 4px;
        }
      }
    }
    
    .divider {
      width: 1px;
      background: #e0e0e0;
      margin: 0 15px;
    }
  }
  
  .achievements-list {
    margin: 15px;
    
    .section-title {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 16px;
      font-weight: bold;
      color: #333;
      margin-bottom: 15px;
      padding: 0 5px;
    }
    
    .achievement-item {
      display: flex;
      align-items: center;
      gap: 15px;
      padding: 15px;
      background: white;
      border-radius: 12px;
      margin-bottom: 12px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.05);
      transition: all 0.3s;
      opacity: 0.6;
      
      &.unlocked {
        opacity: 1;
        cursor: pointer;
        
        &:active {
          transform: scale(0.98);
        }
      }
      
      .achievement-icon {
        position: relative;
        width: 50px;
        height: 50px;
        background: #f5f5f5;
        border-radius: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 28px;
        flex-shrink: 0;
        
        .unlock-badge {
          position: absolute;
          top: -5px;
          right: -5px;
          width: 20px;
          height: 20px;
          background: #6bcf7f;
          border-radius: 50%;
          display: flex;
          align-items: center;
          justify-content: center;
          font-size: 12px;
          color: white;
          box-shadow: 0 2px 6px rgba(107, 207, 127, 0.4);
        }
      }
      
      .achievement-content {
        flex: 1;
        
        .achievement-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-bottom: 4px;
          
          h4 {
            margin: 0;
            font-size: 16px;
            color: #333;
          }
          
          .points {
            font-size: 13px;
            color: #ffd93d;
            font-weight: bold;
          }
        }
        
        .achievement-desc {
          margin: 0 0 10px;
          font-size: 13px;
          color: #999;
        }
        
        .achievement-progress {
          display: flex;
          align-items: center;
          gap: 10px;
          
          .van-progress {
            flex: 1;
          }
          
          .progress-text {
            font-size: 12px;
            color: #666;
            white-space: nowrap;
          }
        }
      }
      
      .unlock-icon {
        flex-shrink: 0;
      }
    }
  }
  
  .tip-card {
    margin: 0 15px;
    padding: 12px 15px;
    background: #f0f4ff;
    border-radius: 12px;
    display: flex;
    align-items: center;
    gap: 10px;
    
    span {
      font-size: 13px;
      color: #667eea;
      line-height: 1.5;
    }
  }
}
</style>






