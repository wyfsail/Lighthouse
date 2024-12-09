/**
 * @Description 从url中查询到指定名称的参数值
 */
export const getParam = function (name, defaultValue) {
    const query = window.location.search.substring(1);
    const vars = query.split("&");
    for (let i = 0; i < vars.length; i++) {
        const pair = vars[i].split("=");
        if (pair[0] === name) {
            return pair[1];
        }
    }
    return (defaultValue === undefined ? null : defaultValue);
}
