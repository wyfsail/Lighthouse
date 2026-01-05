<script setup>
import {ref, reactive, onMounted} from "vue"
import {Message, Textarea} from "@arco-design/web-vue";
import {addPageApi, pageTypeListAPI} from "@/api/appPages.js";
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {Button, Dialog, ActionSheet, showLoadingToast, closeToast} from "vant";
import {generateMultipleTitlesAPI, polishContentAPI, expandContentAPI} from "@/api/ai.js";

const show = ref(false)
const columns = ref([])
const showAiMenu = ref(false)
const aiLoading = ref(false)
const showTitleDialog = ref(false)
const showCompareDialog = ref(false)
const titleOptions = ref([])
const compareData = ref({
  title: '',
  original: '',
  optimized: ''
})

const page = ref({
  title: "",
  content: "",
  type: "",
  topic: ""
})

const aiActions = [
  {
    name: '🎯 生成标题',
    description: '根据内容自动生成吸引人的标题',
    action: 'generateTitle'
  },
  {
    name: '✨ 润色内容',
    description: '让内容更加优美流畅',
    action: 'polishContent'
  },
  {
    name: '📝 扩写内容',
    description: '丰富细节，增加内容深度',
    action: 'expandContent'
  }
]

// AI 功能菜单选择
const onSelectAiAction = (action) => {
  showAiMenu.value = false
  
  switch(action.action) {
    case 'generateTitle':
      handleGenerateTitle()
      break
    case 'polishContent':
      handlePolishContent()
      break
    case 'expandContent':
      handleExpandContent()
      break
  }
}

// 显示 AI 菜单
const handleShowAiMenu = () => {
  if (!page.value.content || page.value.content.trim().length < 10) {
    Message.warning('内容太短，至少需要 10 个字才能使用 AI 功能')
    return
  }
  showAiMenu.value = true
}

// 生成标题
const handleGenerateTitle = async () => {
  if (!page.value.content || page.value.content.trim().length < 10) {
    Message.warning('请先输入内容（至少 10 字）')
    return
  }
  
  aiLoading.value = true
  showLoadingToast({
    message: 'AI 生成标题中...',
    forbidClick: true,
    duration: 0
  })
  
  try {
    const res = await generateMultipleTitlesAPI({ content: page.value.content })
    aiLoading.value = false
    closeToast()
    
    if (res.code === 200) {
      titleOptions.value = res.data.map((title, index) => ({
        text: title,
        value: index
      }))
      showTitleDialog.value = true
    } else {
      Message.error(res.msg || 'AI 生成失败')
    }
  } catch (error) {
    aiLoading.value = false
    closeToast()
    Message.error('AI 生成失败: ' + error.message)
  }
}

// 选择标题
const onSelectTitle = (title) => {
  page.value.title = title.text
  showTitleDialog.value = false
  Message.success('已应用标题')
}

// 润色内容
const handlePolishContent = async () => {
  if (!page.value.content || page.value.content.trim().length < 10) {
    Message.warning('请先输入内容（至少 10 字）')
    return
  }
  
  aiLoading.value = true
  showLoadingToast({
    message: 'AI 润色中...',
    forbidClick: true,
    duration: 0
  })
  
  try {
    const res = await polishContentAPI({ content: page.value.content })
    aiLoading.value = false
    closeToast()
    
    if (res.code === 200) {
      compareData.value = {
        title: '✨ 润色结果',
        original: res.data.original,
        optimized: res.data.polished
      }
      showCompareDialog.value = true
    } else {
      Message.error(res.msg || 'AI 润色失败')
    }
  } catch (error) {
    aiLoading.value = false
    closeToast()
    Message.error('AI 润色失败: ' + error.message)
  }
}

// 扩写内容
const handleExpandContent = async () => {
  if (!page.value.content || page.value.content.trim().length < 10) {
    Message.warning('请先输入内容（至少 10 字）')
    return
  }
  
  aiLoading.value = true
  showLoadingToast({
    message: 'AI 扩写中...',
    forbidClick: true,
    duration: 0
  })
  
  try {
    const res = await expandContentAPI({ content: page.value.content })
    aiLoading.value = false
    closeToast()
    
    if (res.code === 200) {
      compareData.value = {
        title: '📝 扩写结果',
        original: res.data.original,
        optimized: res.data.expanded
      }
      showCompareDialog.value = true
    } else {
      Message.error(res.msg || 'AI 扩写失败')
    }
  } catch (error) {
    aiLoading.value = false
    closeToast()
    Message.error('AI 扩写失败: ' + error.message)
  }
}

// 使用优化后的内容
const handleUseOptimized = () => {
  page.value.content = compareData.value.optimized
  showCompareDialog.value = false
  Message.success('已应用 AI 优化内容')
}

const onConfirm = ({selectedOptions}) => {
  show.value = false;
  page.value.type = selectedOptions[0].text;
};

const handleAddPage = () => {
  if (page.value.title === "") {
    Message.warning("标题为空")
    return
  }
  if (page.value.content === "") {
    Message.warning("内容为空")
    return
  }
  if (page.value.type === "") {
    Message.warning("分类为空")
    return
  }
  for(let i=0;i<columns.value.length;i++){
    if(page.value.type===columns.value[i].text){
      page.value.type = columns.value[i].text
    }
  }
  addPageApi(page.value).then(res => {
    if (res.code === 200) {
      Message.success(res.msg)
      page.value = {
        title: "",
        content: "",
        type: "",
        topic: ""
      }
    } else {
      Message.error(res.msg)
    }
  })
}

onMounted(() => {
  pageTypeListAPI().then(res => {
    columns.value = res.data
    let data = []
    for (let i = 0; i < res.data.length; i++) {
      data[i] = {
        text: res.data[i].name,
        value: res.data[i].value
      }
    }
    columns.value = data
  })
})
</script>

<template>
  <BackStatusBar class="status-bar"></BackStatusBar>
  <section id="editor">
    <div class="editor-container">
      <div class="input-container">
        <input class="title-input" v-model="page.title" placeholder="请输入标题">
        <Textarea 
          class="content-input arco-textarea-focus" 
          v-model="page.content" 
          :auto-size="{minRows:5,maxRows:15}"
          placeholder="请输入内容"
          :max-length="500" 
          show-word-limit
        ></Textarea>
        <van-field
          v-model="page.type"
          is-link
          readonly
          label="分类"
          placeholder="请选择分类"
          @click="show = true"
        />
        <van-popup v-model:show="show" round position="bottom">
          <van-picker
            :columns="columns"
            @cancel="show = false"
            @confirm="onConfirm"
          />
        </van-popup>

        <div class="topic-input-container">
          <span class="label">话题</span>
          <input class="topic-input" placeholder="#" v-model="page.topic"/>
        </div>
      </div>
    </div>

    <!-- AI 助手按钮 -->
    <div class="ai-button-container">
      <Button 
        type="default" 
        class="ai-button" 
        size="small" 
        @click="handleShowAiMenu"
        :loading="aiLoading"
      >
        <span class="ai-icon">✨</span>
        {{ aiLoading ? 'AI 处理中...' : 'AI 助手' }}
      </Button>
    </div>

    <!-- 发布按钮 -->
    <div class="save-button">
      <Button type="primary" class="button" size="small" @click="handleAddPage">发布</Button>
    </div>
  </section>

  <!-- AI 功能菜单 -->
  <van-action-sheet 
    v-model:show="showAiMenu" 
    title="🔥 AI 助手"
    description="选择需要的 AI 功能"
    cancel-text="取消"
  >
    <div class="ai-menu-content">
      <div 
        v-for="action in aiActions" 
        :key="action.action"
        class="ai-menu-item"
        @click="onSelectAiAction(action)"
      >
        <div class="ai-menu-item-content">
          <div class="ai-menu-item-name">{{ action.name }}</div>
          <div class="ai-menu-item-desc">{{ action.description }}</div>
        </div>
        <van-icon name="arrow" />
      </div>
    </div>
  </van-action-sheet>

  <!-- 标题选择对话框 -->
  <van-popup 
    v-model:show="showTitleDialog" 
    round 
    position="bottom"
    :style="{ maxHeight: '70%' }"
  >
    <div class="title-dialog">
      <div class="title-dialog-header">
        <h3>📌 选择标题</h3>
        <p class="title-dialog-desc">从以下 {{ titleOptions.length }} 个标题中选择一个</p>
      </div>
      <div class="title-list">
        <div 
          v-for="(title, index) in titleOptions" 
          :key="index"
          class="title-item"
          @click="onSelectTitle(title)"
        >
          <div class="title-number">{{ index + 1 }}</div>
          <div class="title-text">{{ title.text }}</div>
        </div>
      </div>
      <div class="title-dialog-footer">
        <van-button round block plain type="default" @click="showTitleDialog = false">
          取消
        </van-button>
      </div>
    </div>
  </van-popup>

  <!-- 对比预览对话框 -->
  <van-popup 
    v-model:show="showCompareDialog" 
    round 
    position="center"
    :style="{ width: '90%', maxHeight: '80%' }"
  >
    <div class="compare-dialog">
      <div class="compare-header">
        <h3>{{ compareData.title }}</h3>
      </div>
      <div class="compare-content">
        <div class="compare-section">
          <div class="compare-label">原文：</div>
          <div class="compare-text original">{{ compareData.original }}</div>
        </div>
        <div class="compare-section">
          <div class="compare-label optimized-label">AI 优化后：</div>
          <div class="compare-text optimized">{{ compareData.optimized }}</div>
        </div>
      </div>
      <div class="compare-footer">
        <van-button 
          round 
          plain 
          type="default" 
          @click="showCompareDialog = false"
          style="margin-right: 12px;"
        >
          保持原文
        </van-button>
        <van-button 
          round 
          type="primary" 
          @click="handleUseOptimized"
        >
          使用优化后的
        </van-button>
      </div>
    </div>
  </van-popup>
</template>

<style scoped lang="scss">
.status-bar {
  position: fixed;
  top: 0;
  z-index: 1000;
}

#editor {
  height: calc(100vh - 60px);
  width: 100vw;
  background: var(--color-fill-1);
  padding-top: 10px;
  padding-bottom: 120px;
  overflow-y: auto;
}

.editor-container {
  position: relative;
  padding: 10px;

  .input-container {
    width: calc(100% - 20px);
    min-height: 180px;
    border-radius: 10px;
    background: #ffffff;
    padding: 10px 10px 0 10px;

    .title-input {
      width: 100%;
      border: none;
      margin-bottom: 10px;
      height: 30px;
      outline: none;
      font-size: 16px;
    }

    .content-input {
      width: 100%;
      border: none;
      outline: none;
      padding-bottom: 20px;
      margin-bottom: 10px;

      :deep(.arco-textarea) {
        padding: 0 2px;
      }
    }

    .topic-input-container {
      display: flex;
      justify-content: space-between;
      height: 20px;
      padding: 10px 0;
      align-items: center;

      .topic-input {
        width: 40%;
        border: none;
        height: 30px;
        outline: none;
      }

      .label {
        width: 100px;
        line-height: 30px;
      }
    }
  }

  ::v-deep(.van-cell) {
    padding: 0;
    height: 30px;
  }

  ::v-deep(.van-field__control) {
    text-align: right;
  }
}

// AI 助手按钮
.ai-button-container {
  position: fixed;
  bottom: 80px;
  left: 0;
  width: 100%;
  display: flex;
  justify-content: center;
  z-index: 100;

  .ai-button {
    width: 80%;
    border-radius: 10px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
    border: none;
    font-size: 16px;
    font-weight: 600;
    box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);

    .ai-icon {
      margin-right: 4px;
      font-size: 18px;
    }

    &:active {
      opacity: 0.8;
    }
  }
}

// 发布按钮
.save-button {
  position: fixed;
  bottom: 20px;
  left: 0;
  width: 100%;
  display: flex;
  justify-content: center;
  z-index: 100;

  .button {
    width: 80%;
    border-radius: 10px;
  }
}

// AI 菜单样式
.ai-menu-content {
  padding: 12px 0;

  .ai-menu-item {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px 16px;
    cursor: pointer;
    transition: background-color 0.2s;

    &:active {
      background-color: #f7f8fa;
    }

    .ai-menu-item-content {
      flex: 1;

      .ai-menu-item-name {
        font-size: 16px;
        font-weight: 600;
        color: #323233;
        margin-bottom: 4px;
      }

      .ai-menu-item-desc {
        font-size: 12px;
        color: #969799;
      }
    }
  }
}

// 标题选择对话框
.title-dialog {
  padding: 20px;

  .title-dialog-header {
    text-align: center;
    margin-bottom: 20px;

    h3 {
      font-size: 20px;
      margin: 0 0 8px 0;
    }

    .title-dialog-desc {
      font-size: 14px;
      color: #969799;
      margin: 0;
    }
  }

  .title-list {
    max-height: 400px;
    overflow-y: auto;

    .title-item {
      display: flex;
      align-items: center;
      padding: 16px;
      margin-bottom: 8px;
      background: #f7f8fa;
      border-radius: 8px;
      cursor: pointer;
      transition: all 0.2s;

      &:active {
        background: #ebedf0;
        transform: scale(0.98);
      }

      .title-number {
        width: 32px;
        height: 32px;
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        font-weight: 600;
        margin-right: 12px;
        flex-shrink: 0;
      }

      .title-text {
        flex: 1;
        font-size: 15px;
        color: #323233;
        line-height: 1.5;
      }
    }
  }

  .title-dialog-footer {
    margin-top: 20px;
  }
}

// 对比对话框
.compare-dialog {
  padding: 20px;

  .compare-header {
    text-align: center;
    margin-bottom: 20px;

    h3 {
      font-size: 20px;
      margin: 0;
    }
  }

  .compare-content {
    max-height: 400px;
    overflow-y: auto;

    .compare-section {
      margin-bottom: 20px;

      .compare-label {
        font-size: 14px;
        font-weight: 600;
        color: #646566;
        margin-bottom: 8px;

        &.optimized-label {
          color: #764ba2;
        }
      }

      .compare-text {
        padding: 12px;
        border-radius: 8px;
        font-size: 14px;
        line-height: 1.8;
        white-space: pre-wrap;
        word-break: break-all;

        &.original {
          background: #f7f8fa;
          color: #323233;
        }

        &.optimized {
          background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
          border: 1px solid rgba(118, 75, 162, 0.3);
          color: #323233;
        }
      }
    }
  }

  .compare-footer {
    display: flex;
    justify-content: flex-end;
    margin-top: 20px;
  }
}
</style>
