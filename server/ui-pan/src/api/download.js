import axios from "axios";
import {ElMessage, ElNotification} from "element-plus";
import {bytesToMBS} from "@/utils/file.js";
/**
 * 下载文件
 * @param path - 需要下载的文件路径
 * @returns {Promise<void>}
 */
export const downloadFileApi = (path,store) => {
    let startTime=new Date().getTime();
    return axios.get(import.meta.env.VITE_API_URL+'/v1/openapi/download', {
        params: { path: path },
        headers: {
            'Content-Type': 'application/json',
            'Accept': 'application/octet-stream'
        },
        responseType: 'blob', //设置响应类型为 blob
        onDownloadProgress: (progressEvent) => {
            const total = progressEvent.total;
            const loaded = progressEvent.loaded;
            const percentCompleted = Math.round((progressEvent.loaded * 100) / total);
            store.updateDownLoadProcess(percentCompleted);
            const currentTime = Date.now();
            const elapsed = (currentTime - startTime) / 1000;
            const speed = (loaded / elapsed);
            store.setNetSpeedMock( bytesToMBS(speed));
        }
    })
        .then(response => {
            const url = window.URL.createObjectURL(new Blob([response.data]));
            const link = document.createElement('a');
            link.href = url;
            let fileName = '';
            try {
                fileName = new URL(path, window.location.origin).pathname.split('/').pop();
            } catch (error) {
                ElMessage.error('无法解析文件路径:', error);
                fileName = 'unknown-file';
            }
            link.setAttribute('download', fileName);
            link.style.display = 'none';
            document.body.appendChild(link);
            link.click();
            document.body.removeChild(link);
            window.URL.revokeObjectURL(url);
            ElMessage.success('下载成功');
        })
        .catch(error => {
            if (error.response && error.response.status === 404) {
                ElMessage.error('文件不存在');
            } else {
                ElMessage.error('下载文件时出错,文件可能已经损坏');
            }
        });
};
