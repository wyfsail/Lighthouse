<script setup>
import {Back, Right, Top, HomeFilled, Refresh, ArrowDown} from "@element-plus/icons-vue";
import {onMounted, reactive, ref, useTemplateRef} from "vue";
import {
  createDirectoryApi,
  createFileApi,
  deleteFilesOrDirectoriesApi,
  fileListApi
} from "@/api/file.js";
import {formatDate} from "@/utils/date";
import Icon from "@/components/Icon.vue"
import {useDataStore} from "@/store/index.js";
import EditorView from "@/components/Editor.vue";
import {ElMessage} from "element-plus";
import {downloadFileApi} from "@/api/download.js"

/**
 * 状态管理
 */
const store = useDataStore()
/**
 * 加载Model
 */
const load = ref(false)
/**
 * 文件列表
 */
const tableData = ref()
/**
 * TableRef
 */
const tableRef=useTemplateRef("tableRef")
/**
 * 多选选中数据
 */
const tableSelect=ref([])
/**
 * 删除弹窗
 */
const deleteShow=ref(false)
/**
 * 选择数据改变钩子
 */
const handleSelectionChange = (data) => {
  tableSelect.value=data
}
/**
 * 选择数据
 */
const selectable = (data) => {
  return true
}
/**
 * 编辑弹窗显示
 */
const editorShow = ref(false)
/**
 * 新建文件夹弹窗显示
 */
const createDirectoryShow = ref(false)
/**
 * 新建文件夹表单Ref
 */
const createDirectoryFromRef = useTemplateRef("createDirectory")
/**
 * 新建文件夹表单Model
 */
const createDirectoryValue = reactive({
  fileName: ""
})
/**
 * 自定义校验
 */
const checkDirectoryName = (_rule, name, callback) => {
  // 检查是否为空字符串
  if (name === '') {
    callback(new Error('请输入文件夹名'))
  }
  // 检查是否包含非法字符
  const illegalChars = /[\\/:*?"<>|]/;
  if (illegalChars.test(name)) {
    callback(new Error('包含非法字符'))
  }
  // 检查是否为Windows系统保留的关键字
  const reservedWords = [
    '.', '..', '/', 'dev', 'proc', 'sys', 'tmp', 'var', 'etc', 'home', 'root',
    'boot', 'usr', 'bin', 'sbin', 'lib', 'mnt', 'media', 'opt', 'srv'
  ];
  if (reservedWords.includes(name)) {
    callback(new Error('不能为系统保留的关键字'))
  }
  callback();
}
/**
 * 新建文件夹表单校验规则
 */
const createDirectoryRules = reactive({
  fileName: [{trigger: "blur", validator: checkDirectoryName}],
})
/**
 * 提交新建文件夹
 */
const createDirectorySubmit = (data) => {
  if (!data) return
  data.validate((valid) => {
    if (valid) {
      createDirectoryApi(store.getCurrentAddress + createDirectoryValue.fileName).then(res => {
        if (res.code === 200) {
          ElMessage.success(res.msg)
          createDirectoryShow.value = false
          getData()
          createDirectoryValue.fileName = ""
        } else {
          ElMessage.error(res.msg)
        }
      })
    } else {
      ElMessage.error("提交失败")
    }
  })
}
/**
 * 新建文件弹窗
 */
const createFileShow = ref(false)
/**
 * 新建文件表单Ref
 */
const createFileFromRef = useTemplateRef("createFile")
/**
 * 新建文件表单
 */
const createFileValue = reactive({
  fileName: ""
})
/**
 * 自定义校验
 */
const checkFileName = (_rule, name, callback) => {
  // 检查是否为空字符串
  if (name === '') {
    callback(new Error('请输入文件名'))
  }
  // 检查是否包含非法字符
  const illegalChars = /[\\/:*?"<>|]/;
  if (illegalChars.test(name)) {
    callback(new Error('包含非法字符'))
  }
  // 检查是否为系统保留的关键字
  const reservedWords = [
    '.', '..', '/', 'dev', 'proc', 'sys', 'tmp', 'var', 'etc', 'home', 'root',
    'boot', 'usr', 'bin', 'sbin', 'lib', 'mnt', 'media', 'opt', 'srv'
  ];
  if (reservedWords.includes(name)) {
    callback(new Error('不能为系统保留的关键字'))
  }
  callback();
}
/**
 * 文件命名校验规则
 */
const createFileRules = reactive({
  fileName: [{trigger: "blur", validator: checkFileName}],
})
/**
 * 提交新建文件
 */
const createFileSubmit = (data) => {
  if (!data) return
  data.validate((valid) => {
    if (valid) {
      createFileApi(store.getCurrentAddress + createFileValue.fileName).then(res => {
        if (res.code === 200) {
          ElMessage.success(res.msg)
          createFileShow.value = false
          getData()
          createDirectoryValue.fileName = ""
        } else {
          ElMessage.error(res.msg)
        }
      })
    } else {
      ElMessage.error("提交失败")
    }
  })
}
/**
 * 刷新
 */
const handleRefresh = () => {
  getData()
}
/**
 * 回到首页
 */
const handleToHome = () => {
  store.resetAddressList()
  getData()
}
/**
 * 下载文件
 */
const handleDownLoad = (data) => {
  store.setProcessShow(true)
  downloadFileApi(data.filePath,store).then(()=>{
    store.setProcessShow(false)
    store.updateDownLoadProcess(0);
    store.setNetSpeedMock("0 b/s");
  })
}
/**
 * 返回上一级
 */
const handleBack = () => {
  store.removeAddressList()
  getData()
}
/**
 * 前往文件夹
 * @param path
 * @param data
 */
const handleToDirectory = (path, data) => {
  store.spliceAddressList(data)
  getData()
}
/**
 * 点击文件列表
 * @param data
 */
const fileClick = (data) => {
  if (data.fileType === "Directory") {
    store.putAddressList(data.fileName)
    getData()
  } else if (getFileExtension(data.fileName) === "txt") {
    editorShow.value = true
  }
}
/**
 * 打开按钮
 */
const handleOpen = (data) => {
  if (data.fileType === "Directory") {
    store.putAddressList(data.fileName)
    getData()
  } else if (getFileExtension(data.fileName) === "txt") {
    editorShow.value = true
  }
}
/**
 * 获取data
 */
const getData = () => {
  load.value = true
  fileListApi(store.getCurrentAddress).then((res) => {
    tableData.value = res.data
  }).catch((err) => {
  })
      .then(() => {
        load.value = false
      })
}
/**
 * 获取文件的扩展名
 * @param filename - 文件名
 * @returns {string} - 文件的扩展名，如果没有扩展名则返回空字符串
 */
const getFileExtension = (filename) => {
  if (typeof filename !== 'string') {
    return '';
  }
  const parts = filename.split('.');
  if (parts.length <= 1) {
    return '';
  }
  return parts[parts.length - 1].toLowerCase();
};
/**
 * 确认删除
 */
const handleDelete=(more)=>{
  let arr=[]
  if(more){
    for (let i = 0; i < tableSelect.value.length; i++) {
      arr.push(tableSelect.value[i].filePath);
    }
  }else{

  }
  deleteFilesOrDirectoriesApi(arr,true).then(res=>{
    if(res.code === 200){
      ElMessage.success(res.msg)
      deleteShow.value=false
      getData()
    }else{
      ElMessage.error(res.msg)
    }
  })
}
/**
 * 关闭删除窗口
 */
const deleteFileClose=()=>{
  deleteShow.value = false
}
onMounted(() => {
  getData()
})
</script>

<template>
  <div class="container">
    <!--顶部菜单-->
    <div class="navbar">
      <div class="address">
        <el-button class="item">
          <el-icon name="top">
            <Back></Back>
          </el-icon>
        </el-button>
        <el-button class="item">
          <el-icon name="top">
            <Right></Right>
          </el-icon>
        </el-button>
        <el-button :disabled="store.getCurrentAddress==='/'" @click="handleBack" class="item">
          <el-icon name="top">
            <Top></Top>
          </el-icon>
        </el-button>
        <el-button class="item">
          <el-icon @click="handleRefresh" name="top">
            <Refresh></Refresh>
          </el-icon>
        </el-button>
      </div>
      <!--文件导航-->
      <el-breadcrumb separator=">" class="menu">
        <el-breadcrumb-item class="address-item" v-for="(item,index) in store.addressList" :key="index">
          <el-Icon @click="handleToHome" v-if="item==='/'" :size="20">
            <HomeFilled></HomeFilled>
          </el-Icon>
          <span @click="handleToDirectory(item,index)" v-else>{{ item }}</span>
        </el-breadcrumb-item>
      </el-breadcrumb>
      <!--网络信息-->
      <div class="process" v-if="store.processShow">
        <el-progress :text-inside="true" :stroke-width="15" :width="200" :percentage="store.downLoadProcess"></el-progress>
        <span>当前网速: {{store.netSpeedMock}}</span>
      </div>
    </div>
    <div class="option">
      <div class="left">
        <el-dropdown placement="bottom-start">
          <el-button type="primary"><span class="label">新建</span>
            <el-icon>
              <el-icon>
                <ArrowDown/>
              </el-icon>
            </el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="createDirectoryShow=true">
                <Icon class="file-icon" name="floder"/>
                <span class="label">文件夹</span>
              </el-dropdown-item>
              <el-dropdown-item @click="createFileShow=true">
                <Icon class="file-icon" name="txt"/>
                <span class="label">文件</span>
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
      <div class="center">
        <div class="option-container">
          <el-button style="border-radius:5px 0 0 5px;">上传</el-button>
          <el-button>复制</el-button>
          <el-button>移动</el-button>
          <el-button>压缩</el-button>
          <el-button>权限</el-button>
          <el-button style="border-radius: 0 5px 5px 0;" @click="deleteShow=true" :disabled="tableSelect.length<1">删除</el-button>
        </div>
      </div>
      <div class="right"></div>
    </div>
    <!--文件列表-->
    <div class="content">
      <el-card style="max-width: 100%">
        <template #header>
          TECGUI 网盘
        </template>
        <el-table
            ref="tableRef"
            :data="tableData"
            style="width: 100%"
            v-loading="load"
            @selection-change="handleSelectionChange"
        >
          <template #empty>
            <span>文件夹为空</span>
          </template>
          <el-table-column type="selection" :selectable="selectable" width="55"/>
          <el-table-column align="left" property="fileName" sortable label="名称" width="400">
            <template #default="scope">
              <div class="file-item" @click="fileClick(scope.row)">
                <Icon class="file-icon" name="floder" v-if="scope.row.fileType==='Directory'"></Icon>
                <Icon class="file-icon" name="txt" v-else-if="getFileExtension(scope.row.fileName)==='txt'"></Icon>
                <Icon class="file-icon" name="image"
                      v-else-if="getFileExtension(scope.row.fileName)==='png'||getFileExtension(scope.row.fileName)==='jpg'"></Icon>
                <Icon class="file-icon" name="video" v-else-if="getFileExtension(scope.row.fileName)==='video'"></Icon>
                <Icon class="file-icon" name="zip"
                      v-else-if="getFileExtension(scope.row.fileName)==='zip'||getFileExtension(scope.row.fileName)==='tar'||getFileExtension(scope.row.fileName)==='gz'||getFileExtension(scope.row.fileName)==='7z'"></Icon>
                <Icon class="file-icon" name="unknown" v-else></Icon>
                <span>{{ scope.row.fileName }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column align="center" property="fileSize" sortable label="大小"/>
          <el-table-column align="center" property="updateTime" sortable label="修改日期">
            <template #default="scope">
              {{ formatDate(scope.row.updateTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作">
            <template #default="scope">
              <el-button type="primary" link @click="handleOpen(scope.row)">打开</el-button>
              <el-button type="primary" link :disabled="scope.row.fileType==='Directory'"
                         @click="handleDownLoad(scope.row)">下载
              </el-button>
              <el-button type="primary" link>更多</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
  </div>
  <!--编辑器-->
  <el-dialog id="editor" v-model="editorShow" width="300">
    <EditorView></EditorView>
  </el-dialog>
  <!--创建文件夹-->
  <el-dialog id="create-directory" v-model="createDirectoryShow" width="500" destroy-on-close>
    <el-form class="form" ref="createDirectory"
             :model="createDirectoryValue"
             :rules="createDirectoryRules"
             label-width="100">
      <el-form-item label="文件夹名" prop="fileName">
        <el-input v-model="createDirectoryValue.fileName" placeholder="请输入文件夹名称"></el-input>
      </el-form-item>
      <el-form-item>
        <el-checkbox>设置权限</el-checkbox>
      </el-form-item>
    </el-form>
    <template #header>
      新建文件夹
    </template>
    <template #footer>
      <el-button @click="createDirectoryShow=false">取消</el-button>
      <el-button type="primary" @click="createDirectorySubmit(createDirectoryFromRef)">提交</el-button>
    </template>
  </el-dialog>
  <!--创建文件-->
  <el-dialog id="create-file" v-model="createFileShow" width="500" destroy-on-close>
    <el-form class="form" ref="createFile"
             :model="createFileValue"
             :rules="createFileRules"
             label-width="100">
      <el-form-item label="文件名" prop="fileName">
        <el-input v-model="createFileValue.fileName" placeholder="请输入文件名"></el-input>
      </el-form-item>
      <el-form-item>
        <el-checkbox>设置权限</el-checkbox>
      </el-form-item>
    </el-form>
    <template #header>
      新建文件
    </template>
    <template #footer>
      <el-button @click="createFileShow=false">取消</el-button>
      <el-button type="primary" @click="createFileSubmit(createFileFromRef)">提交</el-button>
    </template>
  </el-dialog>
  <!--删除文件弹窗-->
  <el-dialog id="delete-file" @close="deleteFileClose" v-model="deleteShow" width="400">
    <template #header>
      删除文件
    </template>
    <template #default>
      <p>确认删除这些文件吗?</p>
      <div class="file-item" v-for="(item,index) in tableSelect" :key="index">
        <Icon class="file-icon" name="floder" v-if="item.fileType==='Directory'"></Icon>
        <Icon class="file-icon" name="txt" v-else-if="getFileExtension(item.fileName)==='txt'"></Icon>
        <Icon class="file-icon" name="image"
              v-else-if="getFileExtension(item.fileName)==='png'||getFileExtension(item.fileName)==='jpg'"></Icon>
        <Icon class="file-icon" name="video" v-else-if="getFileExtension(item.fileName)==='video'"></Icon>
        <Icon class="file-icon" name="zip"
              v-else-if="getFileExtension(item.fileName)==='zip'||getFileExtension(item.fileName)==='tar'||getFileExtension(item.fileName)==='gz'||getFileExtension(item.fileName)==='7z'"></Icon>
        <Icon class="file-icon" name="unknown" v-else></Icon>
        <span>{{ item.fileName }}</span>
      </div>
    </template>
    <template #footer>
      <el-button @click="deleteFileClose">取消</el-button>
      <el-button type="danger" @click="handleDelete(true)">确定</el-button>
    </template>
  </el-dialog>
</template>

<style scoped lang="scss">
.container {
  width: calc(100% - 20px);
  min-height: calc(100vh - 20px);
  background-color: #f4f4f4;
  padding: 10px;

  .navbar {
    display: flex;
    align-items: center;

    .address {
      display: flex;
      margin-right: 1rem;

      .item {
        width: 32px;
        border-radius: 50%;
        padding: 8px;
      }
    }

    .process{
      width: 400px;
      height: 30px;
      padding: 5px 20px;
      margin: 0 20px;
      text-align: center;
      border: var(--el-border);
      --tw-shadow: 0 4px 6px -1px rgb(0 0 0 / .1), 0 2px 4px -2px rgb(0 0 0 / .1);
      --tw-shadow-colored: 0 4px 6px -1px var(--tw-shadow-color), 0 2px 4px -2px var(--tw-shadow-color);
      box-shadow: var(--tw-ring-offset-shadow, 0 0 #0000), var(--tw-ring-shadow, 0 0 #0000), var(--tw-shadow);
      span{
        font-size: 12px;
        line-height: 14px;
      }
    }
    .menu {
      display: flex;
      align-items: center;
      justify-content: start;
      width: 100%;
      padding: 10px 10px 10px 8px;
      height: 20px;
      border: var(--el-border);
      --tw-shadow: 0 4px 6px -1px rgb(0 0 0 / .1), 0 2px 4px -2px rgb(0 0 0 / .1);
      --tw-shadow-colored: 0 4px 6px -1px var(--tw-shadow-color), 0 2px 4px -2px var(--tw-shadow-color);
      box-shadow: var(--tw-ring-offset-shadow, 0 0 #0000), var(--tw-ring-shadow, 0 0 #0000), var(--tw-shadow);

      :deep(.el-breadcrumb__inner) {
        border-bottom: 2px solid #f4f4f4;

        span {
          line-height: 20px;
        }

        &:hover {
          cursor: pointer;
          color: var(--el-color-primary);
          border-bottom: 2px solid var(--el-color-primary);
        }
      }
    }
  }

  .option {
    margin: 20px 0;
    display: flex;

    .left {
      .label {
        margin: 0 5px;
      }
    }
    .center{
      margin: 0 30px;
      .option-container{
        :deep(.el-button){
          margin: 0;
          border-radius: 0;
          &:hover{
            border:1px solid var(--el-color-primary);
          }
        }
      }
    }
  }

  .content {
    margin: 20px 0;
  }
}

:deep(.el-dropdown-menu__item) {
  .label {
    margin: 0 5px;
  }
}

#create-directory {
  .form {
    margin: 20px 20px;
  }
}
#delete-file{
  .file-item{
    margin: 10px 0;
  }
}
/*文件名称列表*/
.file-item {
  display: flex;
  justify-content: start;
  align-items: center;
  color: #005eeb;

  &:hover {
    cursor: pointer;
  }
}

.file-icon {
  margin-right: 5px;
}
</style>