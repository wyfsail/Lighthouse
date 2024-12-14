<template>
    <div class="question-list">
            <a-table :data="questionList" :columns="columns" :pagination="pagination" :loading="loading"
                @page-change="onPageChange">
                <!-- 答案列 -->
                <template #answers="{ record }">
                    <a-popover position="right">
                        <a-button type="text">查看答案</a-button>
                        <template #content>
                            <div class="answers-detail">
                                <div v-for="(answer, index) in record.answers" :key="index">
                                    <div class="answer-item">
                                        <span
                                            class="question-title">{{ `${index + 1}. ${getQuestionTitle(index)}` }}</span>
                                        <span class="answer-content">{{ formatAnswer(answer, index) }}</span>
                                    </div>
                                </div>
                            </div>
                        </template>
                    </a-popover>
                </template>

                <!-- 状态列 -->
                <template #status="{ record }">
                    <a-tag :color="getStatusColor(record.status)">
                        {{ getStatusText(record.status) }}
                    </a-tag>
                </template>

                <!-- 操作列 -->
                <template #operations="{ record }">
                    <a-space>
                        <a-button type="text" @click="handleView(record)">
                            详情
                        </a-button>
                        <a-button type="text" status="danger" @click="handleDelete(record)">
                            删除
                        </a-button>
                    </a-space>
                </template>
            </a-table>
    </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { Message, Modal } from '@arco-design/web-vue';

// 表格列定义
const columns = [
    {
        title: '提交时间',
        dataIndex: 'submitTime',
    },
    {
        title: '问卷标题',
        dataIndex: 'title',
    },
    {
        title: '答案',
        slotName: 'answers',
    },
    {
        title: '状态',
        slotName: 'status',
    },
    {
        title: '操作',
        slotName: 'operations',
        width: 150,
    }
];

// 数据相关
const questionList = ref([]);
const loading = ref(false);
const pagination = ref({
    total: 0,
    current: 1,
    pageSize: 10,
});

// 获取问卷列表数据
const fetchQuestionList = async (page = 1) => {
    loading.value = true;
    try {
        // 这里替换为实际的API调用
        const { data, total } = await getQuestionList({
            page,
            pageSize: pagination.value.pageSize
        });
        questionList.value = data;
        pagination.value.total = total;
    } catch (error) {
        Message.error('获取列表失败');
    } finally {
        loading.value = false;
    }
};

// 分页变化
const onPageChange = (page) => {
    pagination.value.current = page;
    fetchQuestionList(page);
};

// 格式化答案显示
const formatAnswer = (answer, questionIndex) => {
    const question = questions.value[questionIndex];
    if (!question) return answer;

    if (question.type === 'radio' || question.type === 'checkbox') {
        if (Array.isArray(answer)) {
            return answer.map(value => {
                const option = question.options.find(opt => opt.value === value);
                return option ? option.label : value;
            }).join(', ');
        }
        const option = question.options.find(opt => opt.value === answer);
        return option ? option.label : answer;
    }
    return answer;
};

// 获取问题标题
const getQuestionTitle = (index) => {
    return questions.value[index]?.title || '';
};

// 状态相关
const getStatusColor = (status) => {
    const statusMap = {
        completed: 'green',
        pending: 'orange',
        invalid: 'red',
    };
    return statusMap[status] || 'gray';
};

const getStatusText = (status) => {
    const statusMap = {
        completed: '已完成',
        pending: '待处理',
        invalid: '已作废',
    };
    return statusMap[status] || '未知状态';
};

// 操作相关
const handleView = (record) => {
    // 实现查看详情逻辑
    console.log('查看详情:', record);
};

const handleDelete = (record) => {
    Modal.confirm({
        title: '确认删除',
        content: '确定要删除这条问卷记录吗？',
        onOk: async () => {
            try {
                // 这里替换为实际的删除API调用
                await deleteQuestion(record.id);
                Message.success('删除成功');
                fetchQuestionList(pagination.value.current);
            } catch (error) {
                Message.error('删除失败');
            }
        },
    });
};

onMounted(() => {
    fetchQuestionList();
});
</script>

<style scoped>
.question-list {
    padding: 20px;
}

.card-title {
    font-size: 18px;
    font-weight: bold;
}

.answers-detail {
    max-width: 400px;
    max-height: 400px;
    overflow-y: auto;
}

.answer-item {
    padding: 8px 0;
    border-bottom: 1px solid #f0f0f0;
}

.answer-item:last-child {
    border-bottom: none;
}

.question-title {
    font-weight: bold;
    display: block;
    margin-bottom: 4px;
}

.answer-content {
    color: #666;
}
</style>