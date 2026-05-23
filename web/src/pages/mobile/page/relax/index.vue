<script setup>
import {ref, computed, onMounted} from "vue"
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {useRouter} from "vue-router";
import { Icon, Grid, GridItem, Swipe, SwipeItem, Button, showToast, Calendar, NoticeBar, Popover, Progress } from 'vant';

const router = useRouter()
const showCalendar = ref(false)
const mood = ref('')
const date = ref('')
const showMoodNote = ref(false)
const moodNote = ref('')
const userName = ref('朋友')
const greetingText = ref('')
const streakDays = ref(0) // 连续打卡天数
const todayChecked = ref(false) // 今日是否已打卡
const totalPoints = ref(0) // 累计积分
const showDailyTip = ref(true) // 显示每日提示

// 获取时间段问候语
const getGreeting = () => {
  const hour = new Date().getHours()
  if (hour < 6) return '深夜好'
  if (hour < 9) return '早上好'
  if (hour < 12) return '上午好'
  if (hour < 14) return '中午好'
  if (hour < 18) return '下午好'
  if (hour < 22) return '晚上好'
  return '夜深了'
}

onMounted(() => {
  greetingText.value = getGreeting()
  
  // 从 localStorage 加载数据
  const savedData = localStorage.getItem('relaxSpaceData')
  const today = new Date().toDateString()
  
  if (savedData) {
    const data = JSON.parse(savedData)
    const lastDate = data.lastCheckDate || ''
    
    // 检查是否是新的一天
    if (lastDate === today) {
      // 今天已经打卡过了
      todayChecked.value = true
      streakDays.value = data.streakDays || 0
    } else {
      // 新的一天，重置打卡状态
      todayChecked.value = false
      
      // 检查是否连续打卡（昨天是否打卡）
      if (lastDate) {
        const yesterday = new Date()
        yesterday.setDate(yesterday.getDate() - 1)
        const yesterdayStr = yesterday.toDateString()
        
        if (lastDate === yesterdayStr) {
          // 昨天打卡了，保持连续天数
          streakDays.value = data.streakDays || 0
        } else {
          // 中断了，重置连续天数为0
          streakDays.value = 0
        }
      } else {
        streakDays.value = 0
      }
    }
    
    totalPoints.value = data.totalPoints || 0
    mood.value = data.mood || ''
  } else {
    // 首次使用
    streakDays.value = 0
    todayChecked.value = false
    totalPoints.value = 0
  }
})

const formatDate = (date) => {
  return `${date.getMonth() + 1}/${date.getDate()}`;
};

const onConfirmCalendar = (value) => {
  showCalendar.value = false;
  date.value = formatDate(value);
};

const menus = [
  {
    title: "树洞倾诉",
    icon: "comment-circle", 
    color: "#ff9a9e",
    path: "/m/page/relax/treehole"
  },
  {
    title: "音乐广场",
    icon: "music",
    color: "#a18cd1",
    path: "/m/page/relax/music"
  },
  {
    title: "呼吸冥想",
    icon: "flower-o",
    color: "#84fab0",
    path: "/m/page/relax/meditation"
  },
  {
    title: "AI 陪伴",
    icon: "friends-o",
    color: "#ff9a9e",
    path: "/m/page/relax/chat"
  },
  {
    title: "心理测试",
    icon: "notes-o",
    color: "#fccb90",
    path: "/m/page/relax-test"
  },
  {
    title: "白噪音",
    icon: "volume-o",
    color: "#e0c3fc",
    path: "/m/page/relax/whitenoise"
  },
  {
    title: "解压百宝箱",
    icon: "apps-o",
    color: "#ff6b6b",
    path: "/m/page/relax/tools"
  },
  {
    title: "电子木鱼",
    icon: "bell",
    color: "#e0c3fc",
    path: "/m/page/relax/game/wood-fish"
  },
  {
    title: "打地鼠",
    icon: "smile-o",
    color: "#ffecd2",
    path: "/m/page/relax/game/whac-a-mole"
  }
]

const banners = [
  { title: "每日冥想", desc: "给自己5分钟，放空大脑", color: "linear-gradient(120deg, #84fab0 0%, #8fd3f4 100%)", icon: "flower-o" },
  { title: "心情日历", desc: "记录当下的每一个感动", color: "linear-gradient(120deg, #fccb90 0%, #d57eeb 100%)", icon: "calendar-o" },
  { title: "解压工具", desc: "捏泡泡、涂鸦，释放压力", color: "linear-gradient(120deg, #ff9a9e 0%, #fecfef 100%)", icon: "apps-o" },
]

const moodList = [
  { icon: '😊', label: '开心' },
  { icon: '😐', label: '平淡' },
  { icon: '😔', label: '低落' },
  { icon: '😡', label: '烦躁' },
  { icon: '😴', label: '疲惫' },
]

const handleTo = (path) => {
  if (path.startsWith('/')) {
    showToast({
        message: '加载中...',
        duration: 500
    });
    router.push(path).catch(err => {
        showToast('无法打开页面');
        console.error(err);
    })
  } else {
    showToast({
      message: '功能正在精心打磨中，敬请期待~',
      icon: 'like-o'
    })
  }
}

const handleMoodSelect = (item) => {
  mood.value = item.label
  showMoodNote.value = true
}

const saveMood = () => {
  if (!mood.value) return showToast('请选择心情')
  
  const today = new Date().toDateString()
  const isFirstCheckToday = !todayChecked.value
  
  // 如果是首次打卡，获得打卡积分
  let earnedPoints = 0
  if (isFirstCheckToday) {
    earnedPoints = 5
  }
  
  // 保存心情记录到主数据
  const data = {
    streakDays: isFirstCheckToday ? streakDays.value + 1 : streakDays.value,
    todayChecked: true,
    totalPoints: totalPoints.value + earnedPoints,
    mood: mood.value,
    moodNote: moodNote.value,
    lastCheckDate: today
  }
  
  // 同时保存到心情日历
  const moodRecords = JSON.parse(localStorage.getItem('moodRecords') || '{}')
  moodRecords[today] = {
    mood: mood.value,
    note: moodNote.value || ''
  }
  localStorage.setItem('moodRecords', JSON.stringify(moodRecords))
  
  // 如果是首次打卡，同步完成"记录心情"每日任务
  if (isFirstCheckToday) {
    const tasksData = JSON.parse(localStorage.getItem('dailyTasks') || '{}')
    
    // 确保任务数据存在且是今天的
    if (!tasksData.lastDate || tasksData.lastDate !== today) {
      tasksData.lastDate = today
      tasksData.dailyCompleted = [false, false, false, false]
      tasksData.todayEarned = 0
    }
    
    // 完成"记录心情"任务（第一个任务）
    if (!tasksData.dailyCompleted[0]) {
      tasksData.dailyCompleted[0] = true
      tasksData.todayEarned = (tasksData.todayEarned || 0) + 5
      tasksData.totalPoints = (tasksData.totalPoints || 0) + 5
      earnedPoints += 5 // 任务额外奖励5积分
      data.totalPoints += 5
    }
    
    // 更新周任务进度（连续打卡7天）
    if (!tasksData.weeklyProgress) {
      tasksData.weeklyProgress = [0, 0, 0]
    }
    tasksData.weeklyProgress[0] = data.streakDays
    
    localStorage.setItem('dailyTasks', JSON.stringify(tasksData))
  }
  
  // 更新状态
  streakDays.value = data.streakDays
  todayChecked.value = true
  totalPoints.value = data.totalPoints
  
  localStorage.setItem('relaxSpaceData', JSON.stringify(data))
  
  showMoodNote.value = false
  moodNote.value = '' // 清空备注
  
  showToast({
    message: isFirstCheckToday 
      ? `打卡成功！连续${data.streakDays}天，获得${earnedPoints}积分 ✨` 
      : `心情已更新：今天很${mood.value}`,
    icon: 'smile-o',
    duration: 2000
  })
}

const handleBannerClick = (banner) => {
  if (banner.title.includes('冥想')) {
    handleTo('/m/page/relax/meditation')
    return
  }
  if (banner.title.includes('心情') || banner.title.includes('日历')) {
    handleTo('/m/page/relax/mood-calendar')
    return
  }
  if (banner.title.includes('解压工具') || banner.title.includes('工具')) {
    handleTo('/m/page/relax/tools')
    return
  }
  showToast('功能正在完善中')
}

</script>

<template>
  <div class="relax-container">
    <BackStatusBar title="减压空间"></BackStatusBar>

    <!-- 每日提示横幅 -->
    <van-notice-bar
      v-if="showDailyTip"
      left-icon="volume-o"
      text="坚持记录心情，累计积分可以兑换专属头像哦~"
      closeable
      @close="showDailyTip = false"
      color="#ff9a9e"
      background="#fff0f0"
    />

    <!-- 顶部问候与心情 -->
    <div class="header-section">
      <div class="greeting">
        <h2>{{ greetingText }}, {{ userName }} 👋</h2>
        <p>今天心情怎么样？</p>
        <div class="stats-row">
          <div class="stat-item">
            <Icon name="fire-o" color="#ff6b6b" size="16" />
            <span>连续{{ streakDays }}天</span>
          </div>
          <div class="stat-item">
            <Icon name="diamond-o" color="#ffd93d" size="16" />
            <span>积分{{ totalPoints }}</span>
          </div>
          <div class="stat-item" v-if="todayChecked">
            <Icon name="checked" color="#6bcf7f" size="16" />
            <span>今日已打卡</span>
          </div>
          <div class="stat-item achievements-btn" @click.stop="router.push('/m/page/relax/achievements')">
            <Icon name="award-o" color="#ffd93d" size="16" />
            <span>成就</span>
          </div>
        </div>
      </div>
      <div class="mood-selector">
        <div 
          class="mood-item" 
          v-for="item in moodList" 
          :key="item.label"
          @click="handleMoodSelect(item)"
          :class="{ active: mood === item.label }"
        >
          <span class="emoji">{{ item.icon }}</span>
          <span class="label">{{ item.label }}</span>
        </div>
      </div>
    </div>

    <!-- 功能导航网格 -->
    <div class="menu-grid">
      <div class="section-title">功能探索</div>
      <van-grid :column-num="3" :gutter="10" :border="false">
        <van-grid-item 
          v-for="item in menus" 
          :key="item.title" 
          @click="handleTo(item.path)"
          class="custom-grid-item"
        >
          <div class="icon-wrapper" :style="{ background: item.color }">
            <Icon :name="item.icon" color="#fff" size="24" />
          </div>
          <span class="grid-title">{{ item.title }}</span>
        </van-grid-item>
      </van-grid>
    </div>

    <!-- 精选活动轮播 -->
    <div class="banner-section">
      <div class="section-title">每日精选</div>
      <van-swipe class="my-swipe" :autoplay="3000" indicator-color="white" :show-indicators="false">
        <van-swipe-item v-for="(banner, index) in banners" :key="index">
          <div class="banner-card" :style="{ background: banner.color }">
            <div class="banner-info">
              <h3>{{ banner.title }}</h3>
              <p>{{ banner.desc }}</p>
              <button class="banner-btn" @click="handleBannerClick(banner)">去体验</button>
            </div>
            <Icon :name="banner.icon" class="banner-icon" />
          </div>
        </van-swipe-item>
      </van-swipe>
    </div>

    <!-- 心理小贴士 -->
    <div class="tips-section">
      <div class="section-title">心理小贴士</div>
      <div class="tip-card">
        <div class="tip-header">
          <Icon name="bulb-o" color="#ff9a9e" size="20" />
          <span>情绪管理</span>
        </div>
        <div class="tip-content">
          当你感到焦虑时，尝试"4-7-8"呼吸法：吸气4秒，屏息7秒，呼气8秒。重复4次，能有效缓解紧张情绪。
        </div>
      </div>
    </div>

    <!-- 任务&打卡入口 -->
    <div class="action-cards">
      <div class="action-card" @click="router.push('/m/page/relax/tasks')">
        <div class="card-icon">✅</div>
        <div class="card-content">
          <h4>每日任务</h4>
          <p>完成任务获得积分</p>
        </div>
        <Icon name="arrow" color="#999" />
      </div>
      
      <div class="action-card" @click="showCalendar = true">
        <div class="card-icon">📅</div>
        <div class="card-content">
          <h4>打卡日历</h4>
          <p>{{ date || '养成好习惯' }}</p>
        </div>
        <Icon name="arrow" color="#999" />
      </div>
    </div>

    <van-calendar v-model:show="showCalendar" @confirm="onConfirmCalendar" />
    
    <!-- 心情记录弹窗 -->
    <van-popup
      v-model:show="showMoodNote"
      position="bottom"
      round
      :style="{ height: '65%' }"
      closeable
    >
      <div class="mood-note-popup">
        <div class="popup-header">
          <div class="emoji-large">{{ moodList.find(m => m.label === mood)?.icon || '😊' }}</div>
          <h3>记录此刻的心情</h3>
          <p class="hint">今天你感觉{{ mood }}</p>
        </div>
        
        <div class="note-input-area">
          <textarea 
            v-model="moodNote" 
            placeholder="想说点什么吗？（选填）&#10;记录下此刻的感受，或者发生了什么事..."
            maxlength="200"
            rows="6"
          ></textarea>
          <div class="char-count">{{ moodNote.length }}/200</div>
        </div>
        
        <div class="quick-tags">
          <div class="tag-title">快速标签：</div>
          <div class="tags-list">
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '工作'">工作</span>
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '学习'">学习</span>
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '感情'">感情</span>
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '家庭'">家庭</span>
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '健康'">健康</span>
            <span class="tag" @click="moodNote += (moodNote ? ' ' : '') + '朋友'">朋友</span>
          </div>
        </div>
        
        <van-button type="primary" block round @click="saveMood" class="save-btn">
          保存心情记录
        </van-button>
      </div>
    </van-popup>
  </div>
</template>

<style scoped lang="scss">
.relax-container {
  min-height: 100vh;
  background-color: #f7f8fa;
  padding-bottom: 30px;

  .section-title {
    font-size: 16px;
    font-weight: bold;
    color: #333;
    margin-bottom: 12px;
    padding-left: 5px;
    border-left: 3px solid #ff9a9e;
    line-height: 1;
  }

  .header-section {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    padding: 20px;
    margin-bottom: 15px;
    border-bottom-left-radius: 20px;
    border-bottom-right-radius: 20px;
    box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
    position: relative;
    overflow: hidden;
    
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

    .greeting {
      margin-bottom: 20px;
      position: relative;
      z-index: 1;
      
      h2 {
        margin: 0;
        font-size: 24px;
        color: white;
        font-weight: bold;
        text-shadow: 0 2px 4px rgba(0,0,0,0.1);
      }
      p {
        margin: 8px 0 12px;
        color: rgba(255, 255, 255, 0.9);
        font-size: 14px;
      }
      
      .stats-row {
        display: flex;
        gap: 15px;
        flex-wrap: wrap;
        
        .stat-item {
          display: flex;
          align-items: center;
          gap: 4px;
          padding: 4px 12px;
          background: rgba(255, 255, 255, 0.2);
          border-radius: 20px;
          backdrop-filter: blur(10px);
          
          span {
            font-size: 12px;
            color: white;
            font-weight: 500;
          }
        }
      }
    }

    .mood-selector {
      display: flex;
      justify-content: space-between;
      position: relative;
      z-index: 1;
      
      .mood-item {
        display: flex;
        flex-direction: column;
        align-items: center;
        padding: 10px 8px;
        border-radius: 16px;
        background: rgba(255, 255, 255, 0.15);
        backdrop-filter: blur(10px);
        transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
        cursor: pointer;
        border: 2px solid transparent;
        
        &:active {
          transform: scale(0.95);
        }
        
        &.active {
          background: white;
          transform: scale(1.1);
          box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
          border-color: rgba(255, 215, 0, 0.5);
          
          .label { 
            color: #667eea; 
            font-weight: bold; 
          }
          
          .emoji {
            animation: bounce 0.5s ease;
          }
        }

        .emoji {
          font-size: 28px;
          margin-bottom: 4px;
        }
        .label {
          font-size: 11px;
          color: white;
          font-weight: 500;
        }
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
  
  @keyframes bounce {
    0%, 100% {
      transform: scale(1);
    }
    50% {
      transform: scale(1.2);
    }
  }

  .recommendation-section {
    padding: 0 15px;
    margin-bottom: 20px;

    .rec-card {
      background: linear-gradient(135deg, #fff6e5 0%, #fff 100%);
      border: 1px solid #ffeacc;
      border-radius: 16px;
      padding: 15px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      box-shadow: 0 4px 12px rgba(255, 160, 0, 0.1);

      .rec-left {
        flex: 1;
        margin-right: 10px;
        
        .rec-title {
          font-size: 15px;
          font-weight: bold;
          color: #ff9c00;
          margin-bottom: 6px;
          display: flex;
          align-items: center;
          gap: 5px;
        }
        
        .rec-desc {
          font-size: 12px;
          color: #666;
          line-height: 1.4;
        }
      }

      .rec-right {
        .rec-btn {
          background: #ff9c00;
          color: white;
          border: none;
          padding: 6px 14px;
          border-radius: 20px;
          font-size: 12px;
          font-weight: 500;
          box-shadow: 0 2px 6px rgba(255, 156, 0, 0.3);
        }
      }
    }
  }

  .menu-grid {
    padding: 0 15px;
    margin-bottom: 20px;

    .custom-grid-item {
      :deep(.van-grid-item__content) {
        background: transparent;
        padding: 10px 0;
      }

      .icon-wrapper {
        width: 48px;
        height: 48px;
        border-radius: 16px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-bottom: 8px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
      }

      .grid-title {
        font-size: 13px;
        color: #333;
        font-weight: 500;
      }
    }
  }

  .banner-section {
    padding: 0 15px;
    margin-bottom: 20px;

    .banner-card {
      height: 120px;
      border-radius: 16px;
      padding: 20px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      position: relative;
      overflow: hidden;

      .banner-info {
        position: relative;
        z-index: 1;
        h3 {
          margin: 0 0 8px;
          font-size: 18px;
          color: white;
        }
        p {
          margin: 0 0 15px;
          font-size: 13px;
          color: rgba(255,255,255,0.9);
        }
        .banner-btn {
          padding: 4px 12px;
          border-radius: 15px;
          background: white;
          color: #333;
          border: none;
          font-size: 12px;
          font-weight: bold;
        }
      }

      .banner-icon {
        font-size: 80px;
        color: rgba(255,255,255,0.2);
        position: absolute;
        right: -10px;
        bottom: -10px;
        transform: rotate(-15deg);
      }
    }
  }

  .tips-section {
    padding: 0 15px;
    margin-bottom: 20px;

    .tip-card {
      background: white;
      border-radius: 12px;
      padding: 15px;
      border-left: 4px solid #ff9a9e;
      box-shadow: 0 2px 8px rgba(0,0,0,0.03);

      .tip-header {
        display: flex;
        align-items: center;
        margin-bottom: 10px;
        font-weight: bold;
        color: #333;
        gap: 6px;
      }

      .tip-content {
        font-size: 14px;
        color: #666;
        line-height: 1.6;
        text-align: justify;
      }
    }
  }

  .action-cards {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 10px;
    margin: 0 15px 15px;
    
    .action-card {
      background: white;
      padding: 15px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      gap: 10px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.05);
      cursor: pointer;
      transition: all 0.3s;
      
      &:active {
        transform: scale(0.98);
      }
      
      .card-icon {
        font-size: 32px;
      }
      
      .card-content {
        flex: 1;
        
        h4 {
          margin: 0 0 4px;
          font-size: 14px;
          color: #333;
          font-weight: bold;
        }
        
        p {
          margin: 0;
          font-size: 12px;
          color: #999;
        }
      }
    }
  }
  
  .mood-note-popup {
    padding: 25px 20px;
    height: 100%;
    display: flex;
    flex-direction: column;
    
    .popup-header {
      text-align: center;
      margin-bottom: 25px;
      
      .emoji-large {
        font-size: 60px;
        margin-bottom: 10px;
        animation: bounce 1s ease infinite;
      }
      
      h3 {
        margin: 0 0 8px;
        font-size: 20px;
        color: #333;
      }
      
      .hint {
        margin: 0;
        font-size: 14px;
        color: #999;
      }
    }
    
    .note-input-area {
      position: relative;
      margin-bottom: 20px;
      
      textarea {
        width: 100%;
        padding: 15px;
        border: 2px solid #f0f0f0;
        border-radius: 12px;
        font-size: 15px;
        line-height: 1.6;
        resize: none;
        transition: border-color 0.3s;
        
        &:focus {
          outline: none;
          border-color: #667eea;
        }
        
        &::placeholder {
          color: #ccc;
        }
      }
      
      .char-count {
        position: absolute;
        bottom: 10px;
        right: 15px;
        font-size: 12px;
        color: #999;
      }
    }
    
    .quick-tags {
      margin-bottom: 25px;
      
      .tag-title {
        font-size: 13px;
        color: #666;
        margin-bottom: 10px;
      }
      
      .tags-list {
        display: flex;
        flex-wrap: wrap;
        gap: 8px;
        
        .tag {
          padding: 6px 14px;
          background: #f5f5f5;
          border-radius: 20px;
          font-size: 13px;
          color: #666;
          cursor: pointer;
          transition: all 0.3s;
          
          &:active {
            background: #667eea;
            color: white;
            transform: scale(0.95);
          }
        }
      }
    }
    
    .save-btn {
      margin-top: auto;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      border: none;
      height: 48px;
      font-size: 16px;
      font-weight: bold;
      box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
    }
  }
}
</style>
