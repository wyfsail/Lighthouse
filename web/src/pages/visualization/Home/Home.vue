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
      flex:1;
      display: flex;
      flex-direction: column;
    }
    .center{
      flex:1;
      display: flex;
      flex-direction: column;
    }
    .right{
      flex:1;
      display: flex;
      flex-direction: column;
    }
  }
}
</style>