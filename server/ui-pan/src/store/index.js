import {defineStore} from "pinia";
import {computed, ref} from "vue";

export const useDataStore = defineStore("data", () => {
    const addressList = ref(["/"])
    const getCurrentAddress = computed(() => {
        let address = ""
        for (let i = 0; i < addressList.value.length; i++) {
            if(i!==0){
                address += addressList.value[i]+"/"
            }else{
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
        addressList.value=addressList.value.slice(0, currentIndex + 1);
    }
    const setAddressList = (data) => {
        addressList.value = data.split("/")
    }
    return {
        addressList,
        putAddressList,
        removeAddressList,
        resetAddressList,
        setAddressList,
        spliceAddressList,
        getCurrentAddress
    }
})