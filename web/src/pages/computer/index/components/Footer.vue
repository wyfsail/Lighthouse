<script setup>

</script>

<template>
  <div class="footer">
    <div class="item">
      <p class="copyright">copyright by &copy; tecgui.cn 2023 - 2024</p>
    </div>
    <div class="item">
      <img class="img" alt="公安备案" src="@/assets/images/mobile/icp.png"/>
      <a href="https://beian.miit.gov.cn/" rel="noreferrer" target="_blank">滇ICP备2023014170号-1</a>
    </div>
    <div class=item>
      <img class="img" alt="公安备案" src="@/assets/images/mobile/beian.png"/>
      <a href="https://beian.mps.gov.cn/#/query/webSearch?code=53038102530548" rel="noreferrer" target="_blank">滇公网安备53038102530548</a>
    </div>
  </div>
</template>

<style scoped lang="scss">
.footer{
  background: #fff;
  position: fixed;
  padding: 10px 0;
  bottom: 0;
  width: 100%;
  text-align: center;
  display: flex;
  justify-content: space-between;
  flex-direction: row;
  align-items: center;
  p{
    margin-block-start: 0;
    margin-block-end: 0;
  }
  .item{
    display: flex;
    justify-content: center;
    align-items: center;
    padding:0 20px;
  }
  a{
    color: var(--color-neutral-5);
  }
  .img{
    width: 20px;
    height: 20px;
    margin-right: 10px;
  }
}
</style>