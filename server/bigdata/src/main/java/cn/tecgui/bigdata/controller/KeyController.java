package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.http.HttpRequest;
import cn.tecgui.bigdata.entity.vo.KeyVO;
import cn.tecgui.bigdata.entity.vo.RequestData;
import cn.tecgui.bigdata.utils.RedisUtils;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/key")
public class KeyController {

    private final RedisUtils redisUtils;

    public KeyController(RedisUtils redisUtils) {
        this.redisUtils = redisUtils;
    }

    @SaIgnore
    @PutMapping("/put")
    public SaResult put(@RequestBody KeyVO data,HttpServletRequest request) {
        HttpSession session= request.getSession();
        String value = (String) session.getAttribute("app-key");
        System.out.println("data:"+data);
        if (value == null) {
            String uuid= UUID.randomUUID().toString().replaceAll("-", "");
            session.setAttribute("app-key", uuid);
            redisUtils.setEx("key:"+uuid,data.getKey(),1, TimeUnit.DAYS);
            return SaResult.get(200,"set session",null);
        }else{
            session.setAttribute("app-key", value);
            redisUtils.setEx("key:"+value,data.getKey(),1, TimeUnit.DAYS);
            return SaResult.get(200,"session is not exit",null);
        }
    }
}
