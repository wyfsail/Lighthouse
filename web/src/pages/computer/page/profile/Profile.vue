<script setup>
import { onMounted, ref, reactive, computed } from 'vue';
import { getUserProfileListAPI, getUserProfileDetailAPI, getUserProfileSummaryAPI } from '@/api/computer/system.js';
import { Message } from '@arco-design/web-vue';

const loading = ref(false);
const dataList = ref([]);
const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
});

// 详情弹窗
const detailVisible = ref(false);
const currentProfile = ref(null);
const profileLoading = ref(false);

const columns = [
  {
    title: '用户ID',
    dataIndex: 'userId',
    width: 100,
  },
  {
    title: '用户名',
    dataIndex: 'username',
    width: 150,
  },
  {
    title: '真实姓名',
    dataIndex: 'realName',
    width: 120,
  },
  {
    title: '关键词',
    dataIndex: 'keywords',
    ellipsis: true,
    tooltip: true,
    slotName: 'keywords',
  },
  {
    title: '性格标签',
    dataIndex: 'nature',
    width: 200,
    slotName: 'nature',
  },
  {
    title: '活跃时段',
    dataIndex: 'personal',
    width: 150,
  },
  {
    title: '风险等级',
    dataIndex: 'riskLevel',
    width: 120,
    slotName: 'riskLevel',
  },
  {
    title: '操作',
    slotName: 'optional',
    width: 150,
  }
];

const defaultTrackingSummary = {
  pvCount: 0,
  clickCount: 0,
  errorCount: 0,
  dwellCount: 0,
  lastEventTime: null,
  lastPageUrl: ''
};

const defaultSummary = {
  totalUsers: 0,
  riskDistribution: {},
  topKeywords: [],
  averageMoodEntries: 0,
  highlightUsers: [],
  trackingSummary: { ...defaultTrackingSummary }
};

const profileSummary = ref({ ...defaultSummary });
const summarySource = computed(() => profileSummary.value || defaultSummary);

const summaryCards = computed(() => {
  const summary = summarySource.value;
  return [
    {
      label: '学生总数',
      value: summary.totalUsers || 0,
      hint: '当前采集的画像样本量'
    },
    {
      label: '人均心情打卡',
      value: summary.averageMoodEntries || 0,
      hint: '反映常规的情绪追踪'
    }
  ];
});

const riskBreakdown = computed(() => {
  const summary = summarySource.value;
  return Object.entries(summary.riskDistribution || {}).map(([level, count]) => ({
    level,
    count
  }));
});

const highlightUsers = computed(() => summarySource.value.highlightUsers || []);
const summaryKeywords = computed(() => summarySource.value.topKeywords || []);
const trackingSummary = computed(() => summarySource.value.trackingSummary || defaultTrackingSummary);
const detailTrackingSummary = computed(() => currentProfile.value?.trackingSummary || defaultTrackingSummary);
const formatTimestamp = (value) => {
  if (!value) {
    return '暂无';
  }
  try {
    return new Date(value).toLocaleString();
  } catch (error) {
    return value;
  }
};

const fetchSummary = async () => {
  try {
    const res = await getUserProfileSummaryAPI();
    if (res.code === 200 && res.data) {
      profileSummary.value = {
        ...defaultSummary,
        ...res.data,
        trackingSummary: {
          ...defaultTrackingSummary,
          ...(res.data.trackingSummary || {})
        }
      };
    } else {
      profileSummary.value = { ...defaultSummary };
    }
  } catch (err) {
    console.error(err);
    Message.error('画像概览获取失败');
  }
};

const fetchData = async (page = 1) => {
  loading.value = true;
  try {
    const res = await getUserProfileListAPI({
      current: page,
      size: pagination.pageSize
    });
    if (res.code === 200) {
      const records = Array.isArray(res?.data?.records)
        ? res.data.records
        : Array.isArray(res?.data)
          ? res.data
          : [];
      dataList.value = records;
      pagination.total = typeof res?.data?.total === 'number' ? res.data.total : records.length;
      pagination.current = page;
    }
  } catch (err) {
    console.error(err);
    Message.error('获取数据失败');
    dataList.value = [];
  } finally {
    loading.value = false;
  }
};

const handlePageChange = (page) => {
  fetchData(page);
};

const defaultBehavior = {
  postCount: 0,
  commentCount: 0,
  likeCount: 0,
  moodCheckIn: 0,
  lastActive: '未知',
  activeRate: 0
};

const viewDetail = async (record) => {
  detailVisible.value = true;
  profileLoading.value = true;
  try {
    const res = await getUserProfileDetailAPI(record.userId);
    if (res.code === 200 && res.data) {
      const data = res.data;
      currentProfile.value = {
        ...record,
        ...data,
        keywords: data.keywords || [],
        nature: data.nature || [],
        behavior: {
          ...defaultBehavior,
          ...(data.behavior || {})
        },
        suggestions: data.suggestions || [],
        trackingSummary: {
          ...(data.trackingSummary || {})
        }
      };
    } else {
      currentProfile.value = {
        ...record,
        keywords: [],
        nature: [],
        behavior: defaultBehavior,
        suggestions: [],
        trackingSummary: { ...defaultTrackingSummary }
      };
    }
  } catch (err) {
    console.error(err);
    Message.error('获取详情失败');
    currentProfile.value = {
      ...record,
      keywords: [],
      nature: [],
      behavior: defaultBehavior,
      suggestions: [],
      trackingSummary: { ...defaultTrackingSummary }
    };
  } finally {
    profileLoading.value = false;
  }
};

const getRiskColor = (level) => {
  const colorMap = {
    'HIGH': 'red',
    'MEDIUM': 'orange',
    'LOW': 'green',
    'NORMAL': 'blue'
  };
  return colorMap[level] || 'gray';
};

const getRiskText = (level) => {
  const textMap = {
    'HIGH': '高风险',
    'MEDIUM': '中等风险',
    'LOW': '低风险',
    'NORMAL': '正常'
  };
  return textMap[level] || '未评估';
};

onMounted(() => {
  fetchData();
  fetchSummary();
});
</script>

<template>
  <div class="profile-container">
  <div class="header">
    <h2>📊 学生用户画像管理</h2>
    <a-space>
      <a-button type="primary" @click="fetchData(pagination.current)">
        <template #icon>
          <icon-refresh />
        </template>
        刷新
      </a-button>
      <a-button type="secondary" @click="fetchSummary">
        刷新画像概览
      </a-button>
    </a-space>
  </div>

  <div class="profile-summary">
    <a-row :gutter="16">
      <a-col :span="6" v-for="card in summaryCards" :key="card.label">
        <a-card bordered>
          <div class="stat-label">{{ card.label }}</div>
          <div class="stat-value">{{ card.value }}</div>
          <div class="stat-hint">{{ card.hint }}</div>
        </a-card>
      </a-col>
    </a-row>

    <div class="summary-meta">
      <div class="risk-breakdown">
        <div 
          class="risk-chip" 
          v-for="item in riskBreakdown" 
          :key="item.level"
          :style="{ borderColor: getRiskColor(item.level) }"
        >
          <span class="chip-label">{{ getRiskText(item.level) }}</span>
          <span class="chip-value">{{ item.count }} 人</span>
        </div>
      </div>

      <div class="keyword-cloud">
        <span class="cloud-title">关键词热点</span>
        <div>
          <span 
            v-for="keyword in summaryKeywords" 
            :key="keyword" 
            class="keyword-pill"
          >
            {{ keyword }}
          </span>
        </div>
      </div>
    </div>

    <div class="tracking-panel">
      <h4>Web 埋点行为画像</h4>
      <a-row gutter="16">
        <a-col :span="6">
          <a-card bordered>
            <div class="stat-label">页面访问</div>
            <div class="stat-value">{{ trackingSummary.pvCount || 0 }}</div>
            <div class="stat-hint">累计 PV</div>
          </a-card>
        </a-col>
        <a-col :span="6">
          <a-card bordered>
            <div class="stat-label">点击事件</div>
            <div class="stat-value">{{ trackingSummary.clickCount || 0 }}</div>
            <div class="stat-hint">交互次数</div>
          </a-card>
        </a-col>
        <a-col :span="6">
          <a-card bordered>
            <div class="stat-label">错误数量</div>
            <div class="stat-value">{{ trackingSummary.errorCount || 0 }}</div>
            <div class="stat-hint">异常事件</div>
          </a-card>
        </a-col>
        <a-col :span="6">
          <a-card bordered>
            <div class="stat-label">停留事件</div>
            <div class="stat-value">{{ trackingSummary.dwellCount || 0 }}</div>
            <div class="stat-hint">留存判断</div>
          </a-card>
        </a-col>
      </a-row>
      <div class="tracking-meta">
        <div>最后埋点：{{ formatTimestamp(trackingSummary.lastEventTime) }}</div>
        <div>最后页面：{{ trackingSummary.lastPageUrl || '暂无' }}</div>
      </div>
    </div>

    <div class="highlight-list" v-if="highlightUsers.length">
      <h3>近期活跃高风险用户</h3>
      <a-row gutter="16">
        <a-col :span="6" v-for="user in highlightUsers" :key="user.userId">
          <a-card bordered>
            <div class="highlight-id">用户 {{ user.userId }}</div>
            <div class="highlight-risk">
              <a-tag :color="getRiskColor(user.riskLevel)">
                {{ getRiskText(user.riskLevel) }}
              </a-tag>
            </div>
            <div class="highlight-meta">
              最近活跃：{{ user.lastActive || '未知' }}
            </div>
            <div class="highlight-meta">
              发帖数量：{{ user.postCount || 0 }} 条
            </div>
          </a-card>
        </a-col>
      </a-row>
    </div>
  </div>

  <a-table 
      :columns="columns" 
      :data="dataList" 
      :loading="loading"
      :pagination="{
        current: pagination.current,
        pageSize: pagination.pageSize,
        total: pagination.total,
        showTotal: true,
      }"
      @page-change="handlePageChange"
    >
      <template #keywords="{ record }">
        <a-space wrap v-if="record.keywords && record.keywords.length > 0">
          <a-tag 
            v-for="(keyword, index) in record.keywords.slice(0, 3)" 
            :key="index"
            color="arcoblue"
          >
            {{ keyword }}
          </a-tag>
          <a-tag v-if="record.keywords.length > 3" color="gray">
            +{{ record.keywords.length - 3 }}
          </a-tag>
        </a-space>
        <span v-else style="color: #999;">暂无数据</span>
      </template>
      
      <template #nature="{ record }">
        <a-space wrap v-if="record.nature && record.nature.length > 0">
          <a-tag 
            v-for="(tag, index) in record.nature" 
            :key="index"
            color="purple"
          >
            {{ tag }}
          </a-tag>
        </a-space>
        <span v-else style="color: #999;">暂无数据</span>
      </template>
      
      <template #riskLevel="{ record }">
        <a-tag :color="getRiskColor(record.riskLevel)">
          {{ getRiskText(record.riskLevel) }}
        </a-tag>
      </template>
      
      <template #optional="{ record }">
        <a-button type="text" @click="viewDetail(record)">
          <template #icon>
            <icon-eye />
          </template>
          查看详情
        </a-button>
      </template>
    </a-table>

    <!-- 详情弹窗 -->
    <a-modal 
      v-model:visible="detailVisible"
      title="用户画像详情"
      width="800px"
      :footer="false"
    >
      <a-spin :loading="profileLoading" style="width: 100%;">
        <div v-if="currentProfile" class="profile-detail">
          <!-- 基本信息 -->
          <div class="detail-section">
            <h3>👤 基本信息</h3>
            <a-descriptions :column="2" bordered>
              <a-descriptions-item label="用户ID">
                {{ currentProfile.userId }}
              </a-descriptions-item>
              <a-descriptions-item label="用户名">
                {{ currentProfile.username }}
              </a-descriptions-item>
              <a-descriptions-item label="真实姓名">
                {{ currentProfile.realName || '未填写' }}
              </a-descriptions-item>
              <a-descriptions-item label="风险等级">
                <a-tag :color="getRiskColor(currentProfile.riskLevel)">
                  {{ getRiskText(currentProfile.riskLevel) }}
                </a-tag>
              </a-descriptions-item>
            </a-descriptions>
          </div>

          <!-- AI画像分析 -->
          <div class="detail-section">
            <h3>🤖 AI 画像分析</h3>
            <a-card>
              <div class="profile-item">
                <h4>💭 关键词云</h4>
                <a-space wrap>
                  <a-tag 
                    v-for="(keyword, index) in currentProfile.keywords" 
                    :key="index"
                    color="arcoblue"
                    :style="{ fontSize: (14 + (5 - index % 5) * 2) + 'px' }"
                  >
                    {{ keyword }}
                  </a-tag>
                </a-space>
                <div v-if="!currentProfile.keywords || currentProfile.keywords.length === 0" class="empty-tip">
                  暂无关键词数据
                </div>
              </div>

              <a-divider />

              <div class="profile-item">
                <h4>🏷️ 性格标签</h4>
                <a-space wrap>
                  <a-tag 
                    v-for="(tag, index) in currentProfile.nature" 
                    :key="index"
                    color="purple"
                    size="large"
                  >
                    {{ tag }}
                  </a-tag>
                </a-space>
                <div v-if="!currentProfile.nature || currentProfile.nature.length === 0" class="empty-tip">
                  暂无性格标签
                </div>
              </div>

              <a-divider />

              <div class="profile-item">
                <h4>⏰ 活跃时段</h4>
                <div class="personal-text">
                  {{ currentProfile.personal || '暂无活跃时段数据' }}
                </div>
              </div>
            </a-card>
          </div>

          <!-- 行为特征 -->
          <div class="detail-section" v-if="currentProfile.behavior">
            <h3>📈 行为特征</h3>
            <a-descriptions :column="2" bordered>
              <a-descriptions-item label="发帖数量">
                {{ currentProfile.behavior.postCount || 0 }} 条
              </a-descriptions-item>
              <a-descriptions-item label="评论数量">
                {{ currentProfile.behavior.commentCount || 0 }} 条
              </a-descriptions-item>
              <a-descriptions-item label="点赞数量">
                {{ currentProfile.behavior.likeCount || 0 }} 次
              </a-descriptions-item>
              <a-descriptions-item label="心情打卡">
                {{ currentProfile.behavior.moodCheckIn || 0 }} 天
              </a-descriptions-item>
              <a-descriptions-item label="最近活跃">
                {{ currentProfile.behavior.lastActive || '未知' }}
              </a-descriptions-item>
              <a-descriptions-item label="活跃度">
                <a-progress 
                  :percent="currentProfile.behavior.activeRate || 0" 
                  :color="currentProfile.behavior.activeRate > 60 ? '#00b42a' : '#ff7d00'"
                />
              </a-descriptions-item>
            </a-descriptions>
          </div>

          <!-- AI建议 -->
          <div class="detail-section" v-if="currentProfile.suggestions">
            <h3>💡 AI 干预建议</h3>
            <a-alert type="info">
              <template #icon>
                <icon-info-circle />
              </template>
              <ul class="suggestions-list">
                <li v-for="(suggestion, index) in currentProfile.suggestions" :key="index">
                  {{ suggestion }}
                </li>
              </ul>
            </a-alert>
          </div>

          <div class="detail-section tracking-section" v-if="detailTrackingSummary">
            <h3>🌐 行为埋点画像</h3>
            <a-row gutter="16">
              <a-col :span="6">
                <a-card bordered>
                  <div class="stat-label">页面访问</div>
                  <div class="stat-value">{{ detailTrackingSummary.pvCount || 0 }}</div>
                </a-card>
              </a-col>
              <a-col :span="6">
                <a-card bordered>
                  <div class="stat-label">交互点击</div>
                  <div class="stat-value">{{ detailTrackingSummary.clickCount || 0 }}</div>
                </a-card>
              </a-col>
              <a-col :span="6">
                <a-card bordered>
                  <div class="stat-label">错误事件</div>
                  <div class="stat-value">{{ detailTrackingSummary.errorCount || 0 }}</div>
                </a-card>
              </a-col>
              <a-col :span="6">
                <a-card bordered>
                  <div class="stat-label">停留触发</div>
                  <div class="stat-value">{{ detailTrackingSummary.dwellCount || 0 }}</div>
                </a-card>
              </a-col>
            </a-row>
            <div class="tracking-meta">
              <div>最后埋点：{{ formatTimestamp(detailTrackingSummary.lastEventTime) }}</div>
              <div>最近页面：{{ detailTrackingSummary.lastPageUrl || '暂无' }}</div>
            </div>
          </div>
        </div>
      </a-spin>
    </a-modal>
  </div>
</template>

<style scoped lang="scss">
.profile-container {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  min-height: calc(100vh - 100px);
  
  .header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    
    h2 {
      margin: 0;
      color: #333;
      font-weight: 600;
      font-size: 20px;
    }
  }
}

.profile-detail {
  .detail-section {
    margin-bottom: 24px;
    
    h3 {
      margin: 0 0 16px 0;
      color: #333;
      font-weight: 600;
      font-size: 16px;
      border-left: 4px solid #165dff;
      padding-left: 12px;
    }
  }

  .profile-item {
    margin-bottom: 20px;

    &:last-child {
      margin-bottom: 0;
    }
    
    h4 {
      margin: 0 0 12px 0;
      color: #666;
      font-weight: 500;
      font-size: 14px;
    }

    .empty-tip {
      color: #999;
      font-size: 13px;
      padding: 8px 0;
    }

    .personal-text {
      padding: 12px 16px;
      background: #f7f8fa;
      border-radius: 4px;
      color: #333;
      line-height: 1.6;
    }
  }

  .suggestions-list {
    margin: 0;
    padding-left: 20px;

    li {
      margin-bottom: 8px;
      line-height: 1.6;

      &:last-child {
        margin-bottom: 0;
      }
    }
  }
}

.profile-summary {
  margin-bottom: 24px;
  background: #f7f9fe;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e9edf7;

  .tracking-panel {
    margin-top: 20px;
    background: #fff;
    border-radius: 12px;
    border: 1px solid #dde3f1;
    padding: 16px;

    h4 {
      margin-bottom: 16px;
      font-weight: 600;
      color: #2f4ed8;
    }

    .tracking-meta {
      display: flex;
      justify-content: space-between;
      margin-top: 12px;
      font-size: 13px;
      color: #6f7682;
      flex-wrap: wrap;
      gap: 12px;
    }
  }

  .summary-meta {
    margin-top: 16px;
    display: flex;
    justify-content: space-between;
    gap: 16px;
    flex-wrap: wrap;

    .risk-breakdown {
      display: flex;
      flex-wrap: wrap;
      gap: 12px;
    }

    .risk-chip {
      padding: 6px 12px;
      border-radius: 20px;
      border: 1px solid;
      background: #fff;
      display: flex;
      align-items: center;
      gap: 6px;
      font-size: 12px;
    }

    .chip-label {
      font-weight: 500;
      color: #333;
    }

    .chip-value {
      color: #888;
    }

    .keyword-cloud {
      min-width: 280px;
      background: #fff;
      border-radius: 8px;
      padding: 12px;
      border: 1px dashed #c4c9df;

      .cloud-title {
        display: inline-block;
        margin-bottom: 6px;
        color: #1f5feb;
        font-size: 13px;
      }
    }

    .keyword-pill {
      display: inline-block;
      margin: 4px 6px 0 0;
      padding: 4px 10px;
      border-radius: 999px;
      background: #e6ecff;
      font-size: 12px;
      color: #1f47d6;
    }
  }

  .highlight-list {
    margin-top: 20px;

    h3 {
      margin-bottom: 12px;
      font-weight: 600;
      color: #2f3240;
    }

    .highlight-id {
      font-size: 14px;
      font-weight: 600;
      margin-bottom: 8px;
    }

    .highlight-risk {
      margin-bottom: 8px;
    }

    .highlight-meta {
      color: #6f7388;
      font-size: 13px;
      margin-bottom: 4px;
    }
  }
}

.tracking-section {
  .tracking-meta {
    display: flex;
    gap: 24px;
    font-size: 13px;
    color: #5c6271;
    flex-wrap: wrap;
  }
}
</style>


