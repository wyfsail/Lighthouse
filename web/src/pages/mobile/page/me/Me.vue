<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
import {ref} from "vue"
import {useDataStore} from "@/stores/index.js";

const store = useDataStore()
const showSelf = ref(['1'])
const handleToSetting = () => {
  router.push("/m/page/setting")
}
const handleToPath = (data) => {
  router.push(data)
}
</script>

<template>
  <div class="me-container">
    <div class="me-detail">
      <div class="detail">
        <div class="avatar">
          <img alt="" :src="store.user.avatar" class="img"/>
        </div>
        <div class="info">
          <p class="nickname">{{ store.user.nickName }}</p>
          <p class="uid">uid:{{ store.user.uid }}</p>
        </div>
      </div>
    </div>
    <div class="self">
      <van-collapse v-model="showSelf" style="border-radius: 10px;">
        <van-collapse-item title="我的专属铭牌" name="1">
          从发帖或评论中获取性格特点，模型分析得到专属特征
        </van-collapse-item>
      </van-collapse>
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
</style>