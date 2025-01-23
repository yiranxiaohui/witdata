<script setup lang="ts">
import { createSession, getMessageList, getSession, sendMessage } from '@/api/message';
import { Message, MessageList, Session } from '@/api/message/type';
import YHeader from '@/components/YHeader.vue';
import YIcon from '@/components/YIcon.vue';
import { useUserStore } from '@/store/user';
import { listen } from '@tauri-apps/api/event';
import { isPermissionGranted, requestPermission, sendNotification } from '@tauri-apps/plugin-notification';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';

const messageList = ref({} as MessageList);
const userId = ref('');
const msg = ref('');
const isSend = ref(false);
const session = ref({} as Session)

onMounted(() => {
    const userStore = useUserStore();
    userId.value = userStore.getId;
    session.value.senderId = userId.value;
    const route = useRoute();
    session.value.receiverId = route.query.receiverId as string;
    session.value.sessionId = route.query.sessionId as string;
    if (session.value.sessionId == undefined) {
        getSession(session.value).then((res) => {
            session.value = res.data as Session;
            refresh();
        }).catch((e) => {
            console.log('e =>', e);
        })
    }
})

const refresh = () => {
    if (session.value?.sessionId != undefined) {
        getMessageList(session.value.sessionId)
            .then((res) => {
                const {receiver, sender, list} = res.data as MessageList;
                if (userId.value === sender.id) {
                    messageList.value.sender = sender;
                    messageList.value.receiver = receiver;
                } else {
                    messageList.value.sender = receiver;
                    messageList.value.receiver = sender;
                }
                messageList.value.list = list;
            })
    }
}
const clear = (event: MouseEvent) => {
    console.log(event)
    console.log(msg.value);
    msg.value = '';
}

const send = async () => {
    if (session.value.sessionId === undefined && session.value.receiverId !== undefined) {
        const res = await createSession(session.value);
        session.value = res.data as Session;
        console.log(res);
    }
    await sendMessage(session.value.sessionId, userId.value, msg.value);
    await refresh();
    msg.value = '';
}

listen<Message>('/chat/message', async (event) => {
    console.log("msg = ", event.payload);
    messageList.value.list.push(event.payload);
    // 你有发送通知的权限吗？
    let permissionGranted = await isPermissionGranted();

    // 如果没有，我们需要请求它
    if (!permissionGranted) {
        const permission = await requestPermission();
        permissionGranted = permission === 'granted';
    }

    // 一旦获得许可，我们就可以发送通知
    if (permissionGranted) {
        sendNotification({ title: '消息', body: '你收到来自好友的一条消息！' });
    }
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="content">
            <div class="chat">
                <div class="list">
                    <div class="item" v-for="(item, _index) in messageList.list">
                        <div class="left" v-if="userId !== item.senderId">
                            <div>
                                <van-image :src="messageList.receiver.avatar" round width="40" height="40"/>
                            </div>
                            <div class="left-right">
                                <div class="info">
                                    <p style="margin: 0%; font-size: 14px; margin-right: 3%; margin-left: 3%;">{{ messageList.receiver.nickname }}</p>
                                    <p style="margin: 0%; font-size: 14px;">{{ item.sendTime }}</p>
                                </div>
                                <div class="content-text">
                                    <p class="text">{{ item.content }}</p>
                                </div>
                            </div>
                        </div>
                        <div class="right" v-else-if="userId === item.senderId">
                            <div class="right-left">
                                <div class="info">
                                    <p style="margin: 0%; font-size: 14px;">{{ item.sendTime }}</p>
                                    <p style="margin: 0%; font-size: 14px; margin-right: 3%; margin-left: 3%;">{{ messageList.sender.nickname }}</p>
                                </div>
                                <div class="content-text">
                                    <p class="text">{{ item.content }}</p>
                                </div>
                            </div>
                            <div>
                                <van-image :src="messageList.receiver.avatar" round width="40" height="40"/>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="bottom">
                <van-field class="input" v-model="msg" placeholder="请输入你要发送的内容" 
                    @focus="isSend = true" @blur="isSend = false" :clearable="true" @clear="clear"/>
                <div class="buttom" v-if="msg.length === 0">
                    <YIcon name="biaoqing" :size="32"></YIcon>
                    <YIcon name="tianjia" :size="32"></YIcon>
                </div>
                <div class="buttom" v-else>
                    <van-button style="width: 100%;" type="primary" @click="send">发送</van-button>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.text {
    padding: 4%;
    background-color: white;
    margin: 0%;
    border-radius: 15px;
}
.container {
    height: 100%;
    .content {
        display: flex;
        justify-content: center;
        height: 95%;
        flex-direction: column;
        .chat {
            width: 100%;
            height: 93%;
            display: flex;
            overflow-y: scroll;
            -ms-overflow-style: none; /* 适用于 Internet Explorer 和旧版 Edge */
            scrollbar-width: none; /* 适用于 Firefox */
            .list {
                width: 100%;
                display: flex;
                flex-direction: column;            
                .item {
                    width: 100%;
                    display: flex;
                    .left {
                        display: flex;
                        flex-direction: row;
                        justify-content: left;
                        margin: 3%;
                        width: 100%;
                        .left-right {
                            width: 70%;
                            display: flex;
                            flex-direction: column;
                            justify-content: right;
                            align-items: right;
                            .info {
                                display: flex;
                                align-items: center;
                            }
                            .content-text {
                                height: 100%;
                                display: flex;
                                justify-content: start;
                                border-radius: 10px;
                                margin-top: 1%;
                                margin-left: 2%;
                            }
                        }
                    }
                    .right {
                        display: flex;
                        flex-direction: row;
                        justify-content: right;
                        margin: 3%;
                        width: 100%;
                        .right-left {
                            width: 70%;
                            display: flex;
                            flex-direction: column;
                            justify-content: right;
                            align-items: right;
                            .info {
                                display: flex;
                                justify-content: right;
                                align-items: center;
                            }
                            .content-text {
                                height: 100%;
                                display: flex;
                                justify-content: start;
                                border-radius: 10px;
                                margin-top: 1%;
                                margin-right: 2%;
                                justify-content: right;
                            }
                        }
                    }
                }
            }
        }
        .bottom {
            height: 7%;
            display: flex;
            align-items: center;
            border-top: 1px rgba(97, 94, 94, 0.144) solid;
            .input {
                justify-content: center;
                margin: 3%;
                border-radius: 15px;
                width: 70%;
            }
            .buttom {
                width: 22%;
                border-radius: 15px;
                display: flex;
                justify-content: space-around;
                margin-right: 2%;
            }
        }
    }
}
</style>