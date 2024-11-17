<script setup>

import UserType from "@/pages/computer/home/data/userType.vue";
import PageType from "@/pages/computer/home/data/pageType.vue";
</script>

<template>

  <div class="top">
    <a-space size="large">
<a-space class="card">
      <div class="card1">
          <div class="title">访问人次</div>
          <a-statistic :value="12670" :value-style="{fontSize: '18px'}" show-group-separator/>
          <br>
          <span>较昨日</span>
          <a-statistic :value="50" :value-style="{ color: '#0fbf60',fontSize: '12px' }">
            <template #suffix>
              <icon-arrow-rise/>
            </template>
          </a-statistic>
      </div>

      <div class="card2">
          <div class="title">内容发布量</div>
          <a-statistic :value="52164" :value-style="{fontSize: '18px'}" show-group-separator/>
          <br>
          <span>较昨日</span>
          <a-statistic :value="4625" :value-style="{ color: '#0fbf60',fontSize: '12px' }">
            <template #suffix>
              <icon-arrow-rise/>
            </template>
          </a-statistic>
      </div>

      <div class="card3">
          <div class="title">评论总量</div>
          <a-statistic :value="5843" :value-style="{fontSize: '18px'}" show-group-separator/>
          <br>
          <span>较昨日</span>
          <a-statistic :value="213" :value-style="{ color: '#0fbf60',fontSize: '12px' }">
            <template #suffix>
              <icon-arrow-rise/>
            </template>
          </a-statistic>
        </div>
</a-space>

      <div class="userType">
        <userType></userType>
      </div>

    </a-space>
  </div>

  <div class="pageType">
    <page-type></page-type>
  </div>

</template>

<style scoped>
.top {
  margin: 20px;
}
.card{
  margin-right: 100px;
}
div {
  color: black;
}

.pageType {
  display: flex;
  justify-content: center;
}

.card1 {
  width: 180px;
  height: 100px;
  margin-right: 30px;
  background-color: #eaf5fe;
  span{
    font-size: 12px;
  }
}

.card2 {
  width: 180px;
  height: 100px;
  margin-right: 30px;
  background-color: #edfef0;
  span{
    font-size: 12px;
  }
}

.card3 {
  width: 180px;
  height: 100px;
  margin-right: 30px;
  background-color: #f0f0ff;
  span{
    font-size: 12px;
  }
}

.title {
  margin: 8px;
  font-size: 18px;
}


</style>
