<script setup>


</script>

<template>

  <a-menu class="home">
    <div class="title">
      <span>基于hadoop的</span><br>
      <span>智慧校园霸凌分析平台</span><br>
      <span class="min">我们将全力以赴确保这些功能能够为校园霸凌问题提供有效的解决方案</span>
    </div>
    <img src="@/assets/images/computer/logo/logo1.png">
  </a-menu>


</template>

<style scoped>
.home {
  height: 80vh;
  background: linear-gradient(180deg, #578DFA 35%, rgba(24, 172, 221, 0) 100%);

  .title {
    position: absolute;
    top: 20vh;
    left: 5vw;
    width: 500px;

    span {
      font-size: 50px;
    }

    .min {
      font-size: 15px;
    }
  }

  img {
    position: absolute;
    width: 40%;
    top: 30vh;
    left: 90vh;
  }
}
</style>
