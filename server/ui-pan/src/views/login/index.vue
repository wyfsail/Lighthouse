<script setup>
import {Lock, User} from "@element-plus/icons-vue";
import {reactive, useTemplateRef} from "vue";
import {loginApi} from "@/api/user.js";
import {ElMessage} from "element-plus";
import {router} from "@/router/index.js";
import Icon from "@/components/Icon.vue";

const user = reactive({
  username: "",
  password: ""
})
const formRef = useTemplateRef("form")
const rules = reactive({
  username: [{min: 5, message: "用户名至少为5位", trigger: 'blur'}, {
    required: true,
    message: "用户名为空",
    trigger: 'blur'
  }],
  password: [{min: 6, message: "密码至少为5位", trigger: 'blur'}, {
    required: true,
    message: "密码为空",
    trigger: 'blur'
  }],
})
const handleLogin = async (formEl) => {
  if (!formEl) return
  await formEl.validate((valid, fields) => {
    if (valid) {
      loginApi(user).then(res => {
        if (res.code === 200) {
          ElMessage.success(res.msg)
          setTimeout(() => {
            router.replace("/")
          }, 500)
        } else {
          ElMessage.error(res.msg)
        }
      })
    } else {
      ElMessage.error("表单校验失败")
    }
  })

}
</script>

<template>
  <div class="background">
    <div class="login-wrapper">
      <div class="left">
        <div class="login-title">
          <span>HDFS 云盘(1Panel版)</span>
        </div>
        <div class="content">
          <Icon name="logo" :size="150"></Icon>
          <div>
            <Icon name="network" :size="80"></Icon>
          </div>
          <div>
            <Icon name="server" :size="60"></Icon>
            <Icon name="server" :size="60"></Icon>
            <Icon name="server" :size="60"></Icon>
            <Icon name="server" :size="60"></Icon>
          </div>
        </div>
      </div>
      <div class="right">
        <div class="login-container">
          <el-form class="login-form" ref="form" :model="user" :rules="rules">
            <div class="login-form-header">
              <div class="title">登录</div>
            </div>
            <el-form-item style="height: 44px" prop="username">
              <el-input v-model="user.username" placeholder="请输入用户名">
                <template #prefix>
                  <el-icon>
                    <User></User>
                  </el-icon>
                </template>
              </el-input>
            </el-form-item>
            <el-form-item style="height: 44px" prop="password">
              <el-input v-model="user.password" placeholder="请输入密码" type="password">
                <template #prefix>
                  <el-icon>
                    <Lock></Lock>
                  </el-icon>
                </template>
              </el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" style="width: 100%;height: 40px" round @click="handleLogin(formRef)">登录
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<style lang="scss">
.background {
  position: relative;
  height: 100vh;
  background: url("@/assets/images/login-background.png") no-repeat, radial-gradient(153.25% 257.2% at 118.99% 181.67%, #3284ff33, #5278ff00), radial-gradient(123.54% 204.83% at 25.87% 195.17%, #6f4cfd26, #7a4cfd00 78.85%), linear-gradient(0deg, #005eeb08, #005eeb08), radial-gradient(109.58% 109.58% at 31.53% -36.58%, #005eeb4d, #005eeb00), #00398e0d;
}

.login-wrapper {
  padding-top: 8%;
  width: 80%;
  margin: 0 auto;
  display: flex;

  .left {
    vertical-align: middle;
    text-align: right;
    width: 60%;
  }

  .right {
    vertical-align: middle;
    width: 40%;
  }

  .content {
    display: flex;
    justify-content: center;
    align-content: center;
    align-items: center;
    flex-direction: column;
  }

  .login-title {
    margin-bottom: 20px;
    font-size: 35px;
    text-align: center;
    margin-right: 0;

    span {
      font-size: 35px;
      color: #005eeb;
      font-family: pingFangSC-Regular;
      font-weight: 600;
    }
  }

  .login-form-header {
    display: flex;
    margin-bottom: 30px;
    justify-content: space-between;
    align-items: center;

    .title {
      color: #646a73;
      font-size: 25px;
    }
  }

  .login-container {
    width: 390px;
    height: 390px;
    margin-top: 60px;
    padding: 40px 0;
    box-sizing: border-box;
    background-color: #ffffff8c;
    border-radius: 4px;
    box-shadow: 2px 4px 22px #005eeb33;

    :deep(.el-input) {
      height: 44px;
    }

    :deep(.el-input__wrapper) {
      background: none !important;
      box-shadow: none !important;
      border-radius: 0 !important;
      border-bottom: 1px solid #dcdfe6;
    }

    .el-input__inner {
      border-radius: 0px;
      border-top-width: 0px;
      border-left-width: 0px;
      border-right-width: 0px;
      border-bottom-width: 1px;
      /*outline: medium;*/
    }

    .login-form {
      padding: 0 40px;
    }
  }
}
</style>