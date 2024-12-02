<script setup>
import Difference from "@/pages/visualization/Home/components/Difference.vue";
import AgeGroup from "@/pages/visualization/Home/components/AgeGroup.vue";
</script>

<template>
  <div class="home-container">
    <div class="top">
      <div class="left">
        <div class="left-top">
          <Difference></Difference>
        </div>
        <div class="left-center">
          <AgeGroup></AgeGroup>
        </div>
      </div>
      <div class="center">
        <div class="top"></div>
        <div class="bottom"></div>
      </div>
      <div class="right">
        <div class="left-top"></div>
        <div class="left-center"></div>
      </div>
    </div>
    <div class="bottom">
      <div class="left-bottom">
        <Difference></Difference>
      </div>
      <div class="center-bottom"></div>
      <div class="right-bottom"></div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.home-container {
  width: 100%;
  height:100%;
  display: flex;
  flex-direction: column;

  .top{
    display: flex;
    justify-content: space-between;

    .left{
      margin: 0 10px;
      flex:1;
      display: flex;
      flex-direction: column;
      .left-top{
        background: url("@/assets/images/visualization/border/border8.png") no-repeat;
        background-size: 100% 100%;
      }
      .left-center{
        background: url("@/assets/images/visualization/border/border8.png") no-repeat;
        background-size: 100% 100%;
      }
    }
    .center{
      margin: 0 10px;
      flex:1;
      display: flex;
      flex-direction: column;
      .top{
        height: 50%;
        width: 100%;
      }
      .bottom{
        height: 50%;
        width: 100%;
        background: url("@/assets/images/visualization/background/center.png") no-repeat;
        background-size: 100% 100%;
      }
    }
    .right{
      margin: 0 10px;
      flex:1;
      display: flex;
      flex-direction: column;
    }
  }
}
</style>