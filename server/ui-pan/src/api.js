import {http} from '@/utils/http'
import {ElMessage} from "element-plus";

/**
 * 获取文件列表
 * @param path
 * @returns {*}
 */
export const fileListApi=(path="/")=>{
    return http.get('/v1/openapi/list',{path:path})
}

/**
 * 上传文件到指定路径
 * @param file - 需要上传的文件
 * @param path - 文件上传的目标路径
 * @returns {Promise<*>}
 */
export const uploadFileApi = (file, path) => {
    const formData = new FormData();
    formData.append('file', file);
    formData.append('path', path);

    return http.post('/v1/openapi/upload', formData, {
        headers: {
            'Content-Type': 'multipart/form-data'
        }
    });
};

/**
 * 下载文件
 * @param path - 需要下载的文件路径
 * @returns {Promise<void>}
 */
export const downloadFileApi = (path) => {
    return http.get('/v1/openapi/download', { path: path , responseType: 'blob' })
        .then(response => {
            const url = window.URL.createObjectURL(new Blob([response.data]));
            const link = document.createElement('a');
            link.href = url;

            // 构造文件名
            let fileName = '';
            try {
                fileName = new URL(path, window.location.origin).pathname.split('/').pop();
            } catch (error) {
                console.error('无法解析文件路径:', error);
                fileName = 'unknown-file';
            }

            link.setAttribute('download', fileName);
            link.style.display = 'none'; // 隐藏链接
            document.body.appendChild(link);
            link.click();
            document.body.removeChild(link); // 移除链接
            window.URL.revokeObjectURL(url); // 释放对象URL
            ElMessage.success('下载成功');
        })
        .catch(error => {
            ElMessage.error('下载文件时出错,请检查文件是否损坏');
        });
};

/**
 * 删除指定路径的文件
 * @param path - 需要删除的文件的路径
 * @returns {Promise<*>}
 */
export const deleteFileApi = (path) => {
    return http.delete('/v1/openapi/delete', { path: path });
};

/**
 * 创建目录
 * @param path - 需要创建的目录路径
 * @returns {Promise<*>}
 */
export const createDirectoryApi = (path) => {
    return http.post('/v1/openapi/createDirectory', { path:path });
};

/**
 * 创建文件
 * @param path - 需要创建的文件的路径
 * @returns {Promise<*>}
 */
export const createFileApi = (path) => {
    return http.post('/v1/openapi/createFile', { path });
};

/**
 * 删除文件或目录
 * @param paths - 需要删除的文件或目录的路径列表
 * @param recursive - 是否递归删除
 * @returns {Promise<*>}
 */
export const deleteFilesOrDirectoriesApi = (paths, recursive) => {
    return http.post('/v1/openapi/delete', { paths:paths, recursive:recursive });
};

/**
 * 移动文件或目录
 * @param srcPaths - 源路径列表
 * @param destPaths - 目标路径列表
 * @returns {Promise<*>}
 */
export const moveFilesOrDirectoriesApi = (srcPaths, destPaths) => {
    return http.post('/v1/openapi/move', { srcPaths:srcPaths, destPaths:destPaths });
};

/**
 * 复制文件或目录
 * @param srcPaths - 源路径列表
 * @param destPaths - 目标路径列表
 * @returns {Promise<*>}
 */
export const copyFilesOrDirectoriesApi = (srcPaths, destPaths) => {
    return http.post('/v1/openapi/copy', { srcPaths:srcPaths, destPaths:destPaths });
};

/**
 * 读取指定路径的文件内容
 * @param path - 需要读取的文件的路径
 * @returns {Promise<*>}
 */
export const readFileApi = (path) => {
    return http.get('/v1/openapi/readFile', { path: path });
};

/**
 * 将内容写入指定路径的文件
 * @param path - 需要写入内容的文件的路径
 * @param content - 需要写入的内容
 * @returns {Promise<*>}
 */
export const writeFileApi = (path, content) => {
    return http.post('/v1/openapi/writeFile', { path:path,content: content });
};