<script setup>

</script>

<template>
  <section id="home">
    <div class="content">
      <h4 class="org">"灯塔"</h4>
      <h5 class="desc">Dispel the haze, guard every heart</h5>
    </div>
    <div class="bottom">

    </div>
  </section>
</template>

<style scoped lang="scss">
#home {
  height: calc(100vh - 60px);

  .content {
    background: url("@/assets/images/computer/background.jpg");
    background-size: 100% 100%;
    height: 100%;
    position: relative;
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;

    h5, h4, h3 {
      margin-block-start: 0;
      margin-block-end: 0;
    }

    .logo {
      font-size: 30px;
    }

    .org {
      font-size: 80px;
      transform: translateY(30px); /* 初始位置在垂直方向偏移 30px */
      opacity: 0; /* 初始时透明度为 0，完全不可见 */
      animation: slideUp 1s ease-out 0.5s forwards; /* 应用 slideUp 动画，动画持续 1 秒，延迟 0.5 秒，动画结束时保持最终状态 */
    }

    .desc {
      font-size: 20px;
      transform: translateY(30px); /* 初始位置在垂直方向偏移 30px */
      opacity: 0; /* 初始时透明度为 0，完全不可见 */
      animation: slideUp 1s ease-out 1s forwards; /* 应用 slideUp 动画，动画持续 1 秒，延迟 1 秒，动画结束时保持最终状态 */
    }

    @keyframes slideUp {
      from {
        transform: translateY(30px); /* 动画开始时，元素位置偏移 30px */
        opacity: 0; /* 动画开始时，元素完全透明 */
      }
      to {
        transform: translateY(0); /* 动画结束时，元素恢复到原始位置（垂直位置为 0） */
        opacity: 1; /* 动画结束时，元素完全不透明 */
      }
    }

    .logo, .org, .desc {
      color: #fff;
      margin-bottom: 20px;
      text-align: center;
    }
  }

  .bottom {
    display: flex;
    justify-content: space-around;
    align-items: center;

    div {
      margin-top: 20px;
      height: 100%;
      width: 100%;
    }
  }
}
</style>