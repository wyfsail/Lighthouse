<script setup>
import {reactive} from "vue";

const status=reactive({
  active:false,
  activeNavbar:"home"
})
const menus=[
    {
        label:"登录",
        path:"/login",
        type:"route"
    },
    {
        label: "登录",
        path: "/login",
        type: "route"
    },
]
</script>

<template>
  <div class="header">
    <div class="logo">
<!--      <img src="@/assets/images/logo.png" alt="logo">-->
    </div>
    <div class="btn" @click="status.active=!status.active"
         v-bind:class="!status.active?'header-home':null">
      <div id="btn-item" class="btn-item" v-bind:class="status.active?'item-top':null"></div>
      <div id="btn-item" class="btn-item" v-if="!status.active" v-bind:class="status.active?'item-center':null"></div>
      <div id="btn-item" class="btn-item" v-bind:class="status.active?'item-bottom':null"></div>
    </div>
  </div>
  <div class="over" v-if="status.active">

  </div>
  <Transition name="mobile-header-menu">
    <div class="navbar-menu" v-if="status.active">
      <div class="navbar-item" v-for="(item,index) in menus" :key="index">
        <span>{{ item.label }}</span></div>
    </div>
  </Transition>
</template>

<style scoped lang="scss">
.header {
    height: 50px;
    width: 100vw;
    position: fixed;
    top: 0;
    z-index: 1500;
    color: var(--text-color-2);
    border-bottom: var(--color-border-1) 1px solid;
    background: var(--color-bg-1);

    .header-back {
        position: absolute;
        left: 3vw;
        top: 10px;
    }

    .back-btn {
        height: 25px;
        width: 25px;
        background: var(--background-color-10);
        clip-path: polygon(32.67% 48%, 83.67% 100%, 100% 100%, 49% 46%, 100% 0%, 85% 0%);
    }

    .back-btn:active {
        background: var(--primary-color-1);
    }

    .logo {
        height: 100%;
        display: flex;
        justify-content: center;
        overflow: hidden;

        img {
            height: 40px;
            padding: 5px 0;
        }
    }

    .btn {
        position: absolute;
        top: 0;
        right: 3vw;
        padding: 15px;

        .btn-item {
            height: 3px;
            width: 25px;
            border-radius: 5px;
            margin-bottom: 5px;
            background: var(--color-black);
        }

        .item-top {
            animation: .5s btnRotateLeft forwards;
        }

        .item-center {
            animation: .5s btnRotateCenter forwards;
        }

        .item-bottom {
            animation: .5s btnRotateRight forwards;
        }
    }
}

.header-home,
#header-home {
    border: none;
    background: var(--color-bg-5);

    #back-btn {
        background: var(--color-fill-1);
    }
}

.over {
    height: calc(100vh - 50px);
    width: 100vw;
    position: fixed;
    top: 50px;
    z-index: 1400;
    backdrop-filter: blur(2px) brightness(90%);
    background-color: rgba(255, 255, 255, 0.12);
}

.navbar-menu {
    position: fixed;
    top: 50px;
    z-index: 1500;
    width: 60vw;
    height: calc(100vh - 50px);
    right: 0;
    padding: 10px 0;
    color: var(--text-color-2);
    background: var(--color-bg-5);

    .navbar-item {
        height: 34px;
        padding: 3px 0;
        font-size: 14px;
        line-height: 30px;
        text-align: center;
        margin-bottom: 10px;
        border-bottom: 2px var(--border-color-2) solid;
    }

    .navbar-item-active {
        border-left: 4px var(--primary-color-1) solid;
        color: var(--primary-color-1);
    }
}

@keyframes btnRotateLeft {
    from {
        transform: translate(0, 0) rotate(0);
    }

    to {
        transform: translate(0, 4px) rotate(-45deg);
    }
}

@keyframes btnRotateCenter {
    from {
        opacity: 1;
    }

    to {
        opacity: 0;
    }
}

@keyframes btnRotateRight {
    from {
        transform: translate(0, 0) rotate(0);
    }

    to {
        transform: translate(0, -4px) rotate(45deg);
    }
}
</style>