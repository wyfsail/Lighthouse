<script setup>
import {ref, reactive, onMounted} from "vue"
import {Message, Textarea} from "@arco-design/web-vue";
import {addPageApi, pageTypeListAPI} from "@/api/appPages.js";
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {Button} from "vant";

const show = ref(false)
const columns =ref([])

const page=ref({
  title:"",
  content:"",
  type:"",
  topic:""
})

const onConfirm = ({selectedOptions}) => {
  show.value = false;
  page.value.type= selectedOptions[0].text;
};

const handleAddPage = () => {
  if(page.value.title===""){
    Message.warning("标题为空")
    return
  }
  if(page.value.content===""){
    Message.warning("内容为空")
    return
  }
  if(page.value.type===""){
    Message.warning("分类为空")
    return
  }
  addPageApi(page.value).then(res => {
    if(res.code === 200) {
      Message.success(res.msg)
      page.value={
        title:"",
        content:"",
        type:"",
        topic:""
      }
    }else{
      Message.error(res.msg)
    }
  })
}
onMounted(()=>{
  pageTypeListAPI().then(res=>{
    columns.value=res.data
    let data=[]
    for(let i=0;i<res.data.length;i++){
      data[i]={
        text:res.data[i].name,
        value:res.data[i].value
      }
    }
    columns.value=data
  })
})
</script>

<template>
  <BackStatusBar class="status-bar"></BackStatusBar>
  <section id="editor">
    <div class="editor-container">
      <div class="input-container">
        <input class="title-input" v-model="page.title" placeholder="请输入标题">
        <Textarea class="content-input arco-textarea-focus" v-model="page.content" :auto-size="{minRows:5,maxRows:15}" placeholder="请输入内容"
                  :max-length="500" show-word-limit></Textarea>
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
          <span class="label">话题</span><input class="topic-input" placeholder="#" v-model="page.topic"/>
        </div>
      </div>
    </div>
    <div class="save-button">
      <Button type="primary" class="button" size="small" @click="handleAddPage">发布</Button>
    </div>
  </section>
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

    .type-input {
      width: 100%;
      border: none;
      margin-bottom: 10px;
      height: 30px;
      outline: none;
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
.save-button{
  position: fixed;
  bottom: 20px;
  left: 0;
  width: 100%;
  display: flex;
  justify-content: center;
  .button{
    width: 80%;
    border-radius: 10px;
  }
}
</style>