<script setup>
import { ref } from 'vue';
import { Icon } from '@arco-design/web-vue';

// 定义文案数据
const textData = ref([
  "坚持就是胜利",
  "梦想从不嫌弃人穷",
  "每一次努力都不白费",
  "失败是成功之母",
  "永远不放弃，迎接胜利",
  "不怕路远，只怕志短",
  "勇敢追梦，展现自我",
  "努力不一定成功，但放弃一定失败",
  "从不畏惧挑战，直面未来",
  "相信自己，未来会更好"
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

// 刷新随机文案
function refreshRandomText() {
  getRandomText();
}

// 控制图标显示的状态
const showIcon = ref(false);
// 控制鼠标悬浮在文案时图标显示
function onMouseEnter() {
  showIcon.value = true;
  setTimeout(() => {
    showIcon.value = false;
  },5000);
}

</script>

<template>
  <section id="home">
    <div class="content">
      <h4 class="org">"灯塔"</h4>
      <h5 class="desc">Dispel the haze, guard every heart</h5>
      <div class="bottom">
        <!-- 随机文案 -->
        <span class="text" @mouseenter="onMouseEnter">
          {{ randomText }}
        </span>

        <!-- 鼠标悬浮时显示图标 -->
        <div @mouseenter="onIconEnter">
          <icon-sync
              v-if="showIcon"
              class="sync-icon"
              @click="refreshRandomText"
          />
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
    background-size: 100% 100%;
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
      font-size: 80px;
      transform: translateY(30px);
      opacity: 0;
      animation: slideUp 1s ease-out 0.5s forwards;
    }

    .desc {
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
      bottom: 50px;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    /* 图标样式，初始时隐藏 */
    .sync-icon {
      font-size: 20px;
      margin-left: 10px;
      transition: transform 0.3s ease; /* 设置动画效果，0.3秒平滑过渡 */
    }

    /* 鼠标悬浮时放大图标 */
    .sync-icon:hover {
      transform: scale(1.5);
    }
  }
}
</style>
