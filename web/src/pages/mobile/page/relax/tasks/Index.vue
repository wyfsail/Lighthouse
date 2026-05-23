<script setup>
import { ref, computed, onMounted } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, Progress, showToast } from 'vant';
import { useRouter } from 'vue-router';

const router = useRouter();

const dailyTasks = ref([
  {
    id: 1,
    title: '记录心情',
    desc: '在减压空间记录今天的心情',
    icon: '😊',
    reward: 5,
    completed: false,
    action: () => router.push('/m/page/relax')
  },
  {
    id: 2,
    title: '发布树洞',
    desc: '在树洞倾诉中分享你的想法',
    icon: '💬',
    reward: 10,
    completed: false,
    action: () => router.push('/m/page/relax/treehole')
  },
  {
    id: 3,
    title: '冥想5分钟',
    desc: '完成一次呼吸冥想练习',
    icon: '🧘',
    reward: 8,
    completed: false,
    action: () => router.push('/m/page/relax/meditation')
  },
  {
    id: 4,
    title: '听音乐',
    desc: '在音乐广场听一首歌',
    icon: '🎵',
    reward: 5,
    completed: false,
    action: () => router.push('/m/page/relax/music')
  }
]);

const weeklyTasks = ref([
  {
    id: 101,
    title: '连续打卡7天',
    desc: '保持每天记录心情的习惯',
    icon: '📅',
    reward: 50,
    current: 0,
    target: 7,
    completed: false
  },
  {
    id: 102,
    title: '完成心理测试',
    desc: '完成3次心理测试',
    icon: '📝',
    reward: 30,
    current: 0,
    target: 3,
    completed: false
  },
  {
    id: 103,
    title: '游戏达人',
    desc: '玩打地鼠10次',
    icon: '🎮',
    reward: 40,
    current: 0,
    target: 10,
    completed: false
  }
]);

const specialTasks = ref([
  {
    id: 201,
    title: '尝试新功能',
    desc: '使用所有解压百宝箱',
    icon: '🛠️',
    reward: 20,
    current: 0,
    target: 4,
    completed: false
  },
  {
    id: 202,
    title: 'AI好友',
    desc: '与AI陪伴聊天20次',
    icon: '🤖',
    reward: 35,
    current: 0,
    target: 20,
    completed: false
  }
]);

const totalPoints = ref(0);
const todayEarned = ref(0);

onMounted(() => {
  loadProgress();
});

const loadProgress = () => {
  const saved = localStorage.getItem('dailyTasks');
  const today = new Date().toDateString();
  
  if (saved) {
    const data = JSON.parse(saved);
    
    // 检查是否是今天的数据
    const lastDate = data.lastDate;
    
    if (lastDate === today) {
      dailyTasks.value.forEach((task, index) => {
        task.completed = data.dailyCompleted[index] || false;
      });
      todayEarned.value = data.todayEarned || 0;
    } else {
      // 新的一天，重置每日任务
      dailyTasks.value.forEach(task => {
        task.completed = false;
      });
      todayEarned.value = 0;
    }
    
    // 从主数据加载总积分（统一积分系统）
    const mainData = localStorage.getItem('relaxSpaceData');
    if (mainData) {
      const main = JSON.parse(mainData);
      totalPoints.value = main.totalPoints || 0;
    } else {
      totalPoints.value = data.totalPoints || 0;
    }
    
    // 加载周任务和特殊任务进度
    weeklyTasks.value.forEach((task, index) => {
      task.current = data.weeklyProgress?.[index] || 0;
      task.completed = task.current >= task.target;
    });
    
    specialTasks.value.forEach((task, index) => {
      task.current = data.specialProgress?.[index] || 0;
      task.completed = task.current >= task.target;
    });
  } else {
    // 首次加载，从主数据获取积分
    const mainData = localStorage.getItem('relaxSpaceData');
    if (mainData) {
      const main = JSON.parse(mainData);
      totalPoints.value = main.totalPoints || 0;
    }
  }
};

const saveProgress = () => {
  const data = {
    lastDate: new Date().toDateString(),
    dailyCompleted: dailyTasks.value.map(t => t.completed),
    weeklyProgress: weeklyTasks.value.map(t => t.current),
    specialProgress: specialTasks.value.map(t => t.current),
    totalPoints: totalPoints.value,
    todayEarned: todayEarned.value
  };
  
  localStorage.setItem('dailyTasks', JSON.stringify(data));
  
  // 同步到主数据（统一积分系统）
  const mainData = localStorage.getItem('relaxSpaceData');
  if (mainData) {
    const main = JSON.parse(mainData);
    main.totalPoints = totalPoints.value;
    localStorage.setItem('relaxSpaceData', JSON.stringify(main));
  }
};

const completeTask = (task) => {
  if (task.completed) {
    showToast('任务已完成');
    return;
  }
  
  task.completed = true;
  totalPoints.value += task.reward;
  todayEarned.value += task.reward;
  
  saveProgress();
  
  showToast({
    message: `任务完成！获得 ${task.reward} 积分 ✨`,
    icon: 'success'
  });
};

const goToTask = (task) => {
  if (task.action) {
    task.action();
  }
};

const dailyProgress = computed(() => {
  const completed = dailyTasks.value.filter(t => t.completed).length;
  return Math.round((completed / dailyTasks.value.length) * 100);
});

const totalRewards = computed(() => {
  return dailyTasks.value.reduce((sum, t) => sum + t.reward, 0);
});

const earnedRewards = computed(() => {
  return dailyTasks.value.filter(t => t.completed).reduce((sum, t) => sum + t.reward, 0);
});

const getTaskProgress = (task) => {
  return Math.round((task.current / task.target) * 100);
};
</script>

<template>
  <div class="tasks-container">
    <BackStatusBar title="每日任务" />
    
    <!-- 积分总览 -->
    <div class="points-overview">
      <div class="overview-bg"></div>
      <div class="overview-content">
        <div class="today-earned">
          <div class="label">今日获得</div>
          <div class="value">+{{ todayEarned }}</div>
        </div>
        <div class="total-points">
          <div class="points">{{ totalPoints }}</div>
          <div class="label">总积分</div>
        </div>
      </div>
    </div>
    
    <!-- 每日任务 -->
    <div class="task-section">
      <div class="section-header">
        <div class="title">
          <Icon name="calendar-o" />
          <span>每日任务</span>
        </div>
        <div class="progress-badge">
          {{ dailyTasks.filter(t => t.completed).length }}/{{ dailyTasks.length }}
        </div>
      </div>
      
      <div class="daily-progress-bar">
        <van-progress 
          :percentage="dailyProgress" 
          :show-pivot="false"
          color="linear-gradient(to right, #667eea, #764ba2)"
          stroke-width="8"
        />
        <div class="progress-text">完成度 {{ dailyProgress }}%</div>
      </div>
      
      <div class="task-list">
        <div 
          v-for="task in dailyTasks" 
          :key="task.id"
          class="task-item"
          :class="{ completed: task.completed }"
          @click="goToTask(task)"
        >
          <div class="task-icon">{{ task.icon }}</div>
          <div class="task-content">
            <h4>{{ task.title }}</h4>
            <p>{{ task.desc }}</p>
          </div>
          <div class="task-reward">
            <Icon name="diamond-o" color="#ffd93d" size="16" />
            <span>+{{ task.reward }}</span>
          </div>
          <Icon 
            v-if="task.completed" 
            name="success" 
            class="check-icon" 
            color="#6bcf7f" 
            size="24"
          />
        </div>
      </div>
    </div>
    
    <!-- 周常任务 -->
    <div class="task-section">
      <div class="section-header">
        <div class="title">
          <Icon name="fire-o" />
          <span>周常任务</span>
        </div>
      </div>
      
      <div class="task-list">
        <div 
          v-for="task in weeklyTasks" 
          :key="task.id"
          class="task-item progress-task"
          :class="{ completed: task.completed }"
        >
          <div class="task-icon">{{ task.icon }}</div>
          <div class="task-content">
            <h4>{{ task.title }}</h4>
            <p>{{ task.desc }}</p>
            <div class="task-progress">
              <van-progress 
                :percentage="getTaskProgress(task)" 
                :show-pivot="false"
                :color="task.completed ? '#6bcf7f' : '#667eea'"
                stroke-width="6"
              />
              <span class="progress-text">{{ task.current }}/{{ task.target }}</span>
            </div>
          </div>
          <div class="task-reward">
            <Icon name="diamond-o" color="#ffd93d" size="16" />
            <span>+{{ task.reward }}</span>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 特殊任务 -->
    <div class="task-section">
      <div class="section-header">
        <div class="title">
          <Icon name="star-o" />
          <span>特殊任务</span>
        </div>
      </div>
      
      <div class="task-list">
        <div 
          v-for="task in specialTasks" 
          :key="task.id"
          class="task-item progress-task special"
          :class="{ completed: task.completed }"
        >
          <div class="task-icon">{{ task.icon }}</div>
          <div class="task-content">
            <h4>{{ task.title }}</h4>
            <p>{{ task.desc }}</p>
            <div class="task-progress">
              <van-progress 
                :percentage="getTaskProgress(task)" 
                :show-pivot="false"
                color="linear-gradient(to right, #ff9a9e, #fad0c4)"
                stroke-width="6"
              />
              <span class="progress-text">{{ task.current }}/{{ task.target }}</span>
            </div>
          </div>
          <div class="task-reward">
            <Icon name="diamond-o" color="#ffd93d" size="16" />
            <span>+{{ task.reward }}</span>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 提示信息 -->
    <div class="tip-card">
      <Icon name="info-o" size="18" color="#667eea" />
      <span>完成任务即可获得积分，积分可用于兑换专属奖励</span>
    </div>
  </div>
</template>

<style scoped lang="scss">
.tasks-container {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 30px;
  
  .points-overview {
    position: relative;
    margin: 15px;
    height: 140px;
    border-radius: 16px;
    overflow: hidden;
    box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
    
    .overview-bg {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      
      &::before {
        content: '';
        position: absolute;
        top: -50%;
        right: -10%;
        width: 200px;
        height: 200px;
        background: rgba(255, 255, 255, 0.1);
        border-radius: 50%;
        animation: float 6s ease-in-out infinite;
      }
      
      &::after {
        content: '';
        position: absolute;
        bottom: -30%;
        left: -5%;
        width: 150px;
        height: 150px;
        background: rgba(255, 255, 255, 0.05);
        border-radius: 50%;
        animation: float 8s ease-in-out infinite reverse;
      }
    }
    
    .overview-content {
      position: relative;
      z-index: 1;
      height: 100%;
      display: flex;
      align-items: center;
      justify-content: space-around;
      padding: 20px;
      
      .today-earned {
        text-align: center;
        
        .label {
          font-size: 14px;
          color: rgba(255, 255, 255, 0.9);
          margin-bottom: 8px;
        }
        
        .value {
          font-size: 36px;
          font-weight: bold;
          color: #ffd93d;
          text-shadow: 0 2px 4px rgba(0,0,0,0.2);
        }
      }
      
      .total-points {
        text-align: center;
        
        .points {
          font-size: 48px;
          font-weight: bold;
          color: white;
          line-height: 1;
          text-shadow: 0 2px 4px rgba(0,0,0,0.2);
        }
        
        .label {
          font-size: 13px;
          color: rgba(255, 255, 255, 0.9);
          margin-top: 8px;
        }
      }
    }
  }
  
  .task-section {
    margin: 15px;
    
    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 12px;
      
      .title {
        display: flex;
        align-items: center;
        gap: 8px;
        font-size: 16px;
        font-weight: bold;
        color: #333;
      }
      
      .progress-badge {
        padding: 4px 12px;
        background: #667eea;
        color: white;
        border-radius: 20px;
        font-size: 12px;
        font-weight: bold;
      }
    }
    
    .daily-progress-bar {
      margin-bottom: 15px;
      
      .progress-text {
        text-align: center;
        font-size: 12px;
        color: #999;
        margin-top: 8px;
      }
    }
    
    .task-list {
      .task-item {
        display: flex;
        align-items: center;
        gap: 12px;
        padding: 15px;
        background: white;
        border-radius: 12px;
        margin-bottom: 10px;
        box-shadow: 0 2px 8px rgba(0,0,0,0.05);
        transition: all 0.3s;
        cursor: pointer;
        opacity: 1;
        
        &:active {
          transform: scale(0.98);
        }
        
        &.completed {
          opacity: 0.7;
          
          .task-content {
            h4, p {
              text-decoration: line-through;
              color: #999;
            }
          }
        }
        
        .task-icon {
          width: 45px;
          height: 45px;
          background: #f5f5f5;
          border-radius: 12px;
          display: flex;
          align-items: center;
          justify-content: center;
          font-size: 26px;
          flex-shrink: 0;
        }
        
        .task-content {
          flex: 1;
          
          h4 {
            margin: 0 0 4px;
            font-size: 15px;
            color: #333;
          }
          
          p {
            margin: 0;
            font-size: 13px;
            color: #999;
          }
          
          .task-progress {
            margin-top: 10px;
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
        
        .task-reward {
          display: flex;
          align-items: center;
          gap: 4px;
          padding: 6px 10px;
          background: #fff9e6;
          border-radius: 20px;
          
          span {
            font-size: 13px;
            color: #ffa500;
            font-weight: bold;
          }
        }
        
        .check-icon {
          flex-shrink: 0;
        }
        
        &.special {
          border: 2px solid transparent;
          background: linear-gradient(white, white), 
                      linear-gradient(135deg, #ff9a9e, #fad0c4);
          background-clip: padding-box, border-box;
          background-origin: padding-box, border-box;
        }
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

@keyframes float {
  0%, 100% {
    transform: translateY(0) rotate(0deg);
  }
  50% {
    transform: translateY(-20px) rotate(5deg);
  }
}
</style>

