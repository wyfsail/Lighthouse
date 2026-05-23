<script setup>
import { ref, reactive, onMounted, computed } from 'vue';
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import { showToast, showLoadingToast, closeToast } from 'vant';
import { analyzePsychTestAPI } from "@/api/mobile/relax";

// 简易 Markdown 渲染函数，避免引入额外依赖导致构建问题
const simpleMarkdownRender = (text) => {
    if (!text) return '';
    let lines = text.split('\n');
    let html = '';
    
    lines.forEach(line => {
        line = line.trim();
        if (!line) {
            return; // 忽略空行，样式由 CSS 控制间距
        }
        
        // Headers
        if (line.startsWith('### ')) {
            html += `<h3>${line.replace('### ', '')}</h3>`;
        } else if (line.startsWith('## ')) {
            html += `<h2>${line.replace('## ', '')}</h2>`;
        } else if (line.startsWith('# ')) {
            html += `<h1>${line.replace('# ', '')}</h1>`;
        } 
        // List items (简单的处理，不包裹 ul/ol，直接用 div 模拟)
        else if (line.match(/^\d+\. /) || line.startsWith('- ')) {
            html += `<div class="list-item">${line}</div>`;
        }
        // Normal text
        else {
            html += `<p>${line}</p>`;
        }
    });
    
    // Bold
    html = html.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
    
    return html;
}

const renderedReport = computed(() => simpleMarkdownRender(analysisReport.value || ''));

// 预设多套测试题
const questionSets = [
  {
    name: "近期心理能量状态自测",
    list: [
      { id: 1, title: "最近一周，你感到身心疲惫的频率是？", options: ["几乎每天", "经常，尤其下午", "偶尔，周末就好", "几乎没有，精力充沛"] },
      { id: 2, title: "当遇到突发的小麻烦（如打翻水杯），你的第一反应是？", options: ["瞬间烦躁，想发火", "无奈叹气，默默收拾", "有点郁闷，但很快平复", "没事，正好擦擦桌子"] },
      { id: 3, title: "最近的睡眠质量如何？", options: ["入睡困难或多梦易醒", "睡得沉但醒来仍累", "偶尔熬夜，总体尚可", "沾枕即睡，醒来清爽"] },
      { id: 4, title: "你对即将到来的周末或假期有什么期待？", options: ["只想躺着，不想动", "需要补觉，但也想刷剧", "想出去走走，见见朋友", "充满计划，迫不及待"] },
      { id: 5, title: "如果要用一种天气形容你现在的心情，会是？", options: ["阴沉的梅雨天", "雾霾笼罩", "多云，偶尔有风", "晴空万里"] }
    ]
  },
  {
    name: "社交焦虑程度自测",
    list: [
      { id: 1, title: "在聚会中，你通常处于什么状态？", options: ["躲在角落玩手机", "只跟熟人聊天", "被动等待别人搭话", "积极融入，如鱼得水"] },
      { id: 2, title: "当需要当众发言时，你的身体反应是？", options: ["心跳加速，手心出汗", "声音颤抖，大脑空白", "有点紧张，但能控制", "从容淡定，侃侃而谈"] },
      { id: 3, title: "收到不熟悉的电话号码，你会？", options: ["直接挂断或不接", "犹豫很久才接", "正常接听，警惕推销", "毫无压力地接听"] },
      { id: 4, title: "走在路上感觉别人在看你，你会想？", options: ["我衣服是不是穿反了", "我走路姿势很奇怪吗", "可能只是巧合", "看就看呗，我很有魅力"] },
      { id: 5, title: "对于即将到来的团建活动，你的想法是？", options: ["找理由请假不去", "硬着头皮去，熬时间", "顺其自然，随大流", "很期待，可以玩了"] }
    ]
  },
  {
    name: "工作/学习压力自测",
    list: [
      { id: 1, title: "想到明天要上班/上学，你的心情是？", options: ["极其抗拒，甚至失眠", "有点烦，但也接受", "无所谓，日常而已", "充满干劲，有新计划"] },
      { id: 2, title: "最近是否经常出现头痛、胃痛等身体不适？", options: ["经常，查不出病因", "偶尔，休息就好", "很少，身体倍儿棒", "从未有过"] },
      { id: 3, title: "面对新的任务或挑战，第一反应是？", options: ["完了，我肯定做不好", "好麻烦，不想动", "试一试吧，尽力而为", "太好了，展示的机会"] },
      { id: 4, title: "最近的注意力集中程度如何？", options: ["很难集中，总是走神", "容易被干扰打断", "一般，能完成任务", "全神贯注，效率很高"] },
      { id: 5, title: "下班/放学后，你通常会做些什么？", options: ["躺着刷手机，不想动脑", "报复性熬夜娱乐", "运动或做点喜欢的事", "继续学习或复盘工作"] }
    ]
  }
];

const testName = ref("");
const questions = ref([]);
const currentStep = ref(0);
const answers = reactive({}); // { questionId: optionText }
const isAnalyzing = ref(false);
const showResult = ref(false);
const analysisReport = ref("");

// 初始化题目
const initQuestions = () => {
  const randomIdx = Math.floor(Math.random() * questionSets.length);
  const selected = questionSets[randomIdx];
  testName.value = selected.name;
  questions.value = selected.list;
  
  currentStep.value = 0;
  showResult.value = false;
  analysisReport.value = "";
  for (const key in answers) {
    delete answers[key];
  }
};

// 立即初始化，确保渲染时有数据
initQuestions();

// 选择答案
const selectOption = (option) => {
  const q = questions.value[currentStep.value];
  answers[q.id] = option;
  
  // 自动跳下一题
  if (currentStep.value < questions.value.length - 1) {
    setTimeout(() => {
      currentStep.value++;
    }, 300);
  } else {
    // 最后一题完成
    submitTest();
  }
};

// 提交并分析
const submitTest = async () => {
  isAnalyzing.value = true;
  showLoadingToast({
    message: 'AI 心理咨询师正在分析...',
    forbidClick: true,
    duration: 0
  });

  try {
    // 构造提交数据
    const qaList = questions.value.map(q => ({
      question: q.title,
      answer: answers[q.id]
    }));

    const res = await analyzePsychTestAPI({
      testName: testName.value,
      qaList
    });

    if (res.code === 200) {
      analysisReport.value = res.data;
      showResult.value = true;
    } else {
      showToast(res.msg || '分析失败');
    }
  } catch (err) {
    console.error(err);
    showToast('网络连接异常，请重试');
  } finally {
    closeToast();
    isAnalyzing.value = false;
  }
};

const restart = () => {
  initQuestions();
};
</script>

<template>
  <div class="test-container">
    <!-- 答题区域 -->
    <div v-if="!showResult && questions.length > 0" class="question-area">
      <div class="progress-bar">
        <div class="progress" :style="{ width: ((currentStep + 1) / questions.length) * 100 + '%' }"></div>
      </div>
      
      <div class="question-card">
        <div class="q-index">Q{{ currentStep + 1 }} / {{ questions.length }}</div>
        <h2 class="q-title">{{ questions[currentStep].title }}</h2>
        
        <div class="options-list">
          <div 
            v-for="(opt, idx) in questions[currentStep].options" 
            :key="idx"
            class="option-item"
            :class="{ selected: answers[questions[currentStep].id] === opt }"
            @click="selectOption(opt)"
          >
            <span class="opt-idx">{{ ['A', 'B', 'C', 'D'][idx] }}</span>
            <span class="opt-text">{{ opt }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 结果区域 -->
    <div v-else class="result-area">
      <div class="report-card">
        <div class="report-header">
            <div class="avatar">👩‍⚕️</div>
            <div class="title">分析报告</div>
        </div>
        <div class="report-content">
            <!-- 使用 markdown-it 渲染 -->
            <div class="markdown-body" v-html="renderedReport"></div>
        </div>
        <van-button type="primary" block round @click="restart" class="restart-btn">再测一次</van-button>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.test-container {
  min-height: 100vh;
  background: #f7f8fa;
  display: flex;
  flex-direction: column;
  position: relative;
  z-index: 1;

  .question-area {
    padding: 20px;
    flex: 1;
    display: flex;
    flex-direction: column;

    .progress-bar {
      height: 6px;
      background: #e0e0e0;
      border-radius: 3px;
      margin-bottom: 30px;
      overflow: hidden;
      
      .progress {
        height: 100%;
        background: #ff9a9e;
        transition: width 0.3s ease;
      }
    }

    .question-card {
      background: white;
      border-radius: 20px;
      padding: 30px 20px;
      box-shadow: 0 4px 12px rgba(0,0,0,0.05);
      flex: 1;

      .q-index {
        font-size: 14px;
        color: #999;
        margin-bottom: 10px;
        font-weight: bold;
      }

      .q-title {
        font-size: 20px;
        color: #333;
        margin-bottom: 30px;
        line-height: 1.4;
      }

      .options-list {
        display: flex;
        flex-direction: column;
        gap: 15px;

        .option-item {
          padding: 15px 20px;
          background: #f5f5f5;
          border-radius: 12px;
          display: flex;
          align-items: center;
          gap: 15px;
          cursor: pointer;
          transition: all 0.2s;
          border: 2px solid transparent;

          .opt-idx {
            width: 24px;
            height: 24px;
            background: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 12px;
            color: #666;
            font-weight: bold;
          }

          .opt-text {
            font-size: 16px;
            color: #333;
          }

          &.selected, &:active {
            background: #fff0f0;
            border-color: #ff9a9e;
            
            .opt-idx {
              background: #ff9a9e;
              color: white;
            }
            .opt-text {
              color: #ff9a9e;
              font-weight: bold;
            }
          }
        }
      }
    }
  }

  .result-area {
    padding: 20px;
    
    .report-card {
        background: white;
        border-radius: 20px;
        padding: 20px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.05);

        .report-header {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 20px;
            border-bottom: 1px solid #eee;
            padding-bottom: 15px;

            .avatar {
                font-size: 30px;
                background: #e6f7ff;
                width: 50px;
                height: 50px;
                border-radius: 50%;
                display: flex;
                align-items: center;
                justify-content: center;
            }

            .title {
                font-size: 18px;
                font-weight: bold;
                color: #333;
            }
        }

        .report-content {
            font-size: 15px;
            color: #444;
            line-height: 1.8;
            margin-bottom: 30px;

            .markdown-body {
                :deep(h1), :deep(h2), :deep(h3) {
                    font-weight: bold;
                    margin-top: 20px;
                    margin-bottom: 12px;
                    color: #333;
                    line-height: 1.4;
                }
                :deep(h3) {
                    font-size: 16px;
                    border-left: 4px solid #ff9a9e;
                    padding-left: 10px;
                    background: linear-gradient(to right, #fff0f0, transparent);
                    padding-top: 5px;
                    padding-bottom: 5px;
                    border-radius: 0 4px 4px 0;
                }
                :deep(p) {
                    margin-bottom: 12px;
                    color: #555;
                    text-align: justify;
                }
                :deep(.list-item) {
                    padding-left: 10px;
                    margin-bottom: 8px;
                    color: #555;
                }
                :deep(strong) {
                    color: #ff9a9e;
                    font-weight: bold;
                    margin: 0 2px;
                }
            }
        }

        .restart-btn {
            background: linear-gradient(to right, #ff9a9e, #fad0c4);
            border: none;
        }
    }
  }
}
</style>
