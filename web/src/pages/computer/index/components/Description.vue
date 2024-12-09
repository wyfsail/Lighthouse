<script setup>
import {gsap} from "gsap";
import {ScrollTrigger} from "gsap/ScrollTrigger";
import {onMounted, watch} from "vue";
import {ref, useTemplateRef} from "vue"
import img_d from "@/assets/images/computer/desktop.png"
import img_m from "@/assets/images/computer/mobile.png"

const background = useTemplateRef("description-img")
gsap.registerPlugin(ScrollTrigger)

const url = ref(img_d)
onMounted(() => {
  ScrollTrigger.create({
    trigger: "#description",
    start: "top top",
    end: `+=${window.innerHeight}`,
    pin: true,
    scrub: true,
    onToggle: (self) => {
      // activeNavbar.value="news"
    },
    animation:
        gsap.timeline()
            .fromTo('.description-img-container', {
              width: '900px',
              height: "400px",
              borderRadius: "5px",
              borderWidth: "0"
            }, {
              width: '200px',
              height: "400px",
              borderRadius: "15px",
              borderColor: "black",
              borderWidth: "1px",
              onComplete: (self) => {
                url.value = img_m
              }
            })
  })
})
</script>

<template>
  <section id="description">
    <h5 class="title">多平台</h5>
    <div class="desc-img">
      <div class="description-img-container" ref="description-img">
        <img alt="" class="description-img" :src="url"/>
      </div>
    </div>
  </section>
</template>

<style scoped>
#description {
  height: 100vh;
  position: relative;
  padding-top: 20px;

  .title {
    font-size: 30px;
    text-align: center;
  }

  .desc-img {
    width: 100%;
    display: flex;
    justify-content: center;
    border-radius: 5px;

    .description-img-container {
      display: flex;
      justify-content: center;
      overflow: hidden;

      .description-img {
        width: 60vw;
      }
    }
  }
}
</style>