<template>
  <div class="input-wrapper" :shape="props.shape">
    <div class="input-main">
        <slot name="prefix"></slot>
      <input class="input" v-model="value" :placeholder="props.placeholder" :theme="inputType" :type="type"/>
          <Icon name="mobile-unshow" v-if="type==='password'" @click="type='text'" :width="25" :height="25"></Icon>
          <Icon name="mobile-show" v-if="type==='text'" @click="type='password'" :width="25" :height="25"></Icon>
        <slot name="suffix">
        </slot>
    </div>
    <div class="helper" :type="props.tipsType">{{ props.tips }}</div>
  </div>
</template>
<script setup lang="ts">
import {Icon} from "@/components/global/components"
import {PropType, shallowRef} from "vue";

const value = defineModel("value", {type: String, default: "", required: true})
const type=shallowRef("password")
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
const inputType=shallowRef("password")
</script>

<style scoped>
.input-wrapper {
  display: inline-flex;
  box-sizing: border-box;
  width: 100%;
  margin-top: 5px;
  margin-bottom: 5px;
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

.input-wrapper .input-main {
  display: flex;
  flex-direction: row;
  padding: .2rem;
  width: 100%;
  align-items: center;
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
.input[type="password"]::-webkit-credentials-cramble-button{
  appearance: none;
}
.input[type="password"]::-ms-reveal{
  display: none;
}

.input[type="password"]::-ms-clear{
  display: none;
}
</style>