<script setup>

</script>

<template>
<section id="home">
  <div class="content">
    <h5 class="logo">全新版本</h5>
    <h5 class="org">Tecgui</h5>
  </div>
</section>
</template>

<style scoped lang="scss">
#home{
  .content{
    position: relative;
    top:150px;
    display:flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    h5{
      margin-block-start: 0;
      margin-block-end: 0;
    }
    .logo{
      font-size:30px;
    }
    .org{
      font-size:80px;
    }
    .logo,.org{
      color:#fff;
      margin-bottom:20px;
      text-align:center;
    }
  }
}
</style>