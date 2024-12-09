<script setup>
import {ref} from 'vue';

const menu1Value = ref('item2');
const menu2Value = ref('item1');

const changeHandler = (active) => {
  console.log('change', active);
};
</script>

<template>
  <t-head-menu v-model="menu1Value" theme="light" @change="changeHandler">
    <template #logo>
      TECGUI SSO AUTH
    </template>
    <template #operations>
      <t-button variant="text" shape="square">
        <template #icon>
          <t-icon name="search"/>
        </template>
      </t-button>
      <t-button variant="text" shape="square">
        <template #icon>
          <t-icon name="mail"/>
        </template>
      </t-button>
      <t-button variant="text" shape="square">
        <template #icon>
          <t-icon name="user"/>
        </template>
      </t-button>
      <t-button variant="text" shape="square">
        <template #icon>
          <t-icon name="ellipsis"/>
        </template>
      </t-button>
    </template>
  </t-head-menu>
</template>

<style scoped>

</style>