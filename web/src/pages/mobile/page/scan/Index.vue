<script setup>
import { onMounted, onUnmounted, ref } from 'vue';
import { Html5Qrcode } from "html5-qrcode";
import { showToast, showDialog } from 'vant';
import { useRouter } from 'vue-router';
import { scanQrCodeAPI, confirmQrLoginAPI } from "@/api/mobile/scan";
import { useCookies } from "vue3-cookies";

const router = useRouter();
const { cookies } = useCookies();
const scannerId = "reader";
let html5QrCode = null;

const isScanning = ref(true);
const scanResult = ref(null); // { uid, t }

onMounted(() => {
    startScan();
});

onUnmounted(() => {
    stopScan();
});

const startScan = () => {
    html5QrCode = new Html5Qrcode(scannerId);
    const config = { fps: 10, qrbox: { width: 250, height: 250 } };
    
    html5QrCode.start(
        { facingMode: "environment" }, 
        config, 
        onScanSuccess,
        (errorMessage) => {
            // parse error, ignore it.
        }
    ).catch(err => {
        console.error(err);
        showToast('无法启动相机，请检查权限');
    });
};

const stopScan = () => {
    if (html5QrCode && html5QrCode.isScanning) {
        html5QrCode.stop().then(() => {
            html5QrCode.clear();
        }).catch(err => {
            console.error("Failed to stop scanning", err);
        });
    }
};

const onScanSuccess = (decodedText, decodedResult) => {
    // decodedText example: http://tecgui.cn/?uid=xxx&d=m&t=123456
    console.log(`Scan result: ${decodedText}`);
    
    try {
        const url = new URL(decodedText);
        const uid = url.searchParams.get("uid");
        const t = url.searchParams.get("t");
        
        if (uid && t) {
            handleScan(uid, t);
        } else {
            showToast('无效的二维码');
        }
    } catch (e) {
        showToast('无法识别的二维码格式');
    }
};

const handleScan = async (uid, t) => {
    // 暂停扫描
    stopScan();
    isScanning.value = false;
    
    try {
        // 1. 调用扫描接口
        const res = await scanQrCodeAPI(uid, t);
        if (res.code === 200 || res.data?.scan) {
            // 扫描成功，弹出确认框
            scanResult.value = { uid, t };
            
            showDialog({
                title: '电脑端登录确认',
                message: '即将登录电脑端，请确认是否本人操作',
                showCancelButton: true,
                confirmButtonText: '确认登录',
                cancelButtonText: '取消'
            }).then(() => {
                handleConfirm();
            }).catch(() => {
                // 取消，重新开始扫描
                isScanning.value = true;
                startScan();
            });
            
        } else {
            showToast(res.msg || '二维码已过期或无效');
            setTimeout(() => {
                isScanning.value = true;
                startScan();
            }, 2000);
        }
    } catch (err) {
        console.error(err);
        showToast('网络请求失败');
        isScanning.value = true;
        startScan();
    }
};

const handleConfirm = async () => {
    if (!scanResult.value) return;
    
    try {
        const token = cookies.get("cn-tecgui"); // 获取当前登录用户的token
        if (!token) {
            showToast('请先在手机端登录');
            router.push('/m/login');
            return;
        }

        const { uid, t } = scanResult.value;
        const res = await confirmQrLoginAPI(uid, t, token);
        
        if (res.code === 200) {
            showToast('登录成功');
            router.back();
        } else {
            showToast(res.msg || '确认失败');
            // 失败后返回扫描
            isScanning.value = true;
            startScan();
        }
    } catch (err) {
        showToast('操作失败');
    }
};

const goBack = () => {
    router.back();
};
</script>

<template>
  <div class="scan-page">
    <div class="header">
        <van-icon name="arrow-left" @click="goBack" class="back-icon" />
        <span class="title">扫一扫</span>
    </div>
    
    <div class="scan-area" v-show="isScanning">
        <div id="reader" width="100%"></div>
        <p class="hint">将二维码放入框内，即可自动扫描</p>
    </div>
    
    <div class="result-area" v-if="!isScanning">
        <div class="loading">
            <van-loading type="spinner" />
            <p>正在处理...</p>
        </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.scan-page {
    height: 100vh;
    background: #000;
    display: flex;
    flex-direction: column;
    
    .header {
        height: 50px;
        display: flex;
        align-items: center;
        padding: 0 15px;
        color: white;
        z-index: 10;
        background: rgba(0,0,0,0.5);
        
        .back-icon {
            font-size: 20px;
            margin-right: 15px;
        }
        
        .title {
            font-size: 18px;
            font-weight: 500;
        }
    }
    
    .scan-area {
        flex: 1;
        display: flex;
        flex-direction: column;
        justify-content: center;
        align-items: center;
        
        #reader {
            width: 100%;
            max-width: 500px;
        }
        
        .hint {
            color: #ccc;
            margin-top: 20px;
            font-size: 14px;
        }
    }
    
    .result-area {
        flex: 1;
        display: flex;
        justify-content: center;
        align-items: center;
        color: white;
        
        .loading {
            text-align: center;
            p { margin-top: 10px; }
        }
    }
}
</style>
