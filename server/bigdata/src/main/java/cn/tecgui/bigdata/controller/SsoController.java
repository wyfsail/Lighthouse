package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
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
@SaIgnore
public class SsoController {

    /**
     * 检查用户是否登录。
     * @return 如果用户已登录，返回true；否则返回false。
     */
    @SaIgnore
    @Operation(summary = "检查用户是否登录")
    @GetMapping("/sso/isLogin")
    public Object isLogin() {
        Map<String, Object> result = new HashMap<>();
        if(StpUtil.isLogin()) {
            result.put("isLogin", true);
            result.put("uid",StpUtil.getLoginId());
        }else{
            result.put("isLogin", false);
        }
        return SaResult.ok().setData(result);
    }

    /**
     * 获取SSO认证URL。
     * @param clientLoginUrl 客户端登录URL。
     * @return 返回服务器认证URL，封装在SaResult对象中。
     */
    @SaIgnore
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
    @SaIgnore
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
    @SaIgnore
    @Operation(summary = "SSO")
    @RequestMapping(value = "/sso/*",method = {RequestMethod.GET,RequestMethod.POST})
    public Object ssoRequest() {
        return SaSsoClientProcessor.instance.dister();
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
