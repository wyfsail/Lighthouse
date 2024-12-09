<template>
  <div class="survey-container">
    <van-form @submit="handleSubmit">
      <div v-for="question in questions" :key="question.id" class="question-item">
        <h3>{{ question.title }}</h3>
        <template v-if="question.type === 'radio'">
          <van-field name="radio" label="">
            <template #input>
              <van-radio-group v-model="answers[question.id]">
                <van-radio
                    v-for="option in question.options"
                    :key="option.value"
                    :name="option.value"
                >
                  {{ option.label }}
                </van-radio>
              </van-radio-group>
            </template>
          </van-field>
        </template>
        <template v-else-if="question.type === 'checkbox'">
          <van-field name="checkbox" label="">
            <template #input>
              <van-checkbox-group v-model="answers[question.id]">
                <van-checkbox
                    v-for="option in question.options"
                    :key="option.value"
                    :name="option.value"
                >
                  {{ option.label }}
                </van-checkbox>
              </van-checkbox-group>
            </template>
          </van-field>
        </template>
      </div>
      <div class="submit-btn">
        <van-button type="primary" block native-type="submit">提交问卷</van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import {ref, onMounted} from 'vue'
import {questions} from './question'
import {submitSurveyAPI} from '@/api/survey'
import {showToast, showLoadingToast} from 'vant'
import {useRouter} from 'vue-router'

const router = useRouter()
const answers = ref({})

// 初始化答案对象
onMounted(() => {
  try {
    questions.forEach(question => {
      if (question.type === 'checkbox') {
        answers.value[question.id] = []
      } else {
        answers.value[question.id] = ''
      }
    })
  } catch (error) {
    console.error('初始化答案出错:', error)
  }
})

const handleSubmit = async () => {
  try {
    // 显示加载提示
    const toast = showLoadingToast({
      message: '提交中...',
      forbidClick: true,
    })

    // 验证是否所有问题都已回答
    const unanswered = questions.filter(question => {
      const answer = answers.value[question.id]
      return !answer || (Array.isArray(answer) && answer.length === 0)
    })

    if (unanswered.length > 0) {
      toast.close()
      showToast('请回答所有问题')
      return
    }

    // 格式化答案数据
    const formattedAnswers = Object.entries(answers.value).map(([questionId, answer]) => ({
      questionId: parseInt(questionId),
      answers: Array.isArray(answer) ? answer.join(',') : answer,
    }))

    // 调用API提交数据
    submitSurveyAPI(formattedAnswers).then(res => {
      // 关闭加载提示
      toast.close()

      if (res.code === 200) {
        // 显示成功提示
        showToast({
          message: '提交成功',
          type: 'success',
        })

        // 延迟跳转，让用户能看到成功提示
        setTimeout(() => {
          router.push('/m/page/app')
        }, 1500)
      }
    })
  } catch (error) {
    console.error('提交问卷出错:', error)
    showToast({
      message: '提交失败，请重试',
      type: 'fail',
    })
  }
}
</script>

<style scoped>
.survey-container {
  padding: 16px;
}

.question-item {
  margin-bottom: 24px;
}

.question-item h3 {
  margin-bottom: 12px;
  font-size: 16px;
  font-weight: normal;
}

.submit-btn {
  margin-top: 32px;
  padding-bottom: 24px;
}

:deep(.van-radio), :deep(.van-checkbox) {
  margin-bottom: 8px;
}

:deep(.van-field__label) {
  display: none;
}

:deep(.van-field__body) {
  padding: 8px 0;
}
</style>
