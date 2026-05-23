<script setup>
import {ref, onMounted, computed} from "vue"
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { Icon, Search, Swipe, SwipeItem, Popup, showToast } from 'vant';

const musicList = ref([])
const currentMusic = ref(null)
const isPlaying = ref(false)
const audioRef = ref(null)
const searchValue = ref("")
const showPlaylist = ref(false)

const banners = ref([
  "https://p1.music.126.net/diGAyEmpymX8G7JcnElncQ==/109951163699673355.jpg",
  "https://p1.music.126.net/d7C-8G7d2Z0f8o5-Q3y3kw==/109951163240682406.jpg",
  "https://p1.music.126.net/tM0o_hW0m9X-Q9-8.jpg"
])

const menus = [
  { text: '每日推荐', icon: 'calendar-o', color: '#ff5a5f' },
  { text: '私人FM', icon: 'music-o', color: '#ff5a5f' },
  { text: '歌单', icon: 'wap-nav', color: '#ff5a5f' },
  { text: '排行榜', icon: 'chart-trending-o', color: '#ff5a5f' },
]

// 模拟加载音乐数据
const loadMusic = async () => {
  // TODO: 替换为 fetch('/app/music/list')
  musicList.value = [
    {
      id: 1,
      title: "起风了",
      artist: "买辣椒也用券",
      cover: "https://p1.music.126.net/diGAyEmpymX8G7JcnElncQ==/109951163699673355.jpg",
      url: "https://music.163.com/song/media/outer/url?id=1330348068.mp3"
    },
    {
      id: 2,
      title: "隐形的翅膀",
      artist: "张韶涵",
      cover: "https://p1.music.126.net/d7C-8G7d2Z0f8o5-Q3y3kw==/109951163240682406.jpg",
      url: "https://music.163.com/song/media/outer/url?id=287035.mp3"
    },
    {
      id: 3,
      title: "追梦赤子心",
      artist: "GALA",
      cover: "https://p1.music.126.net/tM0o_hW0m9X-Q9-8.jpg",
      url: "https://music.163.com/song/media/outer/url?id=186016.mp3"
    }
  ]
}

const filteredMusicList = computed(() => {
  if (!searchValue.value) return musicList.value
  return musicList.value.filter(item => 
    item.title.includes(searchValue.value) || 
    item.artist.includes(searchValue.value)
  )
})

const playMusic = (music) => {
  if (currentMusic.value && currentMusic.value.id === music.id) {
    togglePlay()
  } else {
    currentMusic.value = music
    isPlaying.value = true
    setTimeout(() => {
      if (audioRef.value) audioRef.value.play()
    }, 100)
  }
}

const togglePlay = () => {
  if (audioRef.value) {
    if (isPlaying.value) {
      audioRef.value.pause()
    } else {
      audioRef.value.play()
    }
    isPlaying.value = !isPlaying.value
  }
}

const handleMenuClick = (item) => {
  showToast({
    message: `${item.text} 功能开发中`,
    icon: 'smile-o'
  })
}

const togglePlaylist = () => {
  showPlaylist.value = !showPlaylist.value
}

onMounted(() => {
  loadMusic()
  if (audioRef.value) {
    audioRef.value.addEventListener('error', () => {
      showToast('音频资源暂不可用，试试其它歌曲')
      isPlaying.value = false
    })
  }
})
</script>

<template>
  <div class="music-home">
    <!-- 顶部导航与搜索 -->
    <div class="top-nav">
      <BackStatusBar title="音乐广场"></BackStatusBar>
      <div class="search-box">
        <van-search 
          v-model="searchValue" 
          shape="round" 
          background="transparent" 
          placeholder="搜索单曲、歌手、专辑" 
        />
      </div>
    </div>

    <!-- 轮播图 -->
    <div class="banner-area">
      <van-swipe class="my-swipe" :autoplay="3000" indicator-color="white">
        <van-swipe-item v-for="(img, index) in banners" :key="index">
          <div class="banner-img-box">
            <img :src="img" />
          </div>
        </van-swipe-item>
      </van-swipe>
    </div>

    <!-- 功能菜单 -->
    <div class="menu-area">
      <div class="menu-item" v-for="item in menus" :key="item.text" @click="handleMenuClick(item)">
        <div class="icon-circle">
          <Icon :name="item.icon" />
        </div>
        <span>{{ item.text }}</span>
      </div>
    </div>

    <!-- 推荐歌单 -->
    <div class="section-area">
      <div class="section-header">
        <span class="title">推荐歌曲</span>
        <div class="more" @click="playMusic(filteredMusicList[0])">
          <Icon name="play-circle-o" /> 播放全部
        </div>
      </div>
      
      <div class="song-list">
        <div class="song-item" v-for="(item, index) in filteredMusicList" :key="item.id" @click="playMusic(item)">
          <div class="song-index" :class="{ 'top-three': index < 3 }">{{ index + 1 }}</div>
          <div class="song-info">
            <div class="song-title" :class="{ active: currentMusic && currentMusic.id === item.id }">
              {{ item.title }}
            </div>
            <div class="song-meta">
              <span class="tag" v-if="index === 0">超清</span>
              {{ item.artist }}
            </div>
          </div>
          <div class="song-action">
            <Icon v-if="currentMusic && currentMusic.id === item.id && isPlaying" name="pause-circle-o" size="22" color="#e94560" />
            <Icon v-else name="play-circle-o" size="22" color="#ccc" />
            <Icon name="ellipsis" size="22" color="#ccc" style="margin-left: 15px;" @click.stop="handleMenuClick({text: '更多操作'})" />
          </div>
        </div>
        <div v-if="filteredMusicList.length === 0" class="empty-state">
          <Icon name="music-o" size="40" color="#ccc" />
          <p>暂无相关歌曲</p>
        </div>
      </div>
    </div>

    <!-- 底部播放条 -->
    <div class="mini-player" v-if="currentMusic" @click.stop="togglePlay">
      <div class="cover-spin">
        <img :src="currentMusic.cover" :class="{ rotate: isPlaying }" />
      </div>
      <div class="info">
        <div class="name">{{ currentMusic.title }}</div>
        <div class="lyric-hint">点击播放/暂停</div>
      </div>
      <div class="ctrl-btn">
         <Icon :name="isPlaying ? 'pause-circle-o' : 'play-circle-o'" size="32" color="#333" />
      </div>
      <div class="list-btn" @click.stop="togglePlaylist">
         <Icon name="wap-nav" size="24" color="#666" />
      </div>
      <audio ref="audioRef" :src="currentMusic.url" loop></audio>
    </div>

    <!-- 播放列表弹窗 -->
    <van-popup
      v-model:show="showPlaylist"
      position="bottom"
      round
      :style="{ height: '50%' }"
    >
      <div class="playlist-popup">
        <div class="popup-header">
          播放列表 ({{ musicList.length }})
        </div>
        <div class="popup-list">
          <div class="popup-item" v-for="item in musicList" :key="item.id" @click="playMusic(item)">
             <div class="name" :class="{ active: currentMusic && currentMusic.id === item.id }">
               {{ item.title }} - <span class="artist">{{ item.artist }}</span>
             </div>
             <Icon v-if="currentMusic && currentMusic.id === item.id" name="volume-o" color="#e94560" />
          </div>
        </div>
      </div>
    </van-popup>
  </div>
</template>

<style scoped lang="scss">
.music-home {
  min-height: 100vh;
  background-color: #ffffff;
  padding-bottom: 130px; /* Space for mini player + navbar */

  .top-nav {
    background: white;
    position: sticky;
    top: 0;
    z-index: 100;
    
    .search-box {
      padding: 0 10px;
      margin-top: 0; /* Fixed margin issue */
    }
  }

  .banner-area {
    padding: 10px 15px;
    
    .banner-img-box {
      width: 100%;
      height: 140px;
      border-radius: 12px;
      overflow: hidden;
      
      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
      }
    }
  }

  .menu-area {
    display: flex;
    justify-content: space-around;
    padding: 15px 0;
    border-bottom: 1px solid #f5f5f5;
    
    .menu-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      font-size: 12px;
      color: #666;
      
      .icon-circle {
        width: 45px;
        height: 45px;
        background: #fff5f5;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-bottom: 6px;
        
        .van-icon {
          font-size: 24px;
          color: #ff3a3a;
        }
      }
    }
  }

  .section-area {
    padding: 20px 15px;
    
    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 15px;
      
      .title {
        font-size: 18px;
        font-weight: bold;
        color: #333;
      }
      
      .more {
        font-size: 13px;
        color: #666;
        display: flex;
        align-items: center;
        gap: 4px;
        border: 1px solid #eee;
        padding: 4px 10px;
        border-radius: 15px;
      }
    }
    
    .song-list {
      .song-item {
        display: flex;
        align-items: center;
        margin-bottom: 20px;
        
        .song-index {
          width: 30px;
          text-align: center;
          font-size: 16px;
          color: #999;
          font-style: italic;
          
          &.top-three {
            color: #ff3a3a;
            font-weight: bold;
          }
        }
        
        .song-info {
          flex: 1;
          margin-left: 10px;
          
          .song-title {
            font-size: 16px;
            color: #333;
            margin-bottom: 4px;
            
            &.active {
              color: #ff3a3a;
            }
          }
          
          .song-meta {
            font-size: 12px;
            color: #999;
            display: flex;
            align-items: center;
            
            .tag {
              font-size: 10px;
              color: #ff3a3a;
              border: 1px solid rgba(255, 58, 58, 0.3);
              padding: 0 2px;
              border-radius: 2px;
              margin-right: 4px;
            }
          }
        }
        
        .song-action {
          display: flex;
          align-items: center;
        }
      }

      .empty-state {
        text-align: center;
        padding: 40px 0;
        color: #ccc;
        
        p {
          margin-top: 10px;
          font-size: 14px;
        }
      }
    }
  }

  .mini-player {
    position: fixed;
    bottom: 60px; /* Above navbar */
    left: 10px;
    right: 10px;
    height: 50px;
    background: rgba(255, 255, 255, 0.95);
    backdrop-filter: blur(10px);
    border-radius: 25px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    display: flex;
    align-items: center;
    padding: 0 5px;
    z-index: 500;
    border: 1px solid #eee;

    .cover-spin {
      width: 40px;
      height: 40px;
      border-radius: 50%;
      overflow: hidden;
      margin-left: 5px;
      background: #333;
      border: 2px solid #222;
      flex-shrink: 0;

      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        &.rotate {
          animation: spin 10s linear infinite;
        }
      }
    }
    
    .info {
      flex: 1;
      margin-left: 10px;
      overflow: hidden;
      
      .name {
        font-size: 14px;
        color: #333;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
      }
      .lyric-hint {
        font-size: 10px;
        color: #999;
      }
    }
    
    .ctrl-btn {
      margin: 0 10px;
    }
    
    .list-btn {
      margin-right: 15px;
    }
  }

  .playlist-popup {
    padding: 15px;
    
    .popup-header {
      font-size: 16px;
      font-weight: bold;
      margin-bottom: 15px;
    }
    
    .popup-list {
      .popup-item {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 12px 0;
        border-bottom: 1px solid #f5f5f5;
        
        .name {
          font-size: 14px;
          color: #333;
          
          &.active {
            color: #e94560;
          }
          
          .artist {
            font-size: 12px;
            color: #999;
          }
        }
      }
    }
  }
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}
</style>
