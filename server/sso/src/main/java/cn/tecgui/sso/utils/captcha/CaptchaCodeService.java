package cn.tecgui.sso.utils.captcha;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.sso.utils.redis.RedisCache;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Service
public class CaptchaCodeService {
    private final CaptchaCodeConfig captchaCodeConfig;
    private final RedisCache redisCache;

    public CaptchaCodeService(CaptchaCodeConfig captchaCodeConfig, RedisCache redisCache) {
        this.captchaCodeConfig = captchaCodeConfig;
        this.redisCache = redisCache;
    }

    public SaResult generateCaptchaCode() {
        Map<String, Object> map = new HashMap<>();
        Object[] objects = CodeUtils.createImage();
        //验证码字符串和图片BufferedImage对象
        //获取验证码字符串，全部转为小写
        String codeStr = objects[0].toString().toLowerCase();
        //获取图片BufferedImage对象
        BufferedImage codeImg = (BufferedImage) objects[1];
        //图片Key对象
        String codeKey = System.currentTimeMillis() + "";
        //构造缓存Key
        String cacheKey = captchaCodeConfig.getPrefix() + codeKey;
        //将数据存入缓存
        redisCache.setCacheObject(cacheKey, codeStr, captchaCodeConfig.getTimeout(), TimeUnit.SECONDS);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            ImageIO.write(codeImg, captchaCodeConfig.getType(), baos);
        } catch (IOException e) {
            e.printStackTrace();
            return SaResult.error(e.getMessage());
        }
        String codePic = new String(Base64.getEncoder().encode(baos.toByteArray()));
        map.put("key", codeKey);
        map.put("code", codePic);
        return SaResult.ok().setMsg("验证码生成成功").setData(map);
    }

    public boolean checkCaptchaCode(String codeKey, String inputCode) {
        //构造缓存Key
        String cacheKey = captchaCodeConfig.getPrefix() + codeKey;
        //获取缓存Value
        String cacheValue = redisCache.getCacheObject(cacheKey);
        return Objects.nonNull(cacheValue) && cacheValue.equalsIgnoreCase(inputCode);
    }
}
