<script setup>
import { ref } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import WoodFish from './WoodFish.vue';
import WhacAMole from './WhacAMole.vue';

const activeGame = ref(null);

const games = [
  {
    id: 'woodfish',
    title: '电子木鱼',
    desc: '敲击积攒功德，净化心灵',
    icon: '🔔',
    color: '#333'
  },
  {
    id: 'whacamole',
    title: '功德大作战',
    desc: '暴揍烦恼，解压必备 (消耗功德)',
    icon: '🔨',
    color: '#ff4d4f'
  }
];

const selectGame = (id) => {
  activeGame.value = id;
};

const closeGame = () => {
  activeGame.value = null;
};
</script>

<template>
  <!-- Game Views -->
  <div v-if="activeGame === 'woodfish'" class="fullscreen-game">
    <WoodFish @back="closeGame" />
  </div>
  <div v-else-if="activeGame === 'whacamole'" class="fullscreen-game">
    <WhacAMole @back="closeGame" />
  </div>

  <!-- Game Menu -->
  <div v-else class="game-menu">
    <BackStatusBar title="解压游戏中心" />
    
    <div class="menu-list">
      <div 
        v-for="game in games" 
        :key="game.id" 
        class="game-card"
        :style="{ borderLeftColor: game.color }"
        @click="selectGame(game.id)"
      >
        <div class="icon-box" :style="{ background: game.color }">{{ game.icon }}</div>
        <div class="info">
          <h3>{{ game.title }}</h3>
          <p>{{ game.desc }}</p>
        </div>
        <div class="arrow">
          <van-icon name="arrow" color="#ccc" />
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.fullscreen-game {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  z-index: 9999; // 提高层级，确保覆盖所有全局导航栏
  background: white;
}

.game-menu {
  min-height: 100vh;
  background: #f7f8fa;
  
  .menu-list {
    padding: 20px;
    display: flex;
    flex-direction: column;
    gap: 15px;
    
    .game-card {
      background: white;
      padding: 20px;
      border-radius: 16px;
      display: flex;
      align-items: center;
      gap: 15px;
      box-shadow: 0 4px 12px rgba(0,0,0,0.05);
      border-left: 5px solid transparent;
      transition: transform 0.2s;
      
      &:active {
        transform: scale(0.98);
      }
      
      .icon-box {
        width: 50px;
        height: 50px;
        border-radius: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 24px;
        color: white;
      }
      
      .info {
        flex: 1;
        h3 {
          margin: 0 0 5px;
          font-size: 16px;
          color: #333;
        }
        p {
          margin: 0;
          font-size: 12px;
          color: #999;
        }
      }
    }
  }
}
</style>
