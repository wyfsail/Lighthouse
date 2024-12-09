/**
 * 提取文件名称
 */
export const extractFileName = (path) => {
    const lastSlashIndex = path.lastIndexOf('/');
    if (lastSlashIndex !== -1) {
        return path.substring(lastSlashIndex + 1);
    }
    return path; // 如果没有斜杠，返回整个路径
}

/**
 * 区分文件和文件夹
 */
export const endsWithDotExtension = (str) => {
    const regex = /\.[^.]+$/;
    return regex.test(str);
}


/**
 * 将字节数转换为 MB（兆字节）
 * @param bytes - 字节数
 * @returns {string} - 转换后的 MB 值，保留两位小数
 */
export const bytesToMBS = (bytes) => {
    bytes = Math.round(bytes);
    if (bytes < 2048 * 1024) {
        return `${bytes} kb/s`;
    }
    const mb = bytes / (1024 * 1024);
    return `${mb.toFixed(2)} mb/s`;
}

/**
 * 将字节数转换为 MB（兆字节）
 * @param bytes - 字节数
 * @returns {string} - 转换后的 MB 值，保留两位小数
 */
export const bytesToMB = (bytes) => {
    bytes = Math.round(bytes);
    if (bytes < 2048 * 1024) {
        return `${bytes} kb`;
    }
    const mb = bytes / (1024 * 1024);
    return `${mb.toFixed(2)} mb`;
}