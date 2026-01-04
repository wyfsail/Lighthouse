<script setup>

import userType from "@/pages/computer/page/home/data/userType.vue";
import pageType from "@/pages/computer/page/home/data/pageType.vue";
import usersData from "@/pages/computer/page/home/data/usersData.vue";
import pagesData from "@/pages/computer/page/home/data/pagesData.vue";
import commentsData from "@/pages/computer/page/home/data/commentsData.vue";

</script>

<template>

  <div class="dashboard-container">
    <div class="stats-grid">
      <div class="stat-card card-blue">
        <div class="card-header">
          <div class="card-info">
            <div class="card-title">访问人次</div>
            <div class="card-value">
              <a-statistic :value="12670" :value-style="{fontSize: '32px', fontWeight: '700', color: '#1d2129'}" show-group-separator/>
            </div>
            <div class="card-footer">
              <span class="footer-label">较昨日</span>
              <a-statistic :value="50" :value-style="{ color: '#00b96b',fontSize: '14px', fontWeight: '600' }">
                <template #suffix>
                  <icon-arrow-rise/>
                </template>
              </a-statistic>
            </div>
          </div>
          <div class="card-icon-wrapper icon-blue">
            <icon-user-group :size="32" />
          </div>
        </div>
        <div class="card-chart">
          <usersData></usersData>
        </div>
      </div>

      <div class="stat-card card-green">
        <div class="card-header">
          <div class="card-info">
            <div class="card-title">内容发布量</div>
            <div class="card-value">
              <a-statistic :value="52164" :value-style="{fontSize: '32px', fontWeight: '700', color: '#1d2129'}" show-group-separator/>
            </div>
            <div class="card-footer">
              <span class="footer-label">较昨日</span>
              <a-statistic :value="625" :value-style="{ color: '#00b96b',fontSize: '14px', fontWeight: '600' }">
                <template #suffix>
                  <icon-arrow-rise/>
                </template>
              </a-statistic>
            </div>
          </div>
          <div class="card-icon-wrapper icon-green">
            <icon-file :size="32" />
          </div>
        </div>
        <div class="card-chart">
          <pagesData></pagesData>
        </div>
      </div>

      <div class="stat-card card-orange">
        <div class="card-header">
          <div class="card-info">
            <div class="card-title">评论总量</div>
            <div class="card-value">
              <a-statistic :value="5843" :value-style="{fontSize: '32px', fontWeight: '700', color: '#1d2129'}" show-group-separator/>
            </div>
            <div class="card-footer">
              <span class="footer-label">较昨日</span>
              <a-statistic :value="213" :value-style="{ color: '#00b96b',fontSize: '14px', fontWeight: '600' }">
                <template #suffix>
                  <icon-arrow-rise/>
                </template>
              </a-statistic>
            </div>
          </div>
          <div class="card-icon-wrapper icon-orange">
            <icon-message :size="32" />
          </div>
        </div>
        <div class="card-chart">
          <commentsData></commentsData>
        </div>
      </div>

      <div class="stat-card card-purple">
        <div class="card-header">
          <div class="card-info">
            <div class="card-title">用户分布</div>
            <div class="card-value">
              <a-statistic :value="12670" :value-style="{fontSize: '32px', fontWeight: '700', color: '#1d2129'}" show-group-separator/>
            </div>
            <div class="card-footer">
              <span class="footer-label">较昨日</span>
              <a-statistic :value="50" :value-style="{ color: '#00b96b',fontSize: '14px', fontWeight: '600' }">
                <template #suffix>
                  <icon-arrow-rise/>
                </template>
              </a-statistic>
            </div>
          </div>
          <div class="card-icon-wrapper icon-purple">
            <icon-apps :size="32" />
          </div>
        </div>
        <div class="card-chart">
          <userType></userType>
        </div>
      </div>
    </div>

    <div class="chart-container">
      <pageType></pageType>
    </div>
  </div>

</template>

<style scoped>
.dashboard-container {
  padding: 20px;
  min-height: 100%;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
  overflow: hidden;
}

.stat-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 3px;
  background: linear-gradient(90deg, var(--card-color-start), var(--card-color-end));
}

.card-blue {
  --card-color-start: #667eea;
  --card-color-end: #764ba2;
}

.card-green {
  --card-color-start: #11998e;
  --card-color-end: #38ef7d;
}

.card-orange {
  --card-color-start: #f093fb;
  --card-color-end: #f5576c;
}

.card-purple {
  --card-color-start: #4facfe;
  --card-color-end: #00f2fe;
}

.stat-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}

.card-info {
  flex: 1;
}

.card-title {
  font-size: 14px;
  color: #86909c;
  margin-bottom: 12px;
  font-weight: 500;
}

.card-value {
  margin-bottom: 8px;
}

.card-footer {
  display: flex;
  align-items: center;
  gap: 6px;
}

.footer-label {
  font-size: 13px;
  color: #86909c;
}

.card-icon-wrapper {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  color: white;
  transition: all 0.3s ease;
}

.stat-card:hover .card-icon-wrapper {
  transform: scale(1.08) rotate(-5deg);
}

.icon-blue {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  box-shadow: 0 4px 16px rgba(102, 126, 234, 0.3);
}

.icon-green {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
  box-shadow: 0 4px 16px rgba(17, 153, 142, 0.3);
}

.icon-orange {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  box-shadow: 0 4px 16px rgba(245, 87, 108, 0.3);
}

.icon-purple {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  box-shadow: 0 4px 16px rgba(79, 172, 254, 0.3);
}

.card-chart {
  margin-top: 12px;
  height: 100px;
  opacity: 0.9;
  transition: opacity 0.3s ease;
}

.stat-card:hover .card-chart {
  opacity: 1;
}

.chart-container {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.chart-container:hover {
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
}

/* 数字样式优化 */
:deep(.arco-statistic-value) {
  font-variant-numeric: tabular-nums;
  letter-spacing: -0.5px;
}

/* 响应式设计 */
@media (max-width: 1400px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .dashboard-container {
    padding: 12px;
  }
}

</style>
