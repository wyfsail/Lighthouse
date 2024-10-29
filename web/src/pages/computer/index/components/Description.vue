<script setup>
import {gsap} from "gsap";
import {ScrollTrigger} from "gsap/ScrollTrigger";
import {useTemplateRef,onMounted} from "vue";

gsap.registerPlugin(ScrollTrigger)

onMounted(() => {
  ScrollTrigger.create({
    trigger: "#description",
    start:"top top",
    end:`+=${window.innerHeight}`,
    pin: true,
    scrub:true,
    onToggle:(self)=>{
      // activeNavbar.value="news"
    },
    animation:
        gsap.timeline()
            .fromTo('.description-img-container', {
              width: '800px',
              height:"400px",
              borderRadius:"5px",
              borderWidth:"0",
            }, {
              width: '200px',
              height:"400px",
              borderRadius:"15px",
              borderColor:"black",
              borderWidth:"1px",
            })
  })
})
</script>

<template>
<section id="description">
  <h5 class="title">多平台</h5>
  <div class="desc-img">
    <div class="description-img-container">
      <img alt="" ref="description-img" class="description-img" src="@/assets/images/computer/desktop.png"/>
    </div>
  </div>
</section>
</template>

<style scoped>
#description{
  height: 100vh;
  position: relative;
  padding-top:20px;
  .title{
    font-size: 30px;
    text-align: center;
  }
  .desc-img{
    width: 100%;
    display: flex;
    justify-content: center;
    border-radius: 5px;
    .description-img-container{
      display: flex;
      justify-content: center;
      overflow: hidden;
      .description-img{
        width:60vw;
      }
    }
  }
}
</style>