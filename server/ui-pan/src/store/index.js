import {defineStore} from "pinia";
import {computed, reactive, ref} from "vue";

export const useDataStore = defineStore("data", () => {
    /**
     * 目录信息
     */
    const addressList = ref(["/"])
    /**
     * 下载进度
     */
    const downLoadProcess = ref(0)
    /**
     * 网络状态显示
     */
    const processShow = ref(false)
    /**
     * 网速
     */
    const netSpeedMock = ref("0 B/S")
    /**
     * 复制或者移动文件
     */
    const copyOrMoveData = reactive({
        type: "",
        list: [],
    })
    const setCopyOrMoveData = (type, data) => {
        copyOrMoveData.type = type
        copyOrMoveData.list = data
    }
    const setProcessShow = (data) => {
        processShow.value = data
    }
    const updateDownLoadProcess = (data) => {
        downLoadProcess.value = data
    }
    const setNetSpeedMock = (data) => {
        netSpeedMock.value = data
    }
    const getCurrentAddress = computed(() => {
        let address = ""
        for (let i = 0; i < addressList.value.length; i++) {
            if (i !== 0) {
                address += addressList.value[i] + "/"
            } else {
                address += addressList.value[i]
            }
        }
        return address
    })
    const putAddressList = (path) => {
        addressList.value.push(path)
    }
    const removeAddressList = () => {
        addressList.value.pop()
    }
    const resetAddressList = () => {
        addressList.value = ["/"]
    }
    const spliceAddressList = (currentIndex) => {
        if (currentIndex < 0 || currentIndex >= addressList.value.length) {
            throw new Error('currentIndex is out of bounds');
        }
        addressList.value = addressList.value.slice(0, currentIndex + 1);
    }
    const setAddressList = (data) => {
        addressList.value = data.split("/")
    }
    return {
        addressList,
        downLoadProcess,
        getCurrentAddress,
        netSpeedMock,
        processShow,
        copyOrMoveData,
        setCopyOrMoveData,
        setProcessShow,
        setNetSpeedMock,
        putAddressList,
        removeAddressList,
        resetAddressList,
        setAddressList,
        spliceAddressList,
        updateDownLoadProcess,
    }
})