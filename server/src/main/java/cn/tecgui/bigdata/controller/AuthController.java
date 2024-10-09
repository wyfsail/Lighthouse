package cn.tecgui.bigdata.controller;

import cn.tecgui.bigdata.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @date 2024-10-9
 * @description 身份操作接口
 * @author lulin
 */
@RestController
@RequestMapping("/auth")
@Tag(name = "身份操作")
public class AuthController {

    /**
     * @date 2024-10-9
     * @description 登录接口
     * @author lulin
     * @return Result
     */
    @Operation(summary = "登录接口")
    @Parameters({
            @Parameter(name = "username", description = "账号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "password", description = "密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "captcha", description = "验证码", required = true, in = ParameterIn.QUERY)
    })
    @PostMapping("/login")
    public Result login(@RequestParam("username") String username, @RequestParam("password") String password) {
        return Result.ok();
    }

    /**
     * @date 2024-10-9
     * @description 注册接口
     * @author lulin
     */
    @Operation(summary = "注册接口")
    @Parameters({
            @Parameter(name = "username", description = "账号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "password", description = "密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "email", description = "邮箱", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "captcha", description = "验证码", required = true, in = ParameterIn.QUERY)
    })
    @PostMapping("/sign")
    public String sign(@RequestParam("username") String username, @RequestParam("password") String password, @RequestParam("email") String email, @RequestParam("captcha") String captcha) {
        return "success";
    }
}
