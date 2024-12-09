<script setup>
import Difference from "@/pages/visualization/Home/components/Difference.vue";
import AgeGroup from "@/pages/visualization/Home/components/AgeGroup.vue";
import BuilyingQuestion from "@/pages/visualization/Home/components/BuilyingQuestion.vue";
import WordCloud from "@/pages/visualization/Home/components/WordCloud.vue";
import DataNumber from "@/pages/visualization/Home/components/DataNumber.vue";
import ProportionalAnalysis from "@/pages/visualization/Home/components/ProportionalAnalysis.vue";
import PressureCharacterizationAnalysis
  from "@/pages/visualization/Home/components/PressureCharacterizationAnalysis.vue";
import Help from "@/pages/visualization/Home/components/Gender.vue";
import CenterView from "./components/Center.vue"
</script>

<template>
  <div class="home-container">
    <div class="top">
      <div class="left">
        <div class="left-top">
          <BuilyingQuestion></BuilyingQuestion>
        </div>
        <div class="left-center">
          <PressureCharacterizationAnalysis></PressureCharacterizationAnalysis>
        </div>
      </div>
      <div class="center">
        <div class="top">
          <DataNumber></DataNumber>
        </div>
        <div class="center">
          <CenterView></CenterView>
        </div>
        <div class="bottom"></div>
      </div>
      <div class="right">
        <div class="right-top">
          <ProportionalAnalysis></ProportionalAnalysis>
        </div>
        <div class="right-center">
          <AgeGroup></AgeGroup>
        </div>
      </div>
    </div>
    <div class="bottom">
      <div class="left-bottom">
        <Difference></Difference>
      </div>
      <div class="center-bottom">
        <Help></Help>
        <Help></Help>
      </div>
      <div class="right-bottom">
        <WordCloud></WordCloud>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.home-container {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;

  .top {
    display: flex;
    justify-content: space-between;

    .left {
      flex: 1;
      display: flex;
      flex-direction: column;

      .left-top {
      }

      .left-center {
      }
    }

    .center {
      flex: 1.5;
      padding-top: 10px;
      display: flex;
      justify-content: center;
      flex-direction: column;

      .top {
        height: 10%;
        width: 100%;
      }

      .center {
        height: 70%;
        width: 100%;
      }

      .bottom {
        height: 30%;
        width: 100%;
        background: url("@/assets/images/visualization/background/center.png") no-repeat;
        background-size: 100% 100%;
      }
    }

    .right {
      flex: 1;
      display: flex;
      flex-direction: column;
      //.right-top{
      //  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
      //  background-size: 100% 100%;
      //}
      //.right-center{
      //  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
      //  background-size: 100% 100%;
      //}
      //.right-bottom{
      //  background: url("@/assets/images/visualization/border/border8.png") no-repeat;
      //  background-size: 100% 100%;
      //}
    }
  }

  .bottom {
    display: flex;
    flex-direction: row;
    justify-content: space-between;

    .left-bottom {
    }

    .center-bottom {
      display: flex;
    }

    .right-bottom {
    }
  }
}
</style>