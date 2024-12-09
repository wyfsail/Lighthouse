<script setup>
import {ArrowDown, Back, HomeFilled, Refresh, Right, Top} from "@element-plus/icons-vue";
import {onMounted, reactive, ref, useTemplateRef} from "vue";
import {
  checkMoveFilesOrDirectoriesApi,
  copyFilesOrDirectoriesApi,
  createDirectoryApi,
  createFileApi,
  deleteFilesOrDirectoriesApi,
  fileListApi,
  moveFilesOrDirectoriesApi,
  uploadFileApi
} from "@/api/file.js";
import {formatDate} from "@/utils/date"
import Icon from "@/components/Icon.vue"
import {useDataStore} from "@/store/index.js"
import EditorView from "@/components/Editor.vue"
import {ElMessage} from "element-plus"
import {downloadFileApi} from "@/api/download.js"
import {bytesToMB, extractFileName} from "@/utils/file.js"
import {loginCheckApi} from "@/api/user.js";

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
const tableRef = useTemplateRef("tableRef")
/**
 * 多选选中数据
 */
const tableSelect = ref([])
/**
 * 上传文件列表
 */
const fileList = ref([]);
/**
 * 文件上传Ref
 */
const upload = ref(null);
/**
 * 单文件选择
 */
const fileInput = ref(null);
/**
 * 多选选中数据
 */
const uploadFileShow = ref(false)
/**
 * 删除弹窗
 */
const deleteShow = ref(false)
/**
 * 选择数据改变钩子
 */
const handleSelectionChange = (data) => {
  tableSelect.value = data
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
 * 移动文件弹窗显示
 */
const moveFileShow = ref(false)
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
  downloadFileApi(data.filePath, store).then(() => {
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
const handleDelete = (more) => {
  let arr = []
  if (more) {
    for (let i = 0; i < tableSelect.value.length; i++) {
      arr.push(tableSelect.value[i].filePath);
    }
  } else {

  }
  deleteFilesOrDirectoriesApi(arr, true).then(res => {
    if (res.code === 200) {
      ElMessage.success(res.msg)
      deleteShow.value = false
      getData()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
/**
 * 关闭删除窗口
 */
const deleteFileClose = () => {
  deleteShow.value = false
}
/**
 * 粘贴操作
 */
const handleParse = () => {
  let src = store.copyOrMoveData.list
  let dist = []
  for (let i = 0; i < src.length; i++) {
    dist[i] = store.getCurrentAddress
    // if(endsWithDotExtension(src[i])){
    dist[i] += extractFileName(src[i])
    // }
  }
  if (store.copyOrMoveData.type === "move") {
    checkMoveFilesOrDirectoriesApi(src, dist).then(res => {
      if (res.code === 200) {
        ElMessage.success(res.msg)
        getData()
      } else if (res.code === 403) {
        exitData.value = res.data
        moveFileShow.value = true
      } else {
        ElMessage.error(res.msg)
      }
    })
  } else if (store.copyOrMoveData.type === "copy") {
    copyFilesOrDirectoriesApi(src, dist).then(res => {
      if (res.code === 200) {
        ElMessage.success(res.msg)
        store.setCopyOrMoveData("", [])
        getData()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }
}
/**
 * 移动或复制
 */
const handleMoveOrCopy = (type, more) => {
  if (more) {
    let data = []
    for (let i = 0; i < tableSelect.value.length; i++) {
      data.push(tableSelect.value[i].filePath)
    }
    store.setCopyOrMoveData(type, data)
  } else {
    store.setCopyOrMoveData("type", tableSelect.value)
  }
}
/**
 * 取消复制或粘贴
 */
const handleCopyOrMoveCancel = () => {
  store.setCopyOrMoveData("", [])
}
/**
 * 移动文件弹窗操作
 */
const handleMoveFileOption = (type) => {
  let src = store.copyOrMoveData.list
  let dist = []
  let opt = []
  for (let i = 0; i < src.length; i++) {
    dist[i] = store.getCurrentAddress
    // if(endsWithDotExtension(src[i])){
    dist[i] += extractFileName(src[i])
    // }
    opt.push(type)
  }
  moveFilesOrDirectoriesApi(src, dist, opt).then(res => {
    if (res.code === 200) {
      ElMessage.success(res.msg)
      store.setCopyOrMoveData("", [])
      getData()
    } else {
      ElMessage.error(res.msg)
    }
  })
      .catch()
      .then(() => {
        moveFileShow.value = false
      })
}
/**
 * 移动文件弹窗关闭
 */
const handleMoveFileClose = () => {
  moveFileShow.value = false
  store.setCopyOrMoveData("", [])
}
/**
 * 选择单个文件
 */
const selectFile = () => {
  fileInput.value.click();
};
/**
 * 选择文件夹
 */
const selectFolder = () => {
  upload.value.clearFiles();
  const input = document.createElement('input');
  input.type = 'file';
  input.webkitdirectory = true;
  input.multiple = true;
  input.onchange = (e) => {
    const files = e.target.files;
    const newFiles = Array.from(files).map(file => ({
      name: file.name,
      path: file.webkitRelativePath,
      size: file.size,
      file: file
    }));
    fileList.value = [...fileList.value, ...newFiles];
  };
  input.click();
};
/**
 * 上传文件变化
 */
const handleChange = (file, list) => {
  fileList.value = list.map(f => ({
    name: f.name,
    path: f.raw.webkitRelativePath || f.name,
    size: f.size,
    file: f.raw
  }));
};
/**
 * 关闭上传弹窗
 */
const handleUploadFileClose = () => {
  uploadFileShow.value = false
  fileList.value = []
  getData()
}
/**
 * 清空文件
 */
const handleClearFile = () => {
  fileList.value = []
}
/**
 * 上传单个文件变化
 */
const handleFileChange = (event) => {
  const files = event.target.files;
  const newFiles = Array.from(files).map(file => ({
    name: file.name,
    path: file.name,
    size: file.size,
    file: file
  }));
  fileList.value = [...fileList.value, ...newFiles];
};
/**
 * 提交文件上传
 */
const submitUpload = () => {
  if (fileList.value.length === 0) {
    ElMessage.warning('请选择文件或文件夹');
    return;
  }
  let data = []
  fileList.value.forEach(file => {
    uploadFileApi(file.file, store.getCurrentAddress)
        .then(res => {
          data.push(res)
          ElMessage.success("上传成功")
        })
        .catch(error => {
          ElMessage.error('文件上传失败: ' + error.message);
        });
  });
};
onMounted(() => {
  loginCheckApi().then((res) => {
    if (res) {
      getData()
    }
  })
})
</script>

<template>
  <div class="container">
    <!--顶部菜单-->
    <div class="navbar">
      <div class="address">
        <el-tooltip
            content="后退"
            placement="bottom"
        >
          <el-button class="item">
            <el-icon name="top">
              <Back></Back>
            </el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip
            content="前进"
            placement="bottom"
        >
          <el-button class="item">
            <el-icon name="top">
              <Right></Right>
            </el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip
            content="上一级"
            placement="bottom"
        >
          <el-button :disabled="store.getCurrentAddress==='/'" @click="handleBack" class="item">
            <el-icon name="top">
              <Top></Top>
            </el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip
            effect="dark"
            content="刷新"
            placement="bottom"
        >
          <el-button class="item">
            <el-icon @click="handleRefresh" name="top">
              <Refresh></Refresh>
            </el-icon>
          </el-button>
        </el-tooltip>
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
        <el-progress :text-inside="true" :stroke-width="15" :width="200"
                     :percentage="store.downLoadProcess"></el-progress>
        <span>当前网速: {{ store.netSpeedMock }}</span>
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
        <div class="option-container button-list">
          <el-button style="border-radius:5px 0 0 5px;" @click="uploadFileShow=true">上传</el-button>
          <el-button :disabled="tableSelect.length<1" @click="handleMoveOrCopy('copy',true)">复制</el-button>
          <el-button :disabled="tableSelect.length<1" @click="handleMoveOrCopy('move',true)">移动</el-button>
          <el-button>压缩</el-button>
          <el-button>权限</el-button>
          <el-button style="border-radius: 0 5px 5px 0;" @click="deleteShow=true" :disabled="tableSelect.length<1">
            删除
          </el-button>
        </div>
      </div>
      <div class="parse-cancel button-list">
        <el-button v-if="store.copyOrMoveData.list.length>0" @click="handleParse">粘贴</el-button>
        <el-button v-if="store.copyOrMoveData.list.length>0" @click="handleCopyOrMoveCancel">取消</el-button>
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
          <el-table-column align="left" property="fileName" sortable label="名称" min-width="400">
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
          <el-table-column align="center" property="fileSize" sortable label="大小" width="100px"/>
          <el-table-column align="center" property="updateTime" sortable label="修改日期" width="200px">
            <template #default="scope">
              {{ formatDate(scope.row.updateTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="150" align="center">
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
  <el-dialog id="delete-file" @close="deleteFileClose" v-model="deleteShow" destroy-on-close width="400">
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
  <!--移动文件弹窗-->
  <el-dialog id="move-file" @close="handleMoveFileClose" v-model="moveFileShow" destroy-on-close>
    <template #header>
      覆盖提示
    </template>
    <template #default>
      <div class="move-file-item-list">
        当前路径存在重复文件，请选择如何处理这些重复文件
        <div class="file-item" v-for="(item,index) in exitData" :key="index">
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
      </div>
    </template>
    <template #footer>
      <el-button @click="handleMoveFileOption('cancel')">取消</el-button>
      <el-button @click="handleMoveFileOption('skip')" type="primary">跳过</el-button>
      <el-button @click="handleMoveFileOption('overwrite')" type="danger">覆盖</el-button>
    </template>
  </el-dialog>
  <el-dialog id="file-upload" @close="handleUploadFileClose" v-model="uploadFileShow" destroy-on-close width="640"
             align-center>
    <template #header>
      文件上传
    </template>
    <template #default>
      <div class="upload-btn">
        <el-button type="primary" @click="selectFile">上传文件</el-button>
        <el-button type="primary" @click="selectFolder">上传文件夹</el-button>
      </div>
      <el-upload
          ref="upload"
          :auto-upload="false"
          :on-change="handleChange"
      >
        <template #tip>
          <div class="el-upload__tip">
            文件最大为 128 MB
          </div>
        </template>
      </el-upload>
      <el-table :data="fileList" style="width: 600px" max-height="300">
        <el-table-column prop="path" align="left" label="路径" width="440"></el-table-column>
        <el-table-column prop="size" align="center" label="大小" width="160">
          <template #default="scope">
            {{ bytesToMB(scope.row.size) }}
          </template>
        </el-table-column>
      </el-table>
      <div class="submit-container">
        <el-button @click="handleClearFile" class="submit-btn">清空</el-button>
        <el-button type="primary" @click="submitUpload" class="submit-btn">开始上传</el-button>
      </div>
    </template>
  </el-dialog>
  <!-- 隐藏的文件输入元素 -->
  <input type="file" ref="fileInput" style="display: none;" @change="handleFileChange"/>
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

    .process {
      width: 400px;
      height: 30px;
      padding: 5px 20px;
      margin: 0 20px;
      text-align: center;
      border: var(--el-border);
      --tw-shadow: 0 4px 6px -1px rgb(0 0 0 / .1), 0 2px 4px -2px rgb(0 0 0 / .1);
      --tw-shadow-colored: 0 4px 6px -1px var(--tw-shadow-color), 0 2px 4px -2px var(--tw-shadow-color);
      box-shadow: var(--tw-ring-offset-shadow, 0 0 #0000), var(--tw-ring-shadow, 0 0 #0000), var(--tw-shadow);

      span {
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

    .center {
      margin: 0 30px;

      .option-container {
        :deep(.el-button) {
          margin: 0;
          border-radius: 0;

          &:hover {
            border: 1px solid var(--el-color-primary);
          }
        }
      }
    }

    .parse-cancel {
      :deep(.el-button) {
        margin: 0;
        border-radius: 0;

        &:hover {
          border: 1px solid var(--el-color-primary);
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

/* 按钮列表*/
.button-list {
  :first-child {
    border-radius: 5px 0 0 5px;
  }

  :last-child {
    border-radius: 0 5px 5px 0;
  }
}

#create-directory {
  .form {
    margin: 20px 20px;
  }
}

#delete-file, .move-file-item-list {
  .file-item {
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

.move-file-item-list {
  margin: 20px;
}

#file-upload {
  .upload-btn {
    margin: 20px 0;
  }

  .submit-container {
    display: flex;
    justify-content: right;

    .submit-btn {
      margin: 20px 10px 0 10px;
    }
  }
}
</style>