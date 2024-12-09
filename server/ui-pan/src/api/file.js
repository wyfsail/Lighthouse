import {http} from '@/utils/http'

/**
 * 获取文件列表
 * @param path
 * @returns {*}
 */
export const fileListApi = (path = "/") => {
    return http.get('/v1/openapi/list', {path: path})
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
 * 创建目录
 * @param path - 需要创建的目录路径
 * @returns {Promise<*>}
 */
export const createDirectoryApi = (path) => {
    return http.post('/v1/openapi/createDirectory', {path: path});
};

/**
 * 创建文件
 * @param path - 需要创建的文件的路径
 * @returns {Promise<*>}
 */
export const createFileApi = (path) => {
    return http.post('/v1/openapi/createFile', {path});
};

/**
 * 删除文件或目录
 * @param paths - 需要删除的文件或目录的路径列表
 * @param recursive - 是否递归删除
 * @returns {Promise<*>}
 */
export const deleteFilesOrDirectoriesApi = (paths, recursive) => {
    let data = {
        paths: paths,
        recursive: recursive
    }
    return http.post('/v1/openapi/delete', data, {
        "content-type": "application/json; charset=utf-8"
    });
};

/**
 * 移动文件或目录
 * @param srcPaths - 源路径列表
 * @param destPaths - 目标路径列表
 * @returns {Promise<*>}
 */
export const moveFilesOrDirectoriesApi = (srcPaths, destPaths, type) => {
    return http.post('/v1/openapi/move', {srcPaths: srcPaths, destPaths: destPaths, types: type}, {
        "content-type": "application/json; charset=utf-8"
    });
};

/**
 * 移动文件或目录
 * @param srcPaths - 源路径列表
 * @param destPaths - 目标路径列表
 * @returns {Promise<*>}
 */
export const checkMoveFilesOrDirectoriesApi = (srcPaths, destPaths) => {
    return http.post('/v1/openapi/check', {srcPaths: srcPaths, destPaths: destPaths}, {
        "content-type": "application/json; charset=utf-8"
    });
};

/**
 * 复制文件或目录
 * @param srcPaths - 源路径列表
 * @param destPaths - 目标路径列表
 * @returns {Promise<*>}
 */
export const copyFilesOrDirectoriesApi = (srcPaths, destPaths) => {
    return http.post('/v1/openapi/copy', {srcPaths: srcPaths, destPaths: destPaths}, {
        "content-type": "application/json; charset=utf-8"
    });
};

/**
 * 读取指定路径的文件内容
 * @param path - 需要读取的文件的路径
 * @returns {Promise<*>}
 */
export const readFileApi = (path) => {
    return http.get('/v1/openapi/readFile', {path: path});
};

/**
 * 将内容写入指定路径的文件
 * @param path - 需要写入内容的文件的路径
 * @param content - 需要写入的内容
 * @returns {Promise<*>}
 */
export const writeFileApi = (path, content) => {
    return http.post('/v1/openapi/writeFile', {path: path, content: content});
};