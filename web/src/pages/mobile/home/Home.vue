<script setup>
import Menu from './components/Menu.vue'
import {router} from "@/router/index.js";
import HomeMenu from "@/components/mobile/menu/HomeMenu.vue";
import Icon from "@/components/global/Icon/index.vue"
import {shallowReactive} from "vue";
import {showToast} from "vant";

const status = shallowReactive({
  menu: true,
  active: false
})

const features = [
  {
    title: '智能社区',
    desc: '博客论坛一体化，打造活跃社区生态',
    icon: 'mobile-home-blog'
  },
  {
    title: '数据分析',
    desc: '深度洞察用户行为，智能数据可视化',
    icon: 'mobile-home-data'
  },
  {
    title: 'AIGC创作',
    desc: '一键生成高质量内容，激发创作灵感',
    icon: 'mobile-home-aigc'
  },
  {
    title: '虚拟数字人',
    desc: '打造专属数字形象，提供智能交互体验',
    icon: 'mobile-home-smart'
  }
]

const handleLogin = () => {
  router.push("/m/login");
}

const handleAbout = () => {
  showToast('关于页面开发中')
}
</script>

<template>
  <Menu v-model:active="status.active"></Menu>
  <HomeMenu direction="right" v-model:active="status.active" :menu="status.menu">
    <div class="item" @click="handleLogin"><span>登录</span></div>
    <div class="item" @click="handleAbout"><span>关于</span></div>
  </HomeMenu>
  
  <div class="content">
    <div class="header">
      <h1>智能创作平台</h1>
      <p class="subtitle">让创作更简单，让分享更有趣</p>
    </div>

    <div class="features">
      <div v-for="(feature, index) in features" :key="index" class="feature-card">
        <div class="icon-wrapper">
          <Icon :name="feature.icon"></Icon>
        </div>
        <h3>{{ feature.title }}</h3>
        <p>{{ feature.desc }}</p>
      </div>
    </div>

    <van-button class="start-btn" type="primary" size="small" round @click="router.push('/m/login')">
      立即使用
    </van-button>

    <div class="footer">
      <div class="item">
        <p class="copyright">copyright by &copy; tecgui.cn 2023 - 2024</p>
      </div>
      <div class="item">
        <img class="img" alt="公安备案" src="@/assets/images/mobile/icp.png"/>
        <a href="https://beian.miit.gov.cn/" rel="noreferrer" target="_blank">滇ICP备2023014170号-1</a>
      </div>
      <div class=item>
        <img class="img" alt="公安备案" src="@/assets/images/mobile/beian.png"/>
        <a href="https://beian.mps.gov.cn/#/query/webSearch?code=53038102530548" rel="noreferrer" target="_blank">滇公网安备53038102530548</a>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.content {
  padding: 20px 20px 20px 20px;
  min-height: calc(100vh - 50px);
  background: #f8f9fa;
  .header{
    padding-top: 5vh;
  }
  .subtitle{
    padding: 10px 0;
  }
}

.header {
  text-align: center;
  
  h1 {
    font-size: 28px;
    color: #333;
    margin-bottom: 10px;
  }
  
  .subtitle {
    font-size: 16px;
    color: #666;
  }
}

.features {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  padding-bottom: 20px;
}

.feature-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  text-align: center;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.04);
  
  .icon-wrapper {
    width: 60px;
    height: 60px;
    margin: 0 auto 16px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f0f5ff;
    border-radius: 50%;
  }
  
  .icon {
    width: 32px;
    height: 32px;
    color: #4080ff;
  }
  
  h3 {
    font-size: 16px;
    color: #333;
    margin-bottom: 8px;
  }
  
  p {
    font-size: 14px;
    color: #666;
    line-height: 1.5;
  }
}

.start-btn {
  display: block;
  width: 80%;
  margin: 0 auto;
  font-size: 16px;
}

//.item {
//  height: 50px;
//  border-bottom: 1px solid var(--color-border);
//  text-align: center;
//  display: flex;
//  align-items: center;
//  justify-content: center;
//}
.footer{
  margin-top: 20px;
  width: calc(100% - 20px);
  text-align: center;
  display: flex;
  justify-content: center;
  flex-direction: column;
  padding-top: 50px;
  bottom: 3%;
  p{
    margin-block-start: 0;
    margin-block-end: 0;
  }
  .item{
    display: flex;
    justify-content: center;
    align-items: center;
    margin-bottom: 10px;
  }
  a{
    color: var(--color-neutral-5);
  }
  .img{
    width: 20px;
    height: 20px;
    margin-right: 10px;
  }
}
</style>