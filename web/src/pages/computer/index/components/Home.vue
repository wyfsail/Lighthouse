<script setup>

</script>

<template>
<section id="home">
  <div class="content">
    <h4 class="org">"灯塔"</h4>
    <h5 class="desc">基于Hadoop校园行为分析平台</h5>
  </div>
</section>
</template>

<style scoped lang="scss">
#home{
  height: calc(100vh - 60px);
  .content{
    position: relative;
    top:150px;
    display:flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    h5,h4,h3{
      margin-block-start: 0;
      margin-block-end: 0;
    }
    .logo{
      font-size:30px;
    }
    .org{
      font-size:80px;
    }
    .desc{
      font-size:20px;
    }
    .logo,.org,.desc{
      color:#fff;
      margin-bottom:20px;
      text-align:center;
    }
  }
}
</style>