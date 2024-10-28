package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.config.SaSsoClientConfig;
import cn.dev33.satoken.sso.processor.SaSsoClientProcessor;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import com.dtflys.forest.Forest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Sa-Token-SSO Client端 Controller
 */
@RestController
public class SsoController {
    /**
     * 处理SSO请求。
     * @return 返回SaSsoClientProcessor实例的dister方法的结果。
     */
    @RequestMapping("/sso/*")
    public Object ssoRequest() {
        return SaSsoClientProcessor.instance.dister();
    }

    /**
     * 获取当前登录用户的信息。
     * @return 返回一个包含用户信息的Map对象，其中包含apiType和loginId两个键值对。如果获取成功，会打印出"sso-server 返回的信息："以及返回的数据；否则抛出异常。
     */
    @RequestMapping("/sso/userinfo")
    public Object myInfo() {
        Map<String, Object> map = new HashMap<>();
        map.put("apiType", "userinfo");
        map.put("loginId", StpUtil.getLoginId());
        Object resData = SaSsoUtil.getData(map);
        System.out.println("sso-server 返回的信息：" + resData);
        return resData;
    }

    /**
     * 配置单点登录（SSO）客户端。
     * @param ssoClient 需要配置的SSO客户端对象。
     */
    @Autowired
    private void configSso(SaSsoClientConfig ssoClient) {
        ssoClient.sendHttp = url -> {
            System.out.println("------ 发起请求：" + url);
            String resStr = Forest.get(url).executeAsString();
            System.out.println("------ 请求结果：" + resStr);
            return resStr;
        };
    }
}
