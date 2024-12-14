<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {onMounted, reactive, ref} from "vue"
import {useDataStore} from "@/stores/index.js";
import {getBullyingAPI, getUserAPI} from "@/api/ai.js";

const store = useDataStore()
const showSelf = ref("load")

const state=reactive({
  tags:[],
  personal:"",
  bullyingPredicted:false,
  nature:[]
})
const handleToSetting = () => {
  router.push("/m/page/setting")
}
const handleToPath = (data) => {
  router.push(data)
}
onMounted(()=>{
  state.value='load'
  getUserAPI().then(res=>{
    state.personal = res.data.personal
    state.tags=res.data.keywords
    state.nature=res.data.nature
  })
      .then(()=>{
        getBullyingAPI().then(res=>{
          state.bullyingPredicted=res.data.bullyingPredicted
        })
            .then(()=>{
              showSelf.value="content"
            })
      })
   .catch(()=>{
    showSelf.value="empty"
  })
})
</script>

<template>
    <div class="me-container">
        <div class="me-detail">
            <div class="detail">
                <div class="avatar">
                    <img alt="" :src="store.user.avatar" class="img" />
                </div>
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
        <div class="self">
                    <div class="empty" v-if="showSelf==='empty'">暂无用户专属名片</div>
                    <div class="load" v-if="showSelf==='load'">
                      <div class="loading"></div>
                      <span>数据分析中...</span>
                    </div>
                    <div class="nameplate" v-else>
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
                                            <span>{{item}}</span>
                                        </div>
                                    </div>
                                </div>

                                <!-- 活跃时段部分 -->
                                <div class="section active-section">
                                    <div class="section-title">
                                        <span>活跃时段</span>
                                    </div>
                                    <div class="active-time">
                                        <div class="time-desc">{{state.personal}}</div>
                                    </div>
                                </div>

                                <!-- 性格特点部分 -->
                                <div class="section personality-section">
                                    <div class="section-title">
                                        <span>性格特点</span>
                                    </div>
                                    <div class="personality-tags">
                                        <div class="personality-tag" v-for="(item,index) in state.nature" :key="index">{{item}}</div>
                                    </div>
                                </div>

                              <!-- 活跃时段部分 -->
                              <div class="section personality-section">
                                <div class="section-title buylling">
                                  <span>是否有被霸凌倾向</span>
                                  <span class="personality-tag bullying-tag" :style="{color:'#fff',background:state.bullyingPredicted?'#9c27b0':'#4caf50'}">{{state.bullyingPredicted?"可能":"无"}}</span>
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
    </div>
</template>

<style scoped lang="scss">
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

.empty{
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

.load{
  div{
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

.buylling{
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.bullying-tag{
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