package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.entity.UserInfo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/sys")
@RestController
public class UserController {

    @GetMapping("/userInfoList")
    public SaResult getUserList(int current,int size) throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("current", current);
        map.put("size", size);
        map.put("loginId", StpUtil.getLoginId());
        map.put("cn-tecgui", StpUtil.getTokenValue());
        Object resData = SaSsoUtil.getData("/user/userInfoList", map);
        System.out.println("sso-server 返回的信息：" + resData);
        ObjectMapper o=new ObjectMapper();
        SaResult temp=o.readValue((String)resData,SaResult.class);
        Page<UserInfo> userInfo=(Page<UserInfo>) temp.getData();
        return SaResult.ok().setData(userInfo);
    }
}
