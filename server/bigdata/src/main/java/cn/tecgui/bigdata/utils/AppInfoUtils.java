package cn.tecgui.bigdata.utils;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.service.app.AppPagesService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
public class AppInfoUtils {
    private final RedisUtils redisUtils;
    private final AppPagesService appPagesService;

    public AppInfoUtils(RedisUtils redisUtils, AppPagesService appPagesService) {
        this.redisUtils = redisUtils;
        this.appPagesService = appPagesService;
    }

    /**
     * 获取用户信息。
     * @param uid 用户的唯一标识符。
     * @return 返回一个UserInfo对象，包含了用户的详细信息。
     * @throws JsonProcessingException 当处理JSON数据时发生错误，会抛出此异常。
     */
    public UserInfo getUserInfo(String uid) throws JsonProcessingException {
        //传递参数
        Map<String, Object> map = new HashMap<>();
        //尝试从缓存中获取
        String json = redisUtils.get("cache:info:" + uid);
        //创建ObjectMapper对象
        ObjectMapper om = new ObjectMapper();
        //创建map临时保存信息
        Map<String, Object> userInfo = new HashMap<>();
        //获取缓存失败
        if (json == null) {
            //构建参数
            map.put("uid", uid);
            map.put("cn-tecgui", StpUtil.getTokenValue());
            //发起SSO请求
            Object resData = SaSsoUtil.getData("/sso/getUserData", map);
            //结果转换
            SaResult temp = om.readValue((String) resData, SaResult.class);
            //读取data
            json = om.writeValueAsString(temp.getData());
            //强制转换
            userInfo = om.readValue((String) json, Map.class);
            //设置过期时间
            long timeout = 1;
            //放入缓存
            redisUtils.setEx("cache:info:" + uid, json, timeout, TimeUnit.HOURS);
        } else {
            //获取缓存成功，强制转换
            userInfo = om.readValue((String) json, Map.class);
        }
        UserInfo user=new UserInfo();
        user.setAddress(String.valueOf(userInfo.get("address")));
        user.setAvatar(String.valueOf(userInfo.get("avatar")));
        user.setEmail(String.valueOf(userInfo.get("email")));
        user.setPhone(String.valueOf(userInfo.get("phone")));
        user.setNickName(String.valueOf(userInfo.get("nickName")));
        user.setUid(String.valueOf(userInfo.get("id")));
        user.setUserName(String.valueOf(userInfo.get("userName")));
        user.setDescription(String.valueOf(userInfo.get("description")));
        user.setAge(Integer.valueOf(String.valueOf(userInfo.get("age"))));
        user.setArea(String.valueOf(userInfo.get("area")));
        user.setSex(String.valueOf(userInfo.get("sex")));
        return user;
    }

    /**
     * 获取指定用户的应用页面。
     * @param uid 需要查询的用户的唯一标识符。
     * @return 如果找到该用户，返回其应用页面；否则抛出异常。
     */
    public AppPages getAppPages(String uid) {
        return appPagesService.getById(uid);
    }
}
