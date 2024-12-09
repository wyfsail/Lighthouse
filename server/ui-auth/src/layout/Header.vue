<script setup>
import {useSysStore} from "@/store/index.js";
import {ChevronDownIcon, PoweroffIcon, UserCircleIcon} from "tdesign-icons-vue-next";
import {DialogPlugin, MessagePlugin} from "tdesign-vue-next";

import {logoutApi} from "@/api/auth.js"
import {ref} from "vue";
import {router} from "@/router/index.js";

const dialog = ref()
const store = useSysStore();
const handleToUser = () => {
  router.push("/user")
}
const handleLogout = () => {
  dialog.value = DialogPlugin.confirm({
    header: '退出登录',
    body: '您确定要退出登录吗？',
    type: 'warning',
    confirmBtn: '确定',
    cancelBtn: '取消',
    onConfirm: () => {
      logoutApi().then(() => {
        MessagePlugin.success("退出登录成功")
        setTimeout(() => {
          window.location.href = "/sso/auth"
        }, 500)
        dialog.value.destroy()
      })
    },
    onCancel: () => {
      dialog.value.hide()
    }
  })

}
</script>

<template>
  <t-head-menu value="item1" height="120px">
    <template #logo>
      <div style="width: 220px">
        <span class="logo-text">TECGUI SSO</span>
      </div>
    </template>
    <template #operations>
      <t-dropdown :min-column-width="120" trigger="click">
        <template #dropdown>
          <t-dropdown-menu>
            <t-dropdown-item class="operations-dropdown-container-item" @click="handleToUser">
              <user-circle-icon/>
              个人中心
            </t-dropdown-item>
            <t-dropdown-item class="operations-dropdown-container-item" @click="handleLogout">
              <poweroff-icon/>
              退出登录
            </t-dropdown-item>
          </t-dropdown-menu>
        </template>
        <t-button class="header-user-btn" theme="default" variant="text">
          <template #icon>
            <t-icon :size="20" v-if="store.user.avatar==null||store.user.avatar===''" class="header-user-avatar"
                    name="user-circle"/>
            <img width="20px" style="border-radius: 50%;margin-right: 10px" height="20px" alt="avatar"
                 :src="store.user.avatar" v-if="store.user.avatar!=null&&store.user.avatar!==''"
                 class="header-user-avatar" name="user-circle"/>
          </template>
          <div class="header-user-account">
            {{ store.user.nickname == null ? store.user.username : store.user.nickname }}
          </div>
          <template #suffix>
            <chevron-down-icon/>
          </template>
        </t-button>
      </t-dropdown>
    </template>
  </t-head-menu>
</template>

<style scoped>
.logo-text {
  display: inline-block;
  text-align: center;
  font-size: 18px;
  font-weight: bold;
}
</style>
<style lang="less" scoped>
.-header {
  &-menu-fixed {
    position: fixed;
    top: 0;
    z-index: 1001;

    :deep(.t-head-menu__inner) {
      padding-right: var(--td-comp-margin-xl);
    }

    &-side {
      left: 232px;
      right: 0;
      z-index: 10;
      width: auto;
      transition: all 0.3s;

      &-compact {
        left: 64px;
      }
    }
  }

  &-logo-container {
    cursor: pointer;
    display: inline-flex;
  }
}

.header-menu {
  flex: 1 1;
  display: inline-flex;

  :deep(.t-menu__item) {
    min-width: unset;
  }
}

.operations-container {
  display: flex;
  align-items: center;

  .t-popup__reference {
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .t-button {
    margin-left: var(--td-comp-margin-l);
  }
}

.header-operate-left {
  display: flex;
  align-items: normal;
  line-height: 0;
}

.header-logo-container {
  width: 184px;
  height: 26px;
  display: flex;
  margin-left: 24px;
  color: var(--td-text-color-primary);

  .t-logo {
    width: 100%;
    height: 100%;

    &:hover {
      cursor: pointer;
    }
  }

  &:hover {
    cursor: pointer;
  }
}

.header-user-account {
  display: inline-flex;
  align-items: center;
  color: var(--td-text-color-primary);
}

:deep(.t-head-menu__inner) {
  border-bottom: 1px solid var(--td-component-stroke);
}

.t-menu--light {
  .header-user-account {
    color: var(--td-text-color-primary);
  }
}

.t-menu--dark {
  .t-head-menu__inner {
    border-bottom: 1px solid var(--td-gray-color-10);
  }

  .header-user-account {
    color: rgb(255 255 255 / 55%);
  }
}

.operations-dropdown-container-item {
  width: 100%;
  display: flex;
  align-items: center;

  :deep(.t-dropdown__item-text) {
    display: flex;
    align-items: center;
  }

  .t-icon {
    font-size: var(--td-comp-size-xxxs);
    margin-right: var(--td-comp-margin-s);
  }

  :deep(.t-dropdown__item) {
    width: 100%;
    margin-bottom: 0;
  }

  &:last-child {
    :deep(.t-dropdown__item) {
      margin-bottom: 8px;
    }
  }
}
</style>

<!-- eslint-disable-next-line vue-scoped-css/enforce-style-type -->
<style lang="less">
.operations-dropdown-container-item {
  .t-dropdown__item-text {
    display: flex;
    align-items: center;
  }
}
</style>