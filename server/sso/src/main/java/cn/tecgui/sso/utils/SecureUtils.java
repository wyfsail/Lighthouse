package cn.tecgui.sso.utils;

import cn.hutool.crypto.SmUtil;

public class SecureUtils {
    public static String encryptStrPassword(String password) {
        return SmUtil.sm3(password);
    }
}
