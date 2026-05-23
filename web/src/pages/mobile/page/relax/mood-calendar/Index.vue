<script setup>
import { ref, computed, onMounted } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, Calendar, showToast } from 'vant';

const currentDate = ref(new Date());
const selectedDate = ref(new Date());
const moodRecords = ref({});
const showCalendar = ref(true);
const monthStats = ref({
  happy: 0,
  calm: 0,
  sad: 0,
  angry: 0,
  tired: 0
});

const moodEmojis = {
  '开心': '😊',
  '平淡': '😐',
  '低落': '😔',
  '烦躁': '😡',
  '疲惫': '😴'
};

const moodColors = {
  '开心': '#ffd93d',
  '平淡': '#b8b8b8',
  '低落': '#6c91c2',
  '烦躁': '#ff6b6b',
  '疲惫': '#a18cd1'
};

onMounted(() => {
  loadMoodRecords();
  calculateMonthStats();
});

const loadMoodRecords = () => {
  const saved = localStorage.getItem('moodRecords');
  if (saved) {
    moodRecords.value = JSON.parse(saved);
  }
};

const calculateMonthStats = () => {
  const stats = {
    happy: 0,
    calm: 0,
    sad: 0,
    angry: 0,
    tired: 0
  };
  
  Object.values(moodRecords.value).forEach(record => {
    if (record.mood === '开心') stats.happy++;
    else if (record.mood === '平淡') stats.calm++;
    else if (record.mood === '低落') stats.sad++;
    else if (record.mood === '烦躁') stats.angry++;
    else if (record.mood === '疲惫') stats.tired++;
  });
  
  monthStats.value = stats;
};

const formatDate = (date) => {
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
};

const onDayClick = (date) => {
  selectedDate.value = date;
  const key = formatDate(date);
  if (moodRecords.value[key]) {
    showToast({
      message: `${moodEmojis[moodRecords.value[key].mood]} ${moodRecords.value[key].mood}\n${moodRecords.value[key].note || ''}`,
      duration: 3000
    });
  }
};

const dayFormatter = (day) => {
  const key = formatDate(day.date);
  const record = moodRecords.value[key];
  
  if (record) {
    day.topInfo = moodEmojis[record.mood];
    day.className = 'has-mood';
  }
  
  return day;
};

const totalDays = computed(() => {
  return Object.keys(moodRecords.value).length;
});

const dominantMood = computed(() => {
  const stats = monthStats.value;
  const max = Math.max(stats.happy, stats.calm, stats.sad, stats.angry, stats.tired);
  
  if (max === 0) return { mood: '未知', emoji: '🤔' };
  
  if (max === stats.happy) return { mood: '开心', emoji: '😊' };
  if (max === stats.calm) return { mood: '平淡', emoji: '😐' };
  if (max === stats.sad) return { mood: '低落', emoji: '😔' };
  if (max === stats.angry) return { mood: '烦躁', emoji: '😡' };
  return { mood: '疲惫', emoji: '😴' };
});

const getProgress = (count) => {
  if (totalDays.value === 0) return 0;
  return Math.round((count / totalDays.value) * 100);
};
</script>

<template>
  <div class="mood-calendar-container">
    <BackStatusBar title="心情日历" />
    
    <!-- 统计卡片 -->
    <div class="stats-card">
      <div class="stats-header">
        <div class="left">
          <div class="emoji-big">{{ dominantMood.emoji }}</div>
          <div class="info">
            <h3>本月主导心情</h3>
            <p>{{ dominantMood.mood }}</p>
          </div>
        </div>
        <div class="right">
          <div class="total-days">
            <span class="number">{{ totalDays }}</span>
            <span class="label">天记录</span>
          </div>
        </div>
      </div>
      
      <div class="mood-distribution">
        <div class="dist-title">心情分布</div>
        <div class="dist-list">
          <div class="dist-item">
            <span class="emoji">😊</span>
            <div class="progress-wrap">
              <van-progress 
                :percentage="getProgress(monthStats.happy)" 
                :show-pivot="false"
                color="#ffd93d"
                track-color="#f5f5f5"
                stroke-width="8"
              />
            </div>
            <span class="count">{{ monthStats.happy }}天</span>
          </div>
          
          <div class="dist-item">
            <span class="emoji">😐</span>
            <div class="progress-wrap">
              <van-progress 
                :percentage="getProgress(monthStats.calm)" 
                :show-pivot="false"
                color="#b8b8b8"
                track-color="#f5f5f5"
                stroke-width="8"
              />
            </div>
            <span class="count">{{ monthStats.calm }}天</span>
          </div>
          
          <div class="dist-item">
            <span class="emoji">😔</span>
            <div class="progress-wrap">
              <van-progress 
                :percentage="getProgress(monthStats.sad)" 
                :show-pivot="false"
                color="#6c91c2"
                track-color="#f5f5f5"
                stroke-width="8"
              />
            </div>
            <span class="count">{{ monthStats.sad }}天</span>
          </div>
          
          <div class="dist-item">
            <span class="emoji">😡</span>
            <div class="progress-wrap">
              <van-progress 
                :percentage="getProgress(monthStats.angry)" 
                :show-pivot="false"
                color="#ff6b6b"
                track-color="#f5f5f5"
                stroke-width="8"
              />
            </div>
            <span class="count">{{ monthStats.angry }}天</span>
          </div>
          
          <div class="dist-item">
            <span class="emoji">😴</span>
            <div class="progress-wrap">
              <van-progress 
                :percentage="getProgress(monthStats.tired)" 
                :show-pivot="false"
                color="#a18cd1"
                track-color="#f5f5f5"
                stroke-width="8"
              />
            </div>
            <span class="count">{{ monthStats.tired }}天</span>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 日历 -->
    <div class="calendar-section">
      <div class="section-title">
        <Icon name="calendar-o" />
        <span>心情历程</span>
      </div>
      <div class="calendar-wrap">
        <van-calendar
          v-model:show="showCalendar"
          type="single"
          :show-confirm="false"
          :formatter="dayFormatter"
          :min-date="new Date(2024, 0, 1)"
          :max-date="new Date()"
          @select="onDayClick"
          :poppable="false"
          :show-title="true"
          :show-subtitle="true"
        />
      </div>
    </div>
    
    <!-- 提示信息 -->
    <div class="tip-card">
      <Icon name="info-o" size="18" color="#667eea" />
      <span>点击日期查看当天的心情记录</span>
    </div>
  </div>
</template>

<style scoped lang="scss">
.mood-calendar-container {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 30px;
  
  .stats-card {
    margin: 15px;
    background: white;
    border-radius: 16px;
    padding: 20px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.05);
    
    .stats-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 25px;
      padding-bottom: 20px;
      border-bottom: 1px solid #f0f0f0;
      
      .left {
        display: flex;
        align-items: center;
        gap: 15px;
        
        .emoji-big {
          font-size: 50px;
          animation: bounce 2s ease-in-out infinite;
        }
        
        .info {
          h3 {
            margin: 0 0 5px;
            font-size: 14px;
            color: #999;
            font-weight: normal;
          }
          
          p {
            margin: 0;
            font-size: 22px;
            color: #333;
            font-weight: bold;
          }
        }
      }
      
      .right {
        .total-days {
          display: flex;
          flex-direction: column;
          align-items: center;
          padding: 10px 15px;
          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
          border-radius: 12px;
          
          .number {
            font-size: 28px;
            font-weight: bold;
            color: white;
            line-height: 1;
          }
          
          .label {
            font-size: 11px;
            color: rgba(255, 255, 255, 0.9);
            margin-top: 4px;
          }
        }
      }
    }
    
    .mood-distribution {
      .dist-title {
        font-size: 15px;
        color: #333;
        font-weight: bold;
        margin-bottom: 15px;
      }
      
      .dist-list {
        display: flex;
        flex-direction: column;
        gap: 12px;
        
        .dist-item {
          display: flex;
          align-items: center;
          gap: 10px;
          
          .emoji {
            font-size: 24px;
            width: 30px;
            text-align: center;
          }
          
          .progress-wrap {
            flex: 1;
          }
          
          .count {
            font-size: 13px;
            color: #666;
            width: 45px;
            text-align: right;
          }
        }
      }
    }
  }
  
  .calendar-section {
    margin: 0 15px 20px;
    background: white;
    border-radius: 16px;
    padding: 15px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.05);
    
    .section-title {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 16px;
      font-weight: bold;
      color: #333;
      margin-bottom: 10px;
    }
    
    .calendar-wrap {
      :deep(.van-calendar) {
        background: transparent;
        
        .van-calendar__header {
          box-shadow: none;
        }
        
        .van-calendar__day {
          &.has-mood {
            .van-calendar__top-info {
              font-size: 18px;
            }
          }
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
    }
  }
}

@keyframes bounce {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.05);
  }
}
</style>






