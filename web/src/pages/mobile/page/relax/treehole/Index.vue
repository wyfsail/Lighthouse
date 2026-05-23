<script setup>
import {ref, onMounted, computed} from "vue"
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { 
  Icon, 
  Tabs, 
  Tab, 
  PullRefresh, 
  List, 
  FloatingBubble, 
  Popup, 
  Button, 
  Field, 
  CellGroup,
  Tag,
  showToast,
  ActionSheet
} from "vant";
import { getTreeHoleList, publishTreeHole, getDailySoup } from "@/api/relax.js";

const activeTab = ref(0)
const loading = ref(false)
const finished = ref(false)
const refreshing = ref(false)
const posts = ref([])
const showPublish = ref(false)
const showTypeSelect = ref(false)
const dailySoup = ref("“生活原本沉闷，但跑起来就有风。”");

// 发布相关状态
const newContent = ref("")
const newType = ref({ name: '情感', color: '#ff9a9e' })

const types = [
  { name: '情感', color: '#ff9a9e' },
  { name: '工作', color: '#73d13d' },
  { name: '生活', color: '#40a9ff' },
  { name: '学习', color: '#ffec3d' },
  { name: '吐槽', color: '#9254de' }
]

const typeActions = types.map(t => ({ name: t.name, color: t.color }))

// 从后端获取数据
const loadPosts = async () => {
  if (refreshing.value) {
    posts.value = [];
    refreshing.value = false;
  }

  try {
    const res = await getTreeHoleList();
    if (res.code === 200) {
      const data = res.data.map(item => {
        // 适配后端数据到前端格式
        // 后端返回的 type 是 string，前端需要 {name, color}
        const typeObj = types.find(t => t.name === item.type) || { name: item.type || '其他', color: '#ccc' };
        
        // 适配 replies
        const replies = (item.replies || []).map(r => ({
          replier: r.replier,
          avatar: r.isAi ? "https://api.dicebear.com/7.x/bottts/svg?seed=ai" : "https://api.dicebear.com/7.x/miniavs/svg?seed=user",
          content: r.content,
          isAi: r.isAi
        }));

        return {
          id: item.id,
          content: item.content,
          type: typeObj,
          createTime: formatTime(item.createTime),
          likes: item.likes || 0,
          comments: item.replyCount || 0,
          isLiked: false,
          avatar: `https://api.dicebear.com/7.x/miniavs/svg?seed=${item.id}`,
          replies: replies
        };
      });
      
      posts.value = data;
      // 由于目前是一次性获取所有，所以直接设为 finished
      finished.value = true;
    }
  } catch (error) {
    console.error("Failed to load posts", error);
    showToast("加载失败");
    finished.value = true;
  } finally {
    loading.value = false;
  }
}

const formatTime = (timeStr) => {
  if (!timeStr) return '';
  const date = new Date(timeStr);
  const now = new Date();
  const diff = now - date;
  
  if (diff < 60000) return '刚刚';
  if (diff < 3600000) return `${Math.floor(diff/60000)}分钟前`;
  if (diff < 86400000) return `${Math.floor(diff/3600000)}小时前`;
  return `${date.getMonth()+1}-${date.getDate()}`;
}

const onRefresh = () => {
  finished.value = false;
  loading.value = true;
  loadPosts();
}

const onLoad = () => {
  loadPosts();
}

const onSelectType = (item) => {
  const selected = types.find(t => t.name === item.name)
  newType.value = selected
  showTypeSelect.value = false
}

const handlePublish = async () => {
  if (!newContent.value) return showToast("写点什么吧...")
  
  showToast({
    type: 'loading',
    message: '发送中...',
    forbidClick: true,
  });

  try {
    const res = await publishTreeHole({
      content: newContent.value,
      type: newType.value.name
    });

    if (res.code === 200) {
      newContent.value = "";
      showPublish.value = false;
      showToast.success("发布成功");
      onRefresh(); // 刷新列表
    } else {
      showToast.fail(res.msg || "发布失败");
    }
  } catch (error) {
    console.error(error);
    showToast.fail("网络错误");
  }
}

const toggleLike = (post) => {
  post.isLiked = !post.isLiked
  post.likes += post.isLiked ? 1 : -1
}

const fetchDailySoup = async () => {
  try {
    const res = await getDailySoup();
    if (res.code === 200) {
      dailySoup.value = res.data;
    }
  } catch (e) {
    console.error(e);
  }
}

onMounted(() => {
  fetchDailySoup();
  // Initial load handled by List component
})
</script>

<template>
  <div class="treehole-container">
    <div class="header-area">
      <BackStatusBar title="树洞倾诉"></BackStatusBar>
      <!-- 每日鸡汤卡片 -->
      <div class="daily-soup">
        <div class="soup-icon">🍲</div>
        <div class="soup-text">
          <div class="title">每日治愈</div>
          <div class="content">{{ dailySoup }}</div>
        </div>
      </div>
    </div>

    <!-- 标签页 -->
    <van-tabs v-model:active="activeTab" sticky offset-top="40" background="#f7f8fa" color="#ff7d00" title-active-color="#ff7d00">
      <van-tab title="推荐">
        <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
          <van-list
            v-model:loading="loading"
            :finished="finished"
            finished-text="没有更多了"
            @load="onLoad"
          >
            <div class="post-list">
              <div class="post-card" v-for="post in posts" :key="post.id">
                <div class="card-header">
                  <img :src="post.avatar" class="avatar" />
                  <div class="meta">
                    <div class="name-row">
                      <span class="name">匿名用户</span>
                      <van-tag :color="post.type.color" plain>{{ post.type.name }}</van-tag>
                    </div>
                    <span class="time">{{ post.createTime }}</span>
                  </div>
                  <div class="more-btn">
                    <Icon name="ellipsis" />
                  </div>
                </div>
                
                <div class="card-content">
                  {{ post.content }}
                </div>

                <div class="card-footer">
                   <div class="action-item" @click="toggleLike(post)" :class="{ active: post.isLiked }">
                     <Icon :name="post.isLiked ? 'like' : 'like-o'" />
                     <span>{{ post.likes || '点赞' }}</span>
                   </div>
                   <div class="action-item">
                     <Icon name="comment-o" />
                     <span>{{ post.comments || '评论' }}</span>
                   </div>
                   <div class="action-item">
                     <Icon name="share-o" />
                     <span>分享</span>
                   </div>
                </div>

                <!-- 回复区 (仅显示部分) -->
                <div class="reply-area" v-if="post.replies.length > 0">
                  <div class="reply-item" v-for="(reply, idx) in post.replies" :key="idx" :class="{ 'ai-reply-item': reply.isAi }">
                    <img :src="reply.avatar" class="reply-avatar" />
                    <div class="reply-content">
                      <span class="replier-name">{{ reply.replier }}</span>
                      <span class="reply-text">{{ reply.content }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </van-list>
        </van-pull-refresh>
      </van-tab>
      <van-tab title="最新"></van-tab>
      <van-tab title="关注"></van-tab>
    </van-tabs>

    <!-- 悬浮发布按钮 -->
    <van-floating-bubble 
      axis="xy" 
      icon="edit" 
      magnetic="x" 
      @click="showPublish = true"
      :offset="{ x: 300, y: 550 }"
      :style="{ '--van-floating-bubble-background': '#ff7d00', '--van-floating-bubble-icon-color': '#fff', 'z-index': 999 }"
    />

    <!-- 发布弹窗 -->
    <van-popup
      v-model:show="showPublish"
      position="bottom"
      round
      :style="{ height: '60%' }"
      closeable
    >
      <div class="publish-popup">
        <div class="popup-title">发布树洞</div>
        <div class="input-area">
          <van-field
            v-model="newContent"
            rows="6"
            autosize
            type="textarea"
            placeholder="在这里写下你的烦恼，这里有温暖的AI和陌生人倾听..."
            show-word-limit
            maxlength="500"
            :border="false"
          />
        </div>
        
        <div class="options-area">
          <div class="option-row" @click="showTypeSelect = true">
             <span class="label">话题分类</span>
             <div class="value">
               <van-tag :color="newType.color" size="medium">{{ newType.name }}</van-tag>
               <Icon name="arrow" />
             </div>
          </div>
        </div>

        <div class="submit-btn-area">
          <van-button round block type="primary" color="#ff7d00" @click="handlePublish">
            发布
          </van-button>
        </div>
      </div>
    </van-popup>

    <!-- 类型选择 ActionSheet -->
    <van-action-sheet
      v-model:show="showTypeSelect"
      :actions="typeActions"
      description="选择一个合适的话题"
      cancel-text="取消"
      close-on-click-action
      @select="onSelectType"
    />
  </div>
</template>

<style scoped lang="scss">
.treehole-container {
  min-height: 100vh;
  background-color: #f7f8fa;
  padding-bottom: 20px;

  .header-area {
    background: white;
    padding-bottom: 10px;
    
    .daily-soup {
      margin: 10px 15px 0;
      padding: 15px;
      background: linear-gradient(135deg, #fff6e5 0%, #fff0f6 100%);
      border-radius: 16px;
      display: flex;
      align-items: center;
      box-shadow: 0 4px 12px rgba(255, 125, 0, 0.08);

      .soup-icon {
        font-size: 32px;
        margin-right: 15px;
      }
      
      .soup-text {
        .title {
          font-size: 14px;
          font-weight: bold;
          color: #ff7d00;
          margin-bottom: 4px;
        }
        .content {
          font-size: 13px;
          color: #666;
          font-style: italic;
          line-height: 1.4;
        }
      }
    }
  }

  .post-list {
    padding: 10px 12px;

    .post-card {
      background: white;
      border-radius: 12px;
      padding: 15px;
      margin-bottom: 12px;
      box-shadow: 0 1px 3px rgba(0,0,0,0.02);

      .card-header {
        display: flex;
        align-items: center;
        margin-bottom: 12px;
        
        .avatar {
          width: 40px;
          height: 40px;
          border-radius: 50%;
          margin-right: 10px;
          border: 1px solid #f0f0f0;
        }
        
        .meta {
          flex: 1;
          .name-row {
            display: flex;
            align-items: center;
            gap: 8px;
            margin-bottom: 2px;
            
            .name {
              font-size: 14px;
              font-weight: bold;
              color: #333;
            }
          }
          
          .time {
            font-size: 11px;
            color: #999;
          }
        }
        
        .more-btn {
          color: #ccc;
          padding: 5px;
        }
      }

      .card-content {
        font-size: 15px;
        color: #333;
        line-height: 1.6;
        margin-bottom: 12px;
        white-space: pre-wrap;
      }

      .card-footer {
        display: flex;
        justify-content: space-between;
        border-top: 1px solid #f9f9f9;
        padding-top: 12px;
        margin-bottom: 12px;
        
        .action-item {
          display: flex;
          align-items: center;
          gap: 4px;
          color: #666;
          font-size: 13px;
          
          &.active {
            color: #ff4d4f;
          }
          
          .van-icon {
            font-size: 18px;
          }
        }
      }

      .reply-area {
        background: #f8f9fa;
        border-radius: 8px;
        padding: 10px;
        
        .reply-item {
          display: flex;
          gap: 8px;
          margin-bottom: 8px;
          
          &:last-child {
            margin-bottom: 0;
          }
          
          &.ai-reply-item {
            .reply-content {
              .replier-name {
                color: #ff7d00;
                &::after {
                  content: " (AI)";
                  font-size: 10px;
                  opacity: 0.8;
                }
              }
            }
          }

          .reply-avatar {
            width: 24px;
            height: 24px;
            border-radius: 50%;
            flex-shrink: 0;
          }

          .reply-content {
            flex: 1;
            font-size: 13px;
            line-height: 1.4;
            
            .replier-name {
              font-weight: bold;
              color: #666;
              margin-right: 4px;
            }
            
            .reply-text {
              color: #555;
            }
          }
        }
      }
    }
  }

  .publish-popup {
    padding: 20px;
    padding-bottom: 55px; /* 增加底部内边距，防止按钮贴底被遮挡 */
    height: 100%;
    display: flex;
    flex-direction: column;
    
    .popup-title {
      font-size: 18px;
      font-weight: bold;
      text-align: center;
      margin-bottom: 20px;
    }
    
    .input-area {
      flex: 1;
      background: #f9f9f9;
      border-radius: 12px;
      padding: 10px;
      margin-bottom: 20px;
    }
    
    .options-area {
      margin-bottom: 30px;
      
      .option-row {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 15px 0;
        border-bottom: 1px solid #eee;
        
        .label {
          font-size: 15px;
          color: #333;
        }
        
        .value {
          display: flex;
          align-items: center;
          gap: 8px;
          color: #999;
        }
      }
    }
  }
}
</style>