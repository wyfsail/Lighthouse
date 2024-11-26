<template>
  <div class="input-wrapper" :shape="props.shape">
    <div class="input-main">
        <slot name="prefix"></slot>
        <input ref="inputRef" class="input" v-model="value" :placeholder="props.placeholder"/>
        <slot name="endfix"></slot>
    </div>
    <div class="helper" :type="props.tipsType">{{ props.tips }}</div>
  </div>
</template>
<script setup lang="ts">
import {PropType, ref,reject} from "vue";
import { defineExpose } from 'vue';

const inputRef=ref(null)
const value = defineModel("value", {type: String, default: "", required: true})
const props = defineProps({
  shape: {
    type: String as PropType<'round' | 'default'>,
    default: 'default'
  },
  placeholder: {
    type: String as PropType<string>,
    default: "请输入"
  },
  tips: {
    type: String as PropType<string>,
    default: null
  },
  tipsType: {
    type: String as PropType<'success' | 'warning' | 'danger' | 'info'>,
    default: 'info'
  }
})

const focus=()=>{
  console.log(inputRef.value)
  inputRef.value.focus()
}

defineExpose({
  focus
})
</script>

<style scoped>
.input-wrapper {
  display: inline-flex;
  box-sizing: border-box;
  width: 100%;
  margin: 3px 0;
  padding-right: 12px;
  padding-left: 12px;
  color: var(--color-text-1);
  font-size: 14px;
  background-color: var(--color-fill-1);
  border: 1px solid transparent;
  cursor: text;
  transition: color .1s cubic-bezier(0, 0, 1, 1), border-color .1s cubic-bezier(0, 0, 1, 1), background-color .1s cubic-bezier(0, 0, 1, 1);
}

.input-wrapper[shape='round'] {
  border-radius: 20px;
}

.input-wrapper[shape='default'] {
  border-radius: 0;
}

.input-main {
  display: flex;
  flex-direction: row;
  padding: .2rem;
  align-items: center;
  justify-content: space-between;
  width: 100%;
}

.input-main .input {
  width: 100%;
  padding-right: 0;
  padding-left: 0;
  color: inherit;
  line-height: 1.5715;
  background: none;
  border: none;
  border-radius: 0;
  outline: none;
  cursor: inherit;
}
</style>