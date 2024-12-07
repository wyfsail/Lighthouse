<template>
  <div class="survey-container">
    <van-form @submit="onSubmit">
      <!-- 进度条 -->
      <van-progress 
        :percentage="progress" 
        :show-pivot="false"
        color="#1989fa"
      />
      
      <!-- 当前问题 -->
      <div class="question-container">
        <van-field 
          :name="currentQuestion.id"
          :label="`${currentQuestion.id}. ${currentQuestion.title}`"
        >
          <template #input>
            <template v-if="currentQuestion.type === 'radio'">
              <van-radio-group v-model="answers[currentQuestion.id]">
                <van-radio 
                  v-for="option in currentQuestion.options"
                  :key="option.value"
                  :name="option.value"
                >
                  {{ option.label }}
                </van-radio>
              </van-radio-group>
            </template>

            <template v-else-if="currentQuestion.type === 'checkbox'">
              <van-checkbox-group v-model="answers[currentQuestion.id]">
                <van-checkbox
                  v-for="option in currentQuestion.options"
                  :key="option.value"
                  :name="option.value"
                >
                  {{ option.label }}
                </van-checkbox>
              </van-checkbox-group>
            </template>
          </template>
        </van-field>
      </div>

      <!-- 导航按钮 -->
      <div class="button-group">
        <van-button 
          v-if="currentIndex > 0"
          round 
          plain 
          @click="prevQuestion"
        >
          上一题
        </van-button>
        
        <van-button 
          v-if="currentIndex < questions.length - 1"
          round 
          type="primary" 
          @click="nextQuestion"
        >
          下一题
        </van-button>
        
        <van-button 
          v-else
          round 
          type="primary" 
          native-type="submit"
        >
          提交问卷
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import { questions } from './question.js'
import { showToast } from 'vant'

const currentIndex = ref(0)
const answers = reactive({})

const currentQuestion = computed(() => questions[currentIndex.value])
const progress = computed(() => (currentIndex.value / questions.length) * 100)

const nextQuestion = () => {
  if (!answers[currentQuestion.value.id]) {
    showToast('请回答当前问题')
    return
  }
  if (currentIndex.value < questions.length - 1) {
    currentIndex.value++
  }
}

const prevQuestion = () => {
  if (currentIndex.value > 0) {
    currentIndex.value--
  }
}

const onSubmit = (values) => {
  console.log('提交答案:', answers)
  // TODO: 调用API提交答案
}
</script>

<style scoped>
.survey-container {
  padding: 16px;
}

.question-container {
  margin: 20px 0;
}

.button-group {
  display: flex;
  justify-content: space-between;
  margin-top: 20px;
  padding: 0 16px;
}

:deep(.van-field__label) {
  width: 100% !important;
  white-space: normal;
}

:deep(.van-radio-group),
:deep(.van-checkbox-group) {
  margin-top: 8px;
}

:deep(.van-radio),
:deep(.van-checkbox) {
  margin-bottom: 8px;
}
</style>
