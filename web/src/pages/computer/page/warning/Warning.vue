<script setup>
import { computed, onMounted, ref } from 'vue';
import { getWarningListAPI, handleWarningAPI, getWarningSummaryAPI } from '@/api/computer/system.js';
import { Message } from '@arco-design/web-vue';

const loading = ref(false);
const dataList = ref([]);

const createEmptySummary = () => ({
  totalPosts: 0,
  warningCount: 0,
  resolvedCount: 0,
  normalCount: 0,
  todayWarningCount: 0,
  typeDistribution: [],
  recentWarnings: [],
  aiCareEnabled: false,
});

const summary = ref(createEmptySummary());

const summaryCards = computed(() => [
  {
    label: '总帖子',
    value: summary.value.totalPosts || 0,
    hint: '情绪大盘基础容量',
  },
  {
    label: '风险帖子',
    value: summary.value.warningCount || 0,
    hint: 'AI 模型感知',
  },
  {
    label: '今日预警',
    value: summary.value.todayWarningCount || 0,
    hint: '24 小时内检测',
  },
  {
    label: '已化解',
    value: summary.value.resolvedCount || 0,
    hint: '运营响应结果',
  },
]);

const aiCareActive = computed(() => summary.value.aiCareEnabled);
const aiCareMessage = computed(() =>
  aiCareActive.value
    ? '系统立刻给出了干预方案，用户点击即可开始冥想。'
    : '当前无高风险发帖，继续监测即可。'
);

const columns = [
  {
    title: '帖子ID',
    dataIndex: 'id',
    width: 150,
  },
  {
    title: '内容摘要',
    dataIndex: 'content',
    ellipsis: true,
  },
  {
    title: '发布时间',
    dataIndex: 'createTime',
    width: 180,
  },
  {
    title: '状态',
    dataIndex: 'status',
    width: 100,
    slotName: 'status',
  },
  {
    title: '操作',
    slotName: 'optional',
    width: 200,
  }
];

const fetchData = async () => {
  loading.value = true;
  try {
    const res = await getWarningListAPI();
    if (res.code === 200) {
      dataList.value = Array.isArray(res?.data) ? res.data : [];
    }
  } catch (err) {
    console.error(err);
    dataList.value = [];
  } finally {
    loading.value = false;
  }
};

const fetchSummary = async () => {
  try {
    const res = await getWarningSummaryAPI();
    if (res.code === 200 && res.data) {
      summary.value = {
        ...createEmptySummary(),
        ...res.data,
      };
      summary.value.typeDistribution = Array.isArray(summary.value.typeDistribution) ? summary.value.typeDistribution : [];
      summary.value.recentWarnings = Array.isArray(summary.value.recentWarnings) ? summary.value.recentWarnings : [];
    }
  } catch (err) {
    console.error(err);
  }
};

const refreshAll = async () => {
  await fetchData();
  await fetchSummary();
};

const handleAction = async (record, action) => {
  try {
    const res = await handleWarningAPI(record.id, action);
    if (res.code === 200) {
      Message.success('操作成功');
      refreshAll();
    } else {
      Message.error(res.msg || '操作失败');
    }
  } catch (err) {
    console.error(err);
  }
};

const handleAICareClick = () => {
  Message.info('已触发 AI 关怀提醒，移动端展示减压入口。');
};

onMounted(() => {
  refreshAll();
});
</script>

<template>
  <div class="warning-container">
    <div class="analysis-panels">
      <a-row gutter="16">
        <a-col :span="6" v-for="card in summaryCards" :key="card.label">
          <a-card bordered>
            <div class="stat-label">{{ card.label }}</div>
            <div class="stat-value">{{ card.value }}</div>
            <div class="stat-hint">{{ card.hint }}</div>
          </a-card>
        </a-col>
      </a-row>

      <a-card class="ai-care-card">
        <div class="ai-care-head">
          <span class="ai-care-root">AI/bullying/model.py · 这是我们的核心情感分析引擎</span>
          <span class="ai-care-sub">“请看移动端，当后台分析出该用户存在压力时……”</span>
        </div>
        <p class="ai-care-body">
          在我的后台管理模块的预警管理页面可以看到系统联动数据集成后的分析大盘，刷新“减压空间”首页会自动弹出“AI 关怀提醒”卡片，系统立刻给出干预方案，用户点击即可开启冥想。这就是从数据集成这些模块打通后的全过程。
        </p>
        <a-space class="ai-care-actions">
          <a-button type="primary" size="mini" @click="handleAICareClick">推送干预 · 开始冥想</a-button>
          <a-button status="warning" size="mini" @click="handleAICareClick">展示关怀方案</a-button>
        </a-space>
        <div class="ai-care-note">{{ aiCareMessage }}</div>
      </a-card>

      <div class="analysis-board">
        <h4>分析大盘 · 风险类型分布</h4>
        <div class="type-grid">
          <div
            v-for="typeInfo in summary.typeDistribution"
            :key="typeInfo.type"
            class="type-chip"
          >
            <span>{{ typeInfo.type || '其他' }}</span>
            <span>{{ typeInfo.count }} 条</span>
          </div>
        </div>
        <div class="recent-block">
          <h5>最新风控预警</h5>
          <ul>
            <li v-for="item in summary.recentWarnings" :key="item.id">
              <strong>{{ item.type || '其他类型' }}</strong>
              <p>{{ item.content }}</p>
              <small>发布时间：{{ item.createTime }}</small>
            </li>
          </ul>
        </div>
      </div>
    </div>

    <div class="header">
      <h2>心理预警监控台</h2>
      <a-button type="primary" @click="refreshAll">刷新</a-button>
    </div>
    
    <a-table 
      :columns="columns" 
      :data="dataList" 
      :loading="loading"
      :pagination="{ pageSize: 10 }"
    >
      <template #status="{ record }">
        <a-tag color="red" v-if="record.status === 'WARNING'">高风险</a-tag>
        <a-tag color="green" v-else>正常</a-tag>
      </template>
      
      <template #optional="{ record }">
        <a-space>
          <a-button type="primary" size="mini" @click="handleAction(record, 'RESOLVED')">已处理</a-button>
          <a-button status="warning" size="mini" @click="handleAction(record, 'IGNORE')">忽略</a-button>
        </a-space>
      </template>
    </a-table>
  </div>
</template>

<style scoped lang="scss">
.warning-container {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  min-height: calc(100vh - 100px);

  .analysis-panels {
    display: flex;
    flex-direction: column;
    gap: 20px;
    margin-bottom: 40px;

    a-card {
      border-radius: 12px;
    }
  }

  .stat-label {
    color: #6c707a;
    font-size: 12px;
  }

  .stat-value {
    font-size: 26px;
    font-weight: 700;
    color: #111;
    margin: 6px 0;
  }

  .stat-hint {
    font-size: 12px;
    color: #8b8f9b;
  }

  .ai-care-card {
    background: #f3f6ff;
  }

  .ai-care-head {
    display: flex;
    flex-direction: column;
    gap: 4px;
    margin-bottom: 8px;
  }

  .ai-care-root {
    font-weight: 600;
    color: #2b4ed9;
  }

  .ai-care-sub {
    color: #4a4a4a;
  }

  .ai-care-body {
    margin: 8px 0;
    color: #3a3a3a;
    line-height: 1.6;
  }

  .ai-care-actions {
    margin-bottom: 8px;
  }

  .ai-care-note {
    font-size: 13px;
    color: #1f7a3c;
  }

  .analysis-board {
    background: #fff;
    border-radius: 12px;
    padding: 20px;
    border: 1px solid #eceef3;

    h4 {
      margin-bottom: 12px;
      font-weight: 600;
      color: #1f2435;
    }

    .type-grid {
      display: flex;
      flex-wrap: wrap;
      gap: 12px;
      margin-bottom: 16px;
    }

    .type-chip {
      background: #f7f8fb;
      border-radius: 8px;
      padding: 8px 14px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      min-width: 120px;
      font-size: 13px;
      color: #3a3b4d;
    }

    .recent-block {
      ul {
        list-style: none;
        padding: 0;
        margin: 0;
      }

      li {
        padding: 12px 0;
        border-bottom: 1px solid #eceef3;

        &:last-child {
          border-bottom: none;
        }
      }

      strong {
        font-size: 14px;
      }

      p {
        margin: 6px 0;
        color: #3b3d4b;
      }

      small {
        color: #8b8f9c;
      }
    }
  }

  .header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;

    h2 {
      margin: 0;
      color: #333;
      font-weight: 600;
    }
  }
}
</style>
