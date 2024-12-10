<script setup>

import userType from "@/pages/computer/page/home/data/userType.vue";
import pageType from "@/pages/computer/page/home/data/pageType.vue";
import usersData from "@/pages/computer/page/home/data/usersData.vue";
import pagesData from "@/pages/computer/page/home/data/pagesData.vue";
import commentsData from "@/pages/computer/page/home/data/commentsData.vue";

</script>

<template>

  <div class="top">
    <div class="card">
      <div class="arco-grid">
        <div class="content1">
          <div class="content">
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
          <div class="chart">
            <usersData></usersData>
          </div>
        </div>

        <div class="content2">
          <div class="content">
            <div class="title">内容发布量</div>
            <a-statistic :value="52164" :value-style="{fontSize: '18px'}" show-group-separator/>
            <br>
            <span>较昨日</span>
            <a-statistic :value="625" :value-style="{ color: '#0fbf60',fontSize: '12px' }">
              <template #suffix>
                <icon-arrow-rise/>
              </template>
            </a-statistic>
          </div>
          <div class="chart">
            <pagesData></pagesData>
          </div>
        </div>

        <div class="content3">
          <div class="content">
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
          <div class="chart">
            <commentsData></commentsData>
          </div>
        </div>

        <div class="content4">
          <div class="content">
            <div class="title">用户分布</div>
            <a-statistic :value="12670" :value-style="{fontSize: '18px'}" show-group-separator/>
            <br>
            <span>较昨日</span>
            <a-statistic :value="50" :value-style="{ color: '#0fbf60',fontSize: '12px' }">
              <template #suffix>
                <icon-arrow-rise/>
              </template>
            </a-statistic>
          </div>
          <div class="chart">
            <userType></userType>
          </div>
        </div>

      </div>
    </div>
  </div>

  <div class="pageType">
    <pageType></pageType>
  </div>

</template>

<style scoped>
.top {
  margin: 20px;
}

.card {
  padding-bottom: 20px;
}

.arco-grid {
  display: grid;
  gap: 12px;
  grid-template-columns: repeat(24, minmax(0px, 1fr));
}

div {
  color: black;
}

.content {
  float: left;
  width: 100px;
  margin-top: 20px;

  span {
    font-size: 12px;
    padding-right: 8px;
    color: var(--color-text-2);
  }
}

.title {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 10px;
  color: var(--color-text-2);
  white-space: nowrap;
}

.chart {
  float: right;
  width: calc(100% - 108px);
  left: -120px;
  vertical-align: bottom;
}

.content1 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);

}

.content2 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(245, 254, 242) 0%, rgb(230, 254, 238) 100%);

}

.content3 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);

}

.content4 {
  grid-column: span 6 / span 6;
  background: linear-gradient(rgb(247, 247, 255) 0%, rgb(236, 236, 255) 100%);

}


.pageType {
  margin-top: 20px;
  margin-left: 20px;
}

</style>
