<script setup>
import {useSysStore} from "@/store/index.js";
import {PenBallIcon} from "tdesign-icons-vue-next";
import {computed, ref} from "vue";

import jsonData from "@/assets/json/json.json"
import {updateUserInfoApi} from "@/api/auth.js";
import {MessagePlugin} from "tdesign-vue-next";

const mapData = jsonData.data;
const store = useSysStore();
const file = ref([{name: 'demo-image-1.png', url: store.user.avatar}]);
const userinfo = ref({
  username: "",
  nickname: "",
  sex: "",
  age: 0,
  phone: "",
  email: "",
  area: "",
  address: "",
  description: ""
})
const visible = ref(false)
const handleOpen = () => {
  userinfo.value = store.user;
  userinfo.value.area = store.user.area.split(" ").pop();
  visible.value = true
}
const getValue = computed(() => {
  let e = store.user.area
  if (e == null) {
    return "暂未填写"
  } else {
    // e=e.split(" ")
    // e.pop()
    let result = ""
    for (const value in e) {
      result += e[value]
    }
    return result;
  }
})
const handleChange = () => {
  let req = userinfo.value
  let result = ""
  for (const value in userinfo.value.area) {
    result += userinfo.value.area[value] + " "
  }
  req.area = result
  updateUserInfoApi(req).then(res => {
    if (res.code === 200) {
      MessagePlugin.success(res.msg)
      visible.value = false
    } else {
      MessagePlugin.error(res.msg)
    }
  })
}
const handleFail = ({file}) => {
  MessagePlugin.error(`文件 ${file.name} 上传失败`);
};

const handleSuccess = (context, su) => {
  store.setUserAvatar(context.response.data.data.url)
}
</script>

<template>
  <div class="container">
    <div class="content">
      <div class="detail">
        <span class="title">HI,</span>
        <span class="title">{{ store.user.nickname == null ? store.user.username : store.user.nickname }}</span>
        <span class="tips">今天是您使用TECGUI系列产品的第一天</span>
        <em>TECGUI</em>
      </div>
      <div>
        <t-card class="item" title="我的信息" :bordered="false" :shadow="false"
                :style="{ width: 'calc(100% - 20px)',margin: '20px 10px 20px 10px' }">
          <t-descriptions style="width: 80%" :title="null" :bordered="false" layout="horizontal" item-layout="vertical"
                          :column="4" tableLayout="auto">
            <t-descriptions-item label="账号">{{ store.user.username }}</t-descriptions-item>
            <t-descriptions-item label="昵称">{{ store.user.nickname }}</t-descriptions-item>
            <t-descriptions-item label="年龄">{{ store.user.age }}</t-descriptions-item>
            <t-descriptions-item label="手机">{{ store.user.phone }}</t-descriptions-item>
            <t-descriptions-item label="邮箱">{{ store.user.email }}</t-descriptions-item>
            <t-descriptions-item label="注册时间">{{ store.user.insertTime }}</t-descriptions-item>
            <t-descriptions-item label="地区">{{ getValue }}</t-descriptions-item>
          </t-descriptions>
          <template #actions>
            <PenBallIcon color="#000000" :size="20" @click="handleOpen" class="icon-pen"/>
          </template>
        </t-card>
      </div>
    </div>
    <div class="panel">
      <div class="panel-avatar">
        <t-icon :size="80" v-if="store.user.avatar==null||store.user.avatar===''" color="var(--td-bg-color-container)"
                class="header-user-avatar"
                name="user-circle"/>
        <img width="80px" style="border-radius: 50%;margin-right: 10px" height="80px" alt="avatar"
             :src="store.user.avatar" v-if="store.user.avatar!=null&&store.user.avatar!==''" class="header-user-avatar"
             name="user-circle"/>
        <div>
          <p>{{ store.user.nickname == null ? store.user.username : store.user.nickname }}</p>
          <t-tag class="role" :theme="store.role[0]==='admin' ? 'success' : 'info'">
            {{ store.role[0] === "admin" ? "管理员" : "用户" }}
          </t-tag>
          <p class="description">{{
              store.user.description === "" || store.user.description == null ? "暂无简介" : store.user.description
            }}</p>
        </div>
      </div>
      <div class="panel-avatar-upload">
        <t-upload
            ref="uploadRef"
            v-model="file"
            name="image"
            :image-viewer-props="{ closeOnEscKeydown: false }"
            :size-limit="1024*5"
            action="/auth/updateUserAvatar"
            theme="image"
            accept="image/*"
            :disabled="false"
            :auto-upload="true"
            :show-image-file-name="false"
            :upload-all-files-in-one-request="false"
            :locale="{
            triggerUploadText: {
            image: '请选择图片',
          },
        }"
            @fail="handleFail"
            @success="handleSuccess"
        >
        </t-upload>
        <span>修改头像</span>
      </div>
    </div>
    <t-dialog v-model:visible="visible" placement="top" :top="40" header="修改信息" @confirm="handleChange">
      <t-form v-model:data="userinfo">
        <t-form-item label="用户名" name="username" :initial-data="userinfo.username">
          <t-input v-model="userinfo.username" placeholder="请输入用户名"/>
        </t-form-item>
        <t-form-item label="昵称" name="nickname" :initial-data="userinfo.nickname">
          <t-input v-model="userinfo.nickname" placeholder="请输入昵称"/>
        </t-form-item>
        <t-form-item label="年龄" name="age" :initial-data="userinfo.age">
          <t-input-number style="width: 100%" v-model="userinfo.age" placeholder="请输入邮箱"/>
        </t-form-item>
        <t-form-item label="性别" name="phone" initial-data="123456">
          <t-select v-model="userinfo.sex">
            <t-option label="男" value="男"></t-option>
            <t-option label="女" value="女"></t-option>
          </t-select>
        </t-form-item>
        <t-form-item label="手机" name="phone" :initial-data="userinfo.phone">
          <t-input v-model="userinfo.phone" placeholder="请输入手机号码"/>
        </t-form-item>
        <t-form-item label="邮箱" name="email" :initial-data="userinfo.email">
          <t-input v-model="userinfo.email" placeholder="请输入邮箱"/>
        </t-form-item>
        <t-form-item label="地区" name="area">
          <t-cascader v-model="userinfo.area" valueMode="all" @change="handleAreaChange"
                      :options="mapData" :keys="{label:'value',value:'value',children: 'children'}"
                      value-type="full" placeholder="请选择地区"/>
        </t-form-item>
        <t-form-item label="地址" name="address" :initial-data="userinfo.address">
          <t-input v-model="userinfo.address" placeholder="请输入地址"/>
        </t-form-item>
        <t-form-item label="简介" name="description" :initial-data="userinfo.description">
          <t-textarea v-model="userinfo.description" placeholder="请输入简介"/>
        </t-form-item>
      </t-form>
    </t-dialog>
  </div>
</template>

<style scoped lang="less">
.container {
  width: 100%;
  height: 100%;
  display: flex;

  .content {
    flex: 10;

    .detail {
      position: relative;
      background-color: var(--td-bg-color-container);
      width: calc(100% - 20px - 40px);
      height: 60px;
      border-radius: 10px;
      display: flex;
      align-items: center;
      font-size: 14px;
      padding: 0 20px;
      margin: 0 10px 10px 10px;

      .title {
        font-size: 20px;
        margin-right: 2px;
      }

      .tips {
        margin: 0 40px;
      }

      em {
        position: absolute;
        right: 20px;
        font-size: 24px;
        font-weight: 600;
        color: var(--td-brand-color);
      }
    }

    .icon-pen {
      padding: 5px;
      border-radius: 5px;
    }

    .icon-pen:hover {
      background: var(--td-bg-color-component-hover);
    }
  }

  .panel {
    flex: 2;
    margin: 0 10px;
    border-radius: 10px;
    display: flex;
    justify-content: start;
    flex-direction: column;
    align-items: start;
    text-align: center;

    p {
      margin-block-start: 0;
      margin-block-end: 0;
      margin: 10px;
      font-size: 16px;
      color: var(--td-text-color-anti);
    }

    .role {
      font-size: 14px;
    }

    .description {
      font-size: 12px;
    }

    .panel-avatar {
      display: flex;
      justify-content: center;
      flex-direction: column;
      align-items: center;
      width: 100%;
      height: 240px;
      border-radius: 10px;
      background: var(--td-brand-color);
      margin-bottom: 30px;
    }

    .panel-avatar-upload {
      display: flex;
      justify-content: center;
      flex-direction: column;
      align-items: center;
      width: 100%;
      height: 220px;
      border-radius: 10px;
      background: var(--td-bg-color-container);

      :deep(.t-upload__card-container) {
        width: 180px;
        height: 180px;
      }

      :deep(.t-upload__card-content) {
        width: 180px;
        height: 180px;
      }
    }
  }
}
</style>