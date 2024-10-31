package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.model.SaCheckTicketResult;
import cn.dev33.satoken.sso.processor.SaSsoClientProcessor;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sso")
@Tag(name = "身份接口")
public class AuthController {

    /**
     * 检查用户是否登录。
     * @return 如果用户已登录，返回true；否则返回false。
     */
    @Operation(summary = "检查用户是否登录")
    @GetMapping("/isLogin")
    public Object isLogin() {
        return SaResult.data(StpUtil.isLogin());
    }

    /**
     * 获取SSO认证URL。
     * @param clientLoginUrl 客户端登录URL。
     * @return 返回服务器认证URL，封装在SaResult对象中。
     */
    @Operation(summary = "返回sso地址")
    @GetMapping("/getSsoAuthUrl")
    public SaResult getSsoAuthUrl(String clientLoginUrl) {
        String serverAuthUrl = SaSsoUtil.buildServerAuthUrl(clientLoginUrl, "");
        return SaResult.data(serverAuthUrl);
    }

    /**
     * 通过票据进行登录。
     * @param ticket 需要验证的票据。
     * @return 如果票据有效，返回登录结果和token值；否则抛出异常。
     */
    @Operation(summary = "通过ticket进行登录")
    @GetMapping("/doLoginByTicket")
    public SaResult doLoginByTicket(String ticket) {
        SaCheckTicketResult ctr = SaSsoClientProcessor.instance.checkTicket(ticket, "/sso/doLoginByTicket");
        StpUtil.login(ctr.loginId, ctr.remainSessionTimeout);
        return SaResult.data(StpUtil.getTokenValue());
    }

    /**
     * 处理异常。
     * @param e 需要处理的异常。
     * @return 返回一个包含错误信息的SaResult对象。
     */
    @ExceptionHandler
    public SaResult handlerException(Exception e) {
        e.printStackTrace();
        return SaResult.error(e.getMessage());
    }
}