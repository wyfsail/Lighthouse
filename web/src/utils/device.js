import device from 'current-device'

/**
 * @description 判断用户设备是否为移动端
 * @returns {boolean}
 */
export const isMobile = () => {
    return device.mobile();
}
