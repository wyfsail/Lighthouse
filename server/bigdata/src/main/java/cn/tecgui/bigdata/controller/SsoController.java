package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.sso.config.SaSsoClientConfig;
import cn.dev33.satoken.sso.model.SaCheckTicketResult;
import cn.dev33.satoken.sso.processor.SaSsoClientProcessor;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.ObjectUtils;
import com.dtflys.forest.Forest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Sa-Token-SSO Client端 Controller
 */
@RestController
@Tag(name="sso认证接口")
public class SsoController {
    private final SysUserExtraService sysUserExtraService;

    public SsoController(SysUserExtraService sysUserExtraService) {
        this.sysUserExtraService = sysUserExtraService;
    }

    /**
     * 检查用户是否登录。
     * @return 如果用户已登录，返回true；否则返回false。
     */
    @SaIgnore
    @OperationLog(type = LogTypeEnum.SSO,msg = "检查登录状态")
    @Operation(summary = "检查用户是否登录")
    @GetMapping("/sso/isLogin")
    public Object isLogin() {
        return SaResult.data(StpUtil.isLogin());
    }

    /**
     * 获取SSO认证URL。
     * @param clientLoginUrl 客户端登录URL。
     * @return 返回服务器认证URL，封装在SaResult对象中。
     */
    @OperationLog(type = LogTypeEnum.SSO,msg = "获取SSO地址")
    @Operation(summary = "获取sso地址")
    @GetMapping("/sso/getSsoAuthUrl")
    public SaResult getSsoAuthUrl(String clientLoginUrl) {
        String serverAuthUrl = SaSsoUtil.buildServerAuthUrl(clientLoginUrl, "");
        return SaResult.data(serverAuthUrl);
    }

    /**
     * 通过票据进行登录。
     * @param ticket 需要验证的票据。
     * @return 如果票据有效，返回登录结果和token值；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.SSO,msg = "ticket登录")
    @Operation(summary = "通过ticket进行登录")
    @GetMapping("/sso/doLoginByTicket")
    public SaResult doLoginByTicket(String ticket) {
        SaCheckTicketResult ctr = SaSsoClientProcessor.instance.checkTicket(ticket, "/sso/doLoginByTicket");
        StpUtil.login(ctr.loginId, ctr.remainSessionTimeout);
        return SaResult.data(StpUtil.getTokenValue());
    }

    /**
     * 处理SSO请求。
     * @return 返回SaSsoClientProcessor实例的dister方法的结果。
     */
    @OperationLog(type = LogTypeEnum.SSO,msg = "SSO相关操作")
    @Operation(summary = "SSO")
    @RequestMapping(value = "/sso/*",method = {RequestMethod.GET,RequestMethod.POST})
    public Object ssoRequest() {
        return SaSsoClientProcessor.instance.dister();
    }

    /**
     * 获取当前登录用户的信息。
     * @return 返回一个包含用户信息的Map对象，其中包含apiType和loginId两个键值对。如果获取成功，会打印出"sso-server 返回的信息："以及返回的数据；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.SSO,msg = "获取用户信息")
    @Operation(summary = "用户信息")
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
        sysUserExtraService.notExitSave(Long.valueOf(userInfo.getUid()));
        Map<String, Object> result = ObjectUtils.objectToMap(userInfo);
        String role= sysUserExtraService.selectRoleById(StpUtil.getLoginIdAsLong());
        String type= sysUserExtraService.selectTypeById(StpUtil.getLoginIdAsLong());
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
