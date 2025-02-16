<script setup lang="ts">
import { onMounted } from 'vue';
import { RouterView } from 'vue-router'
import { saveLog } from './utils/log';
onMounted(() => {
	saveLog();
})
</script>

<template>
	<RouterView />
</template>

<style lang="scss">
html, body {
	height: 100%;
	width: 100%;
}
#app {
	max-width: none;
	display: flex;
	width: 100%;
	height: 100%;
	padding: 0%;
	margin: 0%;
}
</style>
