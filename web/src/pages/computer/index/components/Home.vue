<script setup>

</script>

<template>
<section id="home">
  <div class="content">
    <h4 class="org">"灯塔"</h4>
    <h5 class="desc">Dispel the haze, guard every heart</h5>
  </div>
  <div class="bottom">
    <div>言语霸凌</div>
    <div>身体霸凌</div>
    <div>网络霸凌</div>
    <div>社交霸凌</div>
  </div>
</section>
</template>

<style scoped lang="scss">
#home{
  height: calc(100vh - 60px);
  .content{
    background: url("@/assets/images/computer/background.jpg");
    background-size: 100% 100%;
    height: 350px;
    position: relative;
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
  .bottom{
    display:flex;
    justify-content: space-around;
    align-items: center;
    div{
      border: chartreuse 1px solid;
      height: 100px;
      width: 100px;
    }
  }
}
</style>