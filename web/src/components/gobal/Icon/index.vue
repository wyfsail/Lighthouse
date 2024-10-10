<template>
  <svg aria-hidden="true" :style="{width:props.size+'px',height:props.size+'px'}">
    <use :xlink:href="props.name" :fill="props.color"></use>
  </svg>
</template>
<script setup lang="ts">
const props=defineProps({
  name: {
    type:String,
    require:true,
  },
  color:{
    type:String,
    default:"currentColor"
  },
  size:{
    type:Number,
    default:30
  }
})
</script>
