<template>
  <svg aria-hidden="true" :style="{width:props.width+'px',height:props.height+'px'}">
    <use :xlink:href="'#icon-'+props.name" :fill="color"></use>
  </svg>
</template>

<script setup lang="ts">
import {computed} from "vue";

const props=defineProps({
  name: {
    type:String,
    require:true,
  },
  color:{
    type:String,
    default:"currentColor"
  },
  width:{
    type:Number,
    default:30
  },
  height:{
    type:Number,
    default:30
  }
})
const color=computed(()=>{
  return props.color;
})
</script>
