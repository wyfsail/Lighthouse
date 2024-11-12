<script setup>

</script>

<template>
  <div class="message-container">
      <van-swipe-cell v-for="(item,index) in 5" :key="index" style="width: calc(100% + 1px);">
        <div class="message">
          <van-image
              class="avatar"
              round
              fit="cover"
              width="60px"
              height="50px"
              src=""
          />
          <div class="right">
            <div class="info">
              <span class="title">公告</span>
              <span class="datetime">2024年12月19日</span>
            </div>
            <div class="content">
              <div class="text">
                111231212333333333333132323232323232323232323232323232323232323232323232323232323232323232
              </div>
              <span class="tag">已读</span>
            </div>
          </div>
        </div>
        <template #right>
          <van-button square style="height: 100%" type="primary">已读</van-button>
          <van-button square style="height: 100%" type="danger">删除</van-button>
        </template>
      </van-swipe-cell>
  </div>
</template>

<style scoped lang="scss">
.message-container {
  width: calc(100% - 20px);
  margin:20px 10px;
  border-radius: 10px;
  overflow:hidden;
  &:first-child{
    border-top: none;
    border-radius: 10px;
  }
  &:last-child{
    border-bottom: none;
  }
  .message{
    overflow: hidden;
    min-height: 60px;
    line-height: 25px;
    width: calc(100% - 20px);
    background: var(--color-bg-1);
    padding: 10px;
    border-bottom: 1px solid var(--color-border-1);
    display:flex;
    .avatar{
      margin-right: 10px;
    }
    .right{
      width: 100%;
      overflow: hidden;
      .info{
        display: flex;
        justify-content: space-between;
        text-align: right;
        .datetime{
          color:var(--color-neutral-6);
        }
        .title{
          font-size:14px;
        }
      }
      .content{
        width: 100%;
        margin-block-start: 0;
        margin-block-end: 0;
        display: flex;
        .text{
          width:calc(100% - 50px);
          margin-right:10px;
          overflow: hidden;
          white-space: nowrap;
          text-overflow: ellipsis;
          color:var(--color-neutral-8);
        }
        .tag{
          width:30px;
          text-align: right;
          color:var(--color-neutral-4);
        }
      }
    }
  }
}
</style>