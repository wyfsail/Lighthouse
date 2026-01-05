<script setup>
import { ref } from 'vue';
import { Icon, Message } from '@arco-design/web-vue';

// 定义文案数据
const textData = ref([
  "每一次坚持，都是通往梦想的关键一步，不放弃就能看到希望的曙光。",
  "成功的路上没有捷径，只有日复一日的努力和坚定不移的信念。",
  "即使前方充满荆棘，也要勇敢迈步，因为每一步都能让你更强大。",
  "别轻言放弃，最黑暗的时刻往往是曙光即将到来的时候。",
  "梦想并不遥远，只要你勇敢追寻，努力的每一天都会靠近它。",
  "成功并非一蹴而就，每一个小小的进步都是走向目标的重要一环。",
  "路的尽头，往往隐藏着最耀眼的风景，坚持下去，你一定会到达。",
  "无论你现在多么迷茫，只要继续努力，总有一天会迎来转机。",
  "勇敢追梦，即使跌倒也无怨无悔，因为每一次跌倒都带来成长。",
  "坚定自己的信念，跨越眼前的困难，未来的成功属于敢于拼搏的人。",
  "努力的每一天，都是实现梦想的积累，别放弃，因为离成功已经不远。",
  "每一次挑战自己，都是突破极限的过程，努力与坚持必定会有回报。",
  "成功并不容易，但只要你足够坚定，最终会找到属于自己的那条路。",
  "每一次坚持，都是对自己信心的提升，不怕困难，终会收获胜利。",
  "不要轻言放弃，你的努力正在悄悄积累，成功的那一天终将到来。"
]);


// 随机选择一条文案
const randomText = ref('');

// 初始化随机文案
function getRandomText() {
  const randomIndex = Math.floor(Math.random() * textData.value.length); // 获取随机索引
  randomText.value = textData.value[randomIndex]; // 设置随机文案
}

// 初始化时获取一条随机文案
getRandomText();

// 添加过渡动画控制
const isTextVisible = ref(false);
setTimeout(() => {
  isTextVisible.value = true;
}, 1800);

// 优化随机文案切换函数
function refreshRandomText() {
  isTextVisible.value = false;
  setTimeout(() => {
    getRandomText();
    isTextVisible.value = true;
  }, 300);
}

// 添加复制功能
async function copyText() {
  try {
    await navigator.clipboard.writeText(randomText.value);
    Message.success('文案已复制到剪贴板');
  } catch (err) {
    Message.error('复制失败，请重试');
  }
}

// 控制图标显示的状态
const showIcon = ref(false);

// 添加定时器引用
let hideIconTimer = null;

// 鼠标进入文案区域时显示图标
function onMouseEnter() {
  // 清除可能存在的定时器
  if (hideIconTimer) {
    clearTimeout(hideIconTimer);
  }
  showIcon.value = true;
}

// 鼠标离开文案区域时设置定时器隐藏图标
function onMouseLeave() {
  hideIconTimer = setTimeout(() => {
    showIcon.value = false;
  }, 500);
}

// 鼠标进入图标组时清除隐藏定时器
function onIconGroupEnter() {
  if (hideIconTimer) {
    clearTimeout(hideIconTimer);
  }
}

// 鼠标离开图标组时设置隐藏定时器
function onIconGroupLeave() {
  hideIconTimer = setTimeout(() => {
    showIcon.value = false;
  }, 300);
}

</script>

<template>
  <section id="home">
    <div class="content">
      <h4 class="org">"基于Spring Boot+Flutter的学生异常行为智能识别与预警平台"</h4>
      <h5 class="desc">Dispel the haze, guard every heart</h5>
      <div class="bottom">
        <span 
          class="text" 
          @mouseenter="onMouseEnter" 
          @mouseleave="onMouseLeave"
          :class="{ 'fade-enter': isTextVisible, 'fade-leave': !isTextVisible }"
        >
          {{ randomText }}
        </span>
        <div 
          class="icon-group"
          v-if="showIcon"
          @mouseenter="onIconGroupEnter"
          @mouseleave="onIconGroupLeave"
        >
          <icon-sync class="sync-icon" @click="refreshRandomText" />
          <icon-copy class="copy-icon" @click="copyText" />
        </div>
      </div>
    </div>
  </section>
</template>

<style scoped lang="scss">
#home {
  height: calc(100vh - 60px);

  .content {
    background: url("@/assets/images/computer/background.jpg");
    background-color: #1a1a1a; /* Fallback color */
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    height: 100%;
    position: relative;
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;

    h5, h4 {
      margin-block-start: 0;
      margin-block-end: 0;
    }

    .logo {
      font-size: 30px;
    }

    .org {
      position: absolute;
      top: 180px;
      font-size: 50px;
      transform: translateY(30px);
      opacity: 0;
      animation: slideUp 1s ease-out 0.5s forwards;
    }

    .desc {
      position: absolute;
      top: 280px;
      font-size: 20px;
      transform: translateY(30px);
      opacity: 0;
      animation: slideUp 1s ease-out 1s forwards;
    }

    @keyframes slideUp {
      from {
        transform: translateY(30px);
        opacity: 0;
      }
      to {
        transform: translateY(0);
        opacity: 1;
      }
    }

    .logo, .org, .desc, .bottom {
      color: #fff;
      margin-bottom: 20px;
      text-align: center;
    }

    .bottom {
      position: absolute;
      bottom: 60px;
      display: flex;
      align-items: center;
      justify-content: center;

      .text {
        transition: opacity 0.6s ease;
        cursor: pointer;
      }
      
      .fade-enter {
        opacity: 1;
      }
      
      .fade-leave {
        opacity: 0;
      }

      .icon-group {
        display: flex;
        gap: 10px;
        margin-left: 10px;
      }

      .sync-icon,
      .copy-icon {
        font-size: 20px;
        cursor: pointer;
        transition: transform 0.3s ease;
        
        &:hover {
          transform: scale(1.2);
          color: #e6e6e6;
        }
      }
    }
  }
}
</style>
