<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {onMounted, reactive, ref} from "vue"
import {useDataStore} from "@/stores/index.js";
import {getBullyingAPI, getUserAPI} from "@/api/ai.js";
import defaultAvatar from "@/assets/images/computer/avatar.png";
import { Uploader as VanUploader, showToast } from 'vant';
import { uploadFileAPI, updateUserAvatarAPI } from "@/api/computer/system.js";
import { getWeeklyReportAPI } from "@/api/mobile/report";
import { addMoodAPI } from "@/api/mobile/mood";

const store = useDataStore()
const showSelf = ref("load")
const showReportDialog = ref(false)
const reportContent = ref("")
const reportLoading = ref(false)
const moodDialog = ref(false)
const selectedMood = ref("")
const moodNote = ref("")

const simpleMarkdownRender = (text) => {
    if (!text) return '';
    text = text.replace(/^```.*$/gm, '');
    const lines = text.split('\n');
    let html = '';
    let inUl = false;
    let inOl = false;
    const flush = () => {
        if (inUl) { html += '</ul>'; inUl = false; }
        if (inOl) { html += '</ol>'; inOl = false; }
    };
    for (let i = 0; i < lines.length; i++) {
        const line = lines[i].trim();
        if (!line) {
            flush();
            html += '<div class="md-gap"></div>';
            continue;
        }
        if (line.startsWith('【') && line.endsWith('】')) {
            flush();
            html += `<h3>${line.slice(1, -1)}</h3>`;
            continue;
        }
        if (line.startsWith('### ')) {
            flush();
            html += `<h3>${line.slice(4)}</h3>`;
            continue;
        }
        if (line.startsWith('## ')) {
            flush();
            html += `<h2>${line.slice(3)}</h2>`;
            continue;
        }
        if (line.startsWith('# ')) {
            flush();
            html += `<h1>${line.slice(2)}</h1>`;
            continue;
        }
        const onlyBold = line.match(/^\*\*(.+?)\*\*$/);
        if (onlyBold) {
            if (!inUl) { flush(); html += '<ul>'; inUl = true; }
            html += `<li><strong>${onlyBold[1]}</strong></li>`;
            continue;
        }
        if (/^[-*]\s+/.test(line)) {
            if (!inUl) { flush(); html += '<ul>'; inUl = true; }
            html += `<li>${line.replace(/^[-*]\s+/, '')}</li>`;
            continue;
        }
        if (/^\d+\.\s+/.test(line)) {
            if (!inOl) { flush(); html += '<ol>'; inOl = true; }
            html += `<li>${line.replace(/^\d+\.\s+/, '')}</li>`;
            continue;
        }
        flush();
        html += `<p>${line.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')}</p>`;
    }
    flush();
    return html;
}

const handleGenerateReport = async () => {
    showReportDialog.value = true
    reportLoading.value = true
    reportContent.value = ""
    try {
        const res = await getWeeklyReportAPI()
        if (res.code === 200) {
            reportContent.value = res.data
        } else {
            reportContent.value = "生成失败，请稍后再试。"
        }
    } catch (e) {
        reportContent.value = "网络错误，请检查连接。"
    } finally {
        reportLoading.value = false
    }
}

const afterRead = async (file) => {
  const formData = new FormData();
  formData.append('file', file.file);
  
  showToast.loading({
    message: '上传中...',
    forbidClick: true,
    duration: 0
  });

  try {
    const res = await uploadFileAPI(formData);
    if (res.code === 200) {
      // 如果返回的是完整的URL（http开头），则直接使用
      let avatarUrl = res.data;
      if (!avatarUrl.startsWith('http')) {
          // 拼接 /api 前缀以通过代理访问后端
          avatarUrl = "/api" + avatarUrl;
      }
      const updateRes = await updateUserAvatarAPI(avatarUrl);
      if (updateRes.code === 200) {
        showToast.success('头像更新成功');
        store.user.avatar = avatarUrl;
      } else {
        showToast.fail(updateRes.msg || '更新头像失败');
      }
    } else {
      showToast.fail(res.msg || '上传失败');
    }
  } catch (error) {
    console.error(error);
    showToast.fail('上传出错');
  } finally {
    showToast.clear();
  }
}

const state = reactive({
  tags: [],
  personal: "",
  bullyingPredicted: false,
  nature: []
})
const handleToSetting = () => {
  router.push("/m/page/setting")
}
const handleToPath = (data) => {
  router.push(data)
}
onMounted(() => {
  state.value = 'load'
  getUserAPI().then(res => {
    state.personal = res.data.personal
    state.tags = res.data.keywords
    state.nature = res.data.nature
  })
      .then(() => {
        getBullyingAPI().then(res => {
          state.bullyingPredicted = res.data.bullyingPredicted
        })
            .then(() => {
              showSelf.value = "content"
            })
      })
      .catch(() => {
        showSelf.value = "empty"
      })
})
</script>

<template>
  <div class="me-container">
    <div class="me-detail">
      <div class="detail">
        <van-uploader :after-read="afterRead" :show-upload="false">
          <div class="avatar">
            <img alt="" :src="store.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" class="img"/>
          </div>
        </van-uploader>
        <div class="info">
          <p class="nickname">{{ store.user.nickName }}</p>
          <p class="uid">uid:{{ store.user.uid }}</p>
        </div>
      </div>
    </div>
    <div class="grid-container">
      <div class="grid-item">
        <Icon class="icon" @click="handleToPath('/m/page/my')" name="mobile-page"></Icon>
        <span>发表</span>
      </div>
      <div class="grid-item">
        <Icon class="icon" name="mobile-message"></Icon>
        <span>评论</span>
      </div>
      <div class="grid-item">
        <Icon class="icon" name="mobile-good"></Icon>
        <span>点赞</span>
      </div>
      <div class="grid-item">
        <Icon class="icon" name="mobile-like"></Icon>
        <span>关注</span>
      </div>
    </div>

    <!-- 情感周报入口 -->
    <div class="report-entry" @click="handleGenerateReport">
      <div class="left">
        <span class="icon">📊</span>
        <span class="text">生成本周情感周报</span>
      </div>
      <div class="right">
        <span class="tag">AI 定制</span>
        <van-icon name="arrow" color="#999" />
      </div>
    </div>

    <div class="report-entry" @click="moodDialog = true">
      <div class="left">
        <span class="icon">📝</span>
        <span class="text">今日心情打卡</span>
      </div>
      <div class="right">
        <span class="tag">5 秒完成</span>
        <van-icon name="arrow" color="#999" />
      </div>
    </div>

    <div class="self">
      <div class="empty" v-if="showSelf==='empty'">暂无用户专属名片</div>
      <div class="load" v-if="showSelf==='load'">
        <div class="loading"></div>
        <span>数据分析中...</span>
      </div>
      <div v-if="showSelf==='content'">
        <div class="nameplate">
          <div class="card">
            <!-- 顶部装饰 -->
            <div class="card-header">
              <div class="decoration"></div>
            </div>

            <!-- 内容区域 -->
            <div class="card-content">
              <!-- 行为标签部分 -->
              <div class="section behavior-section">
                <div class="section-title">
                  <span>关键词</span>
                </div>
                <div class="tags">
                  <div class="tag-item" v-for="(item,index) in state.tags" :key="index">
                    <span>{{ item }}</span>
                  </div>
                </div>
              </div>

              <!-- 活跃时段部分 -->
              <div class="section active-section">
                <div class="section-title">
                  <span>活跃时段</span>
                </div>
                <div class="active-time">
                  <div class="time-desc">{{ state.personal }}</div>
                </div>
              </div>

              <!-- 性格特点部分 -->
              <div class="section personality-section">
                <div class="section-title">
                  <span>性格特点</span>
                </div>
                <div class="personality-tags">
                  <div class="personality-tag" v-for="(item,index) in state.nature" :key="index">{{ item }}</div>
                </div>
              </div>

              <!-- 活跃时段部分 -->
              <div class="section personality-section">
                <div class="section-title buylling">
                  <span>是否有被霸凌倾向</span>
                  <span class="personality-tag bullying-tag"
                        :style="{color:'#fff',background:state.bullyingPredicted?'#9c27b0':'#4caf50'}">{{ state.bullyingPredicted ? "可能" : "无" }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>
    <div class="select-container">
      <div class="select-item">
        <div class="left">
          <Icon name="mobile-setting" class="icon"></Icon>
          <span class="tip">设置</span>
        </div>
        <Icon name="mobile-toright" class="icon" @click="handleToSetting"></Icon>
      </div>
    </div>
    
     <van-dialog v-model:show="showReportDialog" title="本周情感周报" confirm-button-text="收下这份关怀">
         <div class="report-dialog-content">
             <div v-if="reportLoading" class="loading-state">
                 <van-loading color="#1989fa" vertical>AI 正在回顾你的一周...</van-loading>
             </div>
             <div v-else class="report-text" v-html="simpleMarkdownRender(reportContent)"></div>
         </div>
     </van-dialog>

     <van-dialog v-model:show="moodDialog" title="今日心情" show-cancel-button confirm-button-text="保存"
                 @confirm="() => { if(selectedMood){ addMoodAPI({ mood: selectedMood, note: moodNote }).then(() => { showToast.success('已记录'); moodDialog=false; selectedMood=''; moodNote=''; }) } else { showToast('请选择心情') } }">
         <div class="mood-dialog">
             <div class="mood-options">
                 <span :class="['mood', selectedMood==='开心'?'active':'']" @click="selectedMood='开心'">😊 开心</span>
                 <span :class="['mood', selectedMood==='平静'?'active':'']" @click="selectedMood='平静'">😌 平静</span>
                 <span :class="['mood', selectedMood==='焦虑'?'active':'']" @click="selectedMood='焦虑'">😟 焦虑</span>
                 <span :class="['mood', selectedMood==='疲惫'?'active':'']" @click="selectedMood='疲惫'">🥱 疲惫</span>
                 <span :class="['mood', selectedMood==='沮丧'?'active':'']" @click="selectedMood='沮丧'">😞 沮丧</span>
             </div>
             <van-field v-model="moodNote" label="备注" placeholder="可写下此刻的感受" />
         </div>
     </van-dialog>
  </div>
</template>

<style scoped lang="scss">
.report-entry {
    background: #fff;
    border-radius: 10px;
    padding: 15px;
    margin-bottom: 20px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 2px 8px rgba(0,0,0,0.05);
    cursor: pointer;
    
    .left {
        display: flex;
        align-items: center;
        .icon { font-size: 20px; margin-right: 10px; }
        .text { font-size: 15px; font-weight: 500; color: #333; }
    }
    .right {
        display: flex;
        align-items: center;
        .tag { 
            font-size: 12px; 
            color: #1989fa; 
            background: rgba(25, 137, 250, 0.1); 
            padding: 2px 6px; 
            border-radius: 4px; 
            margin-right: 5px; 
        }
     }
 }
 
 .report-dialog-content {
     padding: 20px;
     max-height: 60vh;
     overflow-y: auto;
     
     .loading-state {
         padding: 40px 0;
         text-align: center;
     }
     
     .report-text {
         font-size: 14px;
         line-height: 1.6;
         color: #444;
         text-align: justify;
         
         :deep(h3) {
            color: #222;
            font-size: 18px;
            margin-top: 12px;
            margin-bottom: 12px;
            font-weight: 600;
            padding: 8px 12px;
            border-left: 4px solid #1989fa;
            background: linear-gradient(90deg, rgba(25,137,250,0.08), rgba(25,137,250,0));
            border-radius: 6px;
          }
         :deep(strong) {
             color: #1989fa;
             font-weight: 600;
         }
         :deep(h1) {
             font-size: 22px;
             font-weight: 700;
             color: #333;
             margin: 6px 0 12px;
         }
         :deep(h2) {
             font-size: 20px;
             font-weight: 600;
             color: #333;
             margin: 8px 0 12px;
         }
         :deep(p) {
             margin: 10px 0;
         }
         :deep(ul), :deep(ol) {
             padding-left: 18px;
              margin: 10px 0 14px;
          }
          :deep(li) {
              margin: 6px 0;
          }
          .md-gap {
              height: 8px;
          }
      }
  }
 
 .mood-dialog {
     padding: 10px;
     .mood-options {
         display: flex;
         flex-wrap: wrap;
         gap: 10px;
         margin-bottom: 10px;
         .mood {
             padding: 6px 10px;
             border-radius: 16px;
             background: #f5f5f5;
             color: #333;
             font-size: 13px;
         }
         .active {
             background: rgba(25,137,250,0.1);
             color: #1989fa;
             border: 1px solid #1989fa;
         }
     }
 }
.me-container {
  padding: 10px;

  .tips {
    width: calc(100%);
    height: 30px;
    background: #ffffff;
    border-radius: 10px;
  }

  .self {
    background: var(--color-bg-1);
    border-radius: 10px;
    min-height: 40px;
    position: relative;
  }

  .me-detail {
    padding: 10px 0;
    margin-bottom: 10px;
    width: calc(100% - 0px);
    height: 80px;
    background: #ffffff;
    border-radius: 10px;
    display: flex;

    .detail {
      display: flex;
      margin: 10px;

      .avatar {
        border-radius: 50%;
        width: 60px;
        height: 60px;
        overflow: hidden;

        .img {
          width: 60px;
          height: 60px;
        }
      }

      .info {
        margin-left: 10px;

        .nickname {
          font-size: 16px;
          font-weight: 600;
        }

        .uid {
          font-size: 12px;
        }
      }
    }
  }

  .grid-container {
    margin-top: 20px;
    display: flex;
    border-radius: 10px;
    background: #fff;
    margin-bottom: 20px;

    .grid-item {
      padding: 5px;
      flex: 1;
      height: 60px;
      display: flex;
      justify-content: center;
      align-items: center;
      flex-direction: column;
      font-size: 12px;

      .icon {
        padding: 5px;
      }
    }
  }

  .select-container {
    margin-top: 20px;

    .select-item {
      height: 30px;
      padding: 5px;
      width: calc(100% - 10px);
      border-radius: 10px;
      background: #ffffff;
      display: flex;
      justify-content: space-between;

      .left {
        display: flex;
        align-items: center;

        .tip {
          margin-left: 5px;
        }
      }

      .icon {
        margin: 0 5px;
      }
    }
  }
}

.empty {
  display: flex;
  justify-content: center;
  align-items: center;
  line-height: 40px;
}

.nameplate {

  .card {
    background: linear-gradient(145deg, #ffffff, #f5f7fa);
    border-radius: 16px;
    box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
    overflow: hidden;

    .card-header {
      height: 40px;
      background: linear-gradient(90deg, rgb(var(--primary-6)), #2196f3);
      position: relative;

      .decoration {
        position: absolute;
        bottom: -10px;
        left: 0;
        right: 0;
        height: 20px;
        background: #fff;
        border-radius: 50% 50% 0 0;
      }
    }

    .card-content {
      padding: 10px;
      background: #ffffff;
    }

    .section {
      margin-bottom: 24px;

      &:last-child {
        margin-bottom: 0;
      }

      .section-title {
        display: flex;
        align-items: center;
        margin-bottom: 5px;
        color: #333;
        font-weight: 600;

        .section-icon {
          margin-right: 8px;
          color: #2196f3;
        }
      }
    }

    .tags {
      display: flex;
      flex-wrap: wrap;
      gap: 12px;

      .tag-item {
        background: rgba(33, 150, 243, 0.1);
        padding: 8px 16px;
        border-radius: 20px;
        display: flex;
        align-items: center;
        color: #2196f3;

        .tag-icon {
          margin-right: 6px;
        }
      }
    }

    .active-time {
      background: rgba(156, 39, 176, 0.1);
      border-radius: 12px;
      padding: 16px;
      text-align: center;

      .time-block {
        font-size: 20px;
        color: #9c27b0;
        font-weight: 600;
        margin-bottom: 8px;
      }

      .time-desc {
        color: #9c27b0;
        font-size: 14px;
      }
    }

    .personality-tags {
      display: flex;
      flex-wrap: wrap;
      gap: 10px;

      .personality-tag {
        background: rgba(76, 175, 80, 0.1);
        color: #4caf50;
        padding: 8px 16px;
        border-radius: 20px;
        font-size: 14px;
      }
    }
  }
}

.load {
  div {
    margin: 10px 0;
  }

  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  padding: 10px 0;
}

.loading {
  display: flex;
  justify-content: center;
  align-items: center;
  line-height: 40px;

  &::after {
    content: '';
    width: 20px;
    height: 20px;
    margin-left: 10px;
    border: 2px solid rgb(var(--primary-6));
    border-top-color: transparent;
    border-radius: 50%;
    animation: loading 0.8s linear infinite;
  }
}

.buylling {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.bullying-tag {
  padding: 5px 10px;
  border-radius: 10px;
}

@keyframes loading {
  from {
    transform: rotate(0);
  }

  to {
    transform: rotate(360deg);
  }
}
</style>
