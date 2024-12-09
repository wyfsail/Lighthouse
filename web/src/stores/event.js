import {defineStore} from "pinia";
import {ref} from "vue";

export const useEventStore = defineStore("event", () => {
    const connectionStatus = ref('Connecting...');
    const messages = ref([]);
    const retryInterval = ref(5000);
    let eventSource = ref();

    // 创建SSE连接
    const createEventSource = (store) => {
        if (eventSource.value) {
            if (eventSource.value.readyState === 2 || eventSource.value.readyState === 0) {
                eventSource.value = new EventSource('/api/message/sse/create?uid=' + store.user.uid);
            }
        } else {
            eventSource.value = new EventSource('/api/message/sse/create?uid=' + store.user.uid);
        }

        eventSource.value.onmessage = function (event) {
            let data = JSON.parse(event.data);
            console.log("Received message", data);
            messages.value.push(data);
        };

        eventSource.value.onerror = function () {
            connectionStatus.value = 'Connection lost, retrying...';
            console.log('Connection lost, retrying...');
            setTimeout(createEventSource(store), retryInterval.value);
        };

        eventSource.value.onopen = function () {
            console.log('Connection opened');
            connectionStatus.value = 'Connected';
        };
    }

    //关闭sse连接
    const closeEventSource = () => {
        if (eventSource.value) {
            eventSource.value.close();
        }
    }

    //设置消息列表
    const setMessageList = (data) => {
        messages.value = data
    }

    return {
        messages,
        createEventSource,
        closeEventSource,
        setMessageList
    }
})