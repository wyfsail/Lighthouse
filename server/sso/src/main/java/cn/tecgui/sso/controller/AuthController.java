package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.Snowflake;
import cn.tecgui.sso.domain.AuthUserMenu;
import cn.tecgui.sso.domain.AuthUserRole;
import cn.tecgui.sso.domain.SysClient;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.service.AuthUserMenuService;
import cn.tecgui.sso.service.AuthUserRoleService;
import cn.tecgui.sso.service.SysClientService;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.file.FileResult;
import cn.tecgui.sso.utils.file.FileUploadService;
import com.anji.captcha.model.vo.CaptchaVO;
import com.anji.captcha.service.CaptchaService;
import com.anji.captcha.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @description 用户操作相关
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final SysUserService sysUserService;
    private final SysClientService sysClientService;
    private final CaptchaService captchaService;
    private final AuthUserRoleService authUserRoleService;
    private final AuthUserMenuService authUserMenuService;
    private final FileUploadService fileUploadService;

    public AuthController(SysUserService sysUserService, SysClientService sysClientService, CaptchaService captchaService, AuthUserRoleService authUserRoleService, AuthUserMenuService authUserMenuService, FileUploadService fileUploadService) {
        this.sysUserService = sysUserService;
        this.sysClientService = sysClientService;
        this.captchaService = captchaService;
        this.authUserRoleService = authUserRoleService;
        this.authUserMenuService = authUserMenuService;
        this.fileUploadService = fileUploadService;
    }

    /**
     * 用户注册接口。
     *
     * @param name 用户名。
     * @param pwd  密码。
     * @return 如果注册成功，返回注册结果；否则抛出异常。
     */
    @SaIgnore
    @PostMapping("/sign")
    public SaResult sign(String name, String pwd) {
        if(name == null || "".equals(name)) {
            return SaResult.error("用户名为空");
        }
        if(pwd == null || "".equals(pwd)) {
            return SaResult.error("密码为空");
        }
        long uid=new Snowflake().nextId();
        SysUser sysUser = new SysUser(uid,name, pwd);
        StpUtil.login(uid);
        return sysUserService.insertUser(sysUser,uid);
    }

    /**
     * 更新用户信息。
     *
     * @param user 需要更新的用户信息。
     * @return 如果更新成功，返回操作结果；否则抛出异常。
     */
    @PostMapping("/updateUserInfo")
    public SaResult updateUserInfo(SysUser user) {
        return sysUserService.updateUserInfo(user);
    }

    /**
     * 更新用户头像。
     *
     * @param image   需要上传的头像图片，类型为MultipartFile。
     * @param request HttpServletRequest对象，用于获取请求信息。
     * @return 如果操作成功，返回包含文件上传结果的SaResult对象；否则抛出IOException异常。
     */
    @PostMapping("/updateUserAvatar")
    public SaResult updateUserAvatar(@RequestParam("image") MultipartFile image, HttpServletRequest request) throws IOException {
        FileResult result = fileUploadService.fileUpload(image, request);
        sysUserService.updateUserAvatar(StpUtil.getLoginIdAsLong(), (String) result.getData().get("url"));
        return SaResult.ok().setData(result);
    }

    /**
     * 获取服务器列表。
     *
     * @return 返回一个包含所有服务器信息的SaResult对象，每个服务器信息包括url、clientId和back等字段。
     */
    @SaIgnore
    @GetMapping("/servers")
    public SaResult servers() {
        List<SysClient> list = sysClientService.selectList();
        for (int i = 0; i < list.size(); i++) {
            SysClient sysClient = list.get(i);
            sysClient.setUrl("/sso/auth?redirect=" + sysClient.getUrl() + "&clientId=" + sysClient.getClientId() + "&back=" + sysClient.getUrl());
            list.set(i, sysClient);
        }
        return SaResult.ok().setData(list);
    }

    /**
     * 获取用户信息。
     *
     * @return SaResult 返回一个包含状态码、消息和用户信息的SaResult对象，其中状态码为200表示成功，消息为"success"，用户信息通过sysUserService.selectUserByUserUid(StpUtil.getLoginIdAsLong())获取。
     */
    @GetMapping("/getUserInfo")
    public SaResult ssoGetUserInfo() {
        return SaResult.get(200, "success", sysUserService.selectUserByUserUid(StpUtil.getLoginIdAsLong()));
    }

    /**
     * 获取验证码图片。
     *
     * @param data    包含验证码信息的CaptchaVO对象。
     * @param request HttpServletRequest对象，用于获取远程主机信息。
     * @return 返回一个SaResult对象，其中包含了验证码图片的数据。
     */
    @GetMapping("/captcha/get") // 获取图片
    public SaResult get(CaptchaVO data, HttpServletRequest request) {
        assert request.getRemoteHost() != null;
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.get(data));
    }

    /**
     * 检查验证码。
     *
     * @param data    包含验证码信息的CaptchaVO对象。
     * @param request HttpServletRequest对象，用于获取浏览器信息。
     * @return 如果验证码正确，返回SaResult.ok()；否则返回错误信息。
     */
    @PostMapping("/captcha/check")
    public SaResult check(CaptchaVO data, HttpServletRequest request) {
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.check(data));
    }

    /**
     * 获取系统菜单。
     *
     * @return 返回一个包含系统菜单的SaResult对象，如果查询成功，则在SaResult对象中设置数据；否则返回错误信息。
     */
    @GetMapping("/sys/menu")
    public SaResult getMenu() {
        QueryWrapper<AuthUserMenu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role", StpUtil.getRoleList().get(0));
        List<AuthUserMenu> list = authUserMenuService.list(queryWrapper);
        return SaResult.ok().setData(list);
    }

    /**
     * 获取当前登录用户的角色信息。
     *
     * @return 返回一个包含所有角色信息的SaResult对象，如果查询成功，则在SaResult的data字段中返回一个字符串列表，每个字符串代表一个角色；否则返回错误信息。
     */
    @GetMapping("/sys/role")
    public SaResult getRole() {
        QueryWrapper<AuthUserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", StpUtil.getLoginIdAsLong());
        List<AuthUserRole> list = authUserRoleService.list();
        List<String> res = new ArrayList<>();
        for (AuthUserRole authUserRole : list) {
            res.add(authUserRole.getRole());
        }
        return SaResult.ok().setData(res);
    }

    /**
     * 获取远程用户的ID。
     *
     * @param request HttpServletRequest对象，包含了客户端请求的所有信息。
     * @return 如果"X-Forwarded-For"头部存在且不为空，返回该头部的值和"user-agent"头部的值的组合；否则返回远程地址和"user-agent"头部的值的组合。
     */
    public static String getRemoteId(HttpServletRequest request) {
        String xfwd = request.getHeader("X-Forwarded-For");
        String ip = getRemoteIpFromXfwd(xfwd);
        String ua = request.getHeader("user-agent");
        if (StringUtils.isNotBlank(ip)) {
            return ip + ua;
        }
        return request.getRemoteAddr() + ua;
    }

    /**
     * 从Xfwd中获取远程IP地址。
     *
     * @param xfwd 包含多个IP地址的字符串，IP地址之间用逗号分隔。
     * @return 如果xfwd不为空且包含至少一个IP地址，返回第一个IP地址；否则返回null。
     */
    private static String getRemoteIpFromXfwd(String xfwd) {
        if (StringUtils.isNotBlank(xfwd)) {
            String[] ipList = xfwd.split(",");
            return StringUtils.trim(ipList[0]);
        }
        return null;
    }
}
