package cn.tecgui.bigdata.service;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * sm4加密解密
 * CBC模式
 */

@Service
public class EncryptionService {

    @Value("${key.iv}")
    private String iv;

    /**
     * 解密给定的密文。
     *
     * @param cipherTxt 需要解密的密文。
     * @param secretKey 用于解密的密钥。
     * @return 如果解密成功，返回解密后的明文；否则抛出异常并打印堆栈跟踪。
     */
    public String decrypt(String cipherTxt, String secretKey) {
        String plainTxt = "";
        try {
            SymmetricCrypto sm4 = new SM4(Mode.CBC, Padding.PKCS5Padding,
                    secretKey.getBytes(CharsetUtil.CHARSET_UTF_8),
                    iv.getBytes(CharsetUtil.CHARSET_UTF_8));
            byte[] cipherHex = Base64.decode(cipherTxt.trim());
            plainTxt = sm4.decryptStr(cipherHex, CharsetUtil.CHARSET_UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return plainTxt;
    }

    /**
     * 对明文进行加密。
     *
     * @param plainTxt  需要加密的明文。
     * @param secretKey 用于加密的密钥。
     * @return 返回经过SM4算法和Base64编码后的密文。
     */
    public String encrypt(String plainTxt, String secretKey) {
        String cipherTxt = "";
        SymmetricCrypto sm4 = new SM4(Mode.CBC, Padding.PKCS5Padding,
                secretKey.getBytes(CharsetUtil.CHARSET_UTF_8),
                iv.getBytes(CharsetUtil.CHARSET_UTF_8));
        byte[] encrypHex = sm4.encrypt(plainTxt);
        cipherTxt = Base64.encode(encrypHex);
        return cipherTxt;
    }
}
