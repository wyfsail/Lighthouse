package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.config.SaSsoClientConfig;
import cn.dev33.satoken.sso.processor.SaSsoClientProcessor;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.domain.UserExtra;
import cn.tecgui.clientbigdata.entity.PageResult;
import cn.tecgui.clientbigdata.entity.UserInfo;
import cn.tecgui.clientbigdata.service.UserExtraService;
import cn.tecgui.clientbigdata.utils.ObjectUtils;
import com.dtflys.forest.Forest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Sa-Token-SSO Client端 Controller
 */
@RestController
@Tag(name="sso认证接口")
public class SsoController {
    private final UserExtraService userExtraService;

    public SsoController(UserExtraService userExtraService) {
        this.userExtraService = userExtraService;
    }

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
    @GetMapping("/sso/userinfo")
    public SaResult myInfo() throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("apiType", "userinfo");
        map.put("loginId", StpUtil.getLoginId());
        Object resData = SaSsoUtil.getData(map);
        System.out.println("sso-server 返回的信息：" + resData);
        ObjectMapper o=new ObjectMapper();
        SaResult temp=o.readValue((String)resData,SaResult.class);
        String json=o.writeValueAsString(temp.getData());
        UserInfo userInfo=o.readValue(json,UserInfo.class);
        userExtraService.notExitSave(Long.valueOf(userInfo.getUid()));
        Map<String, Object> result = ObjectUtils.objectToMap(userInfo);
        String role=userExtraService.selectRoleById(StpUtil.getLoginIdAsLong());
        String type=userExtraService.selectTypeById(StpUtil.getLoginIdAsLong());
        result.put("type",type);
        result.put("role",role);
        result.put("id",String.valueOf(result.get("id")));
        return SaResult.ok().setData(result);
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
