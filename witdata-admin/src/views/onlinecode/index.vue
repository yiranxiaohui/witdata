<!--<script setup lang="ts">-->
<!--import { sendCommand } from '@/api/docker';-->
<!--import { getMqttClient } from '@/utils/mqtt';-->
<!--import type { MqttClient } from 'mqtt';-->
<!--import { onMounted, onUnmounted, ref } from 'vue';-->
<!--import Term from '../docker/components/ExecuteTerm.vue';-->

<!--const props = defineProps({-->
<!--    instanceId: String,-->
<!--    executeId: String-->
<!--})-->
<!--const messageList = ref([] as string[])-->
<!--const mqttClient = ref({} as MqttClient)-->

<!--onMounted(() => {-->
<!--    init();-->
<!--})-->

<!--onUnmounted(() => {-->
<!--    if (mqttClient.value) {-->
<!--        const topic = "/execute/message/"+props.executeId;-->
<!--        mqttClient.value.removeAllListeners();-->
<!--    }-->
<!--})-->

<!--const send = (command: string) => {-->
<!--    if (props.instanceId != undefined && props.executeId != undefined) {-->
<!--        sendCommand(props.instanceId, props.executeId, command).then((res) => {})-->
<!--    }-->
<!--}-->

<!--const init = () => {-->
<!--    const client = getMqttClient();-->
<!--    const topic = "/execute/message/"+props.executeId;-->
<!--    client.subscribe(topic);-->
<!--    console.log("开始监听：",topic)-->
<!--    client.on('message', (topic, message) => {-->
<!--        console.log('收到消息', topic, message.toLocaleString());-->
<!--        termRef.value?.termWrite(message.toLocaleString());-->
<!--        messageList.value.push(message.toString());-->
<!--    })-->
<!--    return client;-->
<!--}-->

<!--const termRef = ref<InstanceType<typeof Term> | null> (null);-->

<!--</script>-->

<!--<template>-->
<!--    <div class="container">-->
<!--        <Term ref="termRef"></Term>-->
<!--    </div>-->
<!--</template>-->

<!--<style lang="scss" scoped>-->
<!--.container {-->
<!--    width: 100%;-->
<!--    height: 100%;-->
<!--}-->
<!--</style>-->