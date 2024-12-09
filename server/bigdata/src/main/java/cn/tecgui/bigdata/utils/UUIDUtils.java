package cn.tecgui.bigdata.utils;

import java.util.UUID;

public class UUIDUtils {
    /**
     * 获取一个无"-"的UUID字符串。
     *
     * @return 返回一个由随机生成的UUID组成的字符串，且该字符串中不包含"-"。
     */
    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
