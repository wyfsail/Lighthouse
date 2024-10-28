package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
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
     * @description 注册
     * @param name
     * @param pwd
     * @return SaResult
     */
    @SaIgnore
    @PostMapping("/sign")
    public SaResult sign(String name, String pwd) {
        SysUser sysUser=new SysUser(name,pwd);
        return sysUserService.insertUser(sysUser);
    }

    /**
     * @description 更新用户信息
     * @param user
     * @return SaResult
     */
    @PostMapping("/updateUserInfo")
    public SaResult updateUserInfo(SysUser user) {
        return sysUserService.updateUserInfo(user);
    }

    /**
     * @description 更新用户头像
     * @param image
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/updateUserAvatar")
    public SaResult updateUserAvatar(@RequestParam("image") MultipartFile image, HttpServletRequest request) throws IOException {
        FileResult result=fileUploadService.fileUpload(image,request);
        sysUserService.updateUserAvatar(StpUtil.getLoginIdAsLong(),(String) result.getData().get("url"));
        return SaResult.ok().setData(result);
    }

    /**
     * 服务列表
     * @return
     */
    @SaIgnore
    @GetMapping("/servers")
    public SaResult servers() {
        List<SysClient> list=sysClientService.selectList();
        for (int i = 0; i < list.size(); i++) {
            SysClient sysClient=list.get(i);
            sysClient.setUrl("/sso/auth?redirect="+sysClient.getUrl()+"&clientId="+sysClient.getClientId()+"&back="+sysClient.getUrl());
            list.set(i,sysClient);
        }
        return SaResult.ok().setData(list);
    }

    /**
     * @description 获取用户信息
     * @return
     */
    @GetMapping("/getUserInfo")
    public SaResult ssoGetUserInfo() {
        return SaResult.get(200,"success",sysUserService.selectUserByUserUid(StpUtil.getLoginIdAsLong()));
    }

    /**
     * @description 获取验证码
     * @param data
     * @param request
     * @return
     */
    @GetMapping("/captcha/get") // 获取图片
    public SaResult get(CaptchaVO data, HttpServletRequest request) {
        assert request.getRemoteHost()!=null;
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.get(data));
    }

    /**
     * @description 校验验证码
     * @param data
     * @param request
     * @return
     */
    @PostMapping("/captcha/check")
    public SaResult check(CaptchaVO data, HttpServletRequest request) {
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.check(data));
    }

    /**
     * @description 获取目录
     * @return
     */
    @GetMapping("/sys/menu")
    public SaResult getMenu() {
        QueryWrapper<AuthUserMenu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role",StpUtil.getRoleList().get(0));
        List<AuthUserMenu> list=authUserMenuService.list(queryWrapper);
        return SaResult.ok().setData(list);
    }

    /**
     * @description 获取角色
     * @return
     */
    @GetMapping("/sys/role")
    public SaResult getRole() {
        QueryWrapper<AuthUserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", StpUtil.getLoginIdAsLong());
        List<AuthUserRole> list=authUserRoleService.list();
        List<String> res=new ArrayList<>();
        for(AuthUserRole authUserRole:list){
            res.add(authUserRole.getRole());
        }
        return SaResult.ok().setData(res);
    }

    /**
     * @description 获取唯一标识
     * @param request
     * @return
     */
    public static final String getRemoteId(HttpServletRequest request) {
        String xfwd = request.getHeader("X-Forwarded-For");
        String ip = getRemoteIpFromXfwd(xfwd);
        String ua = request.getHeader("user-agent");
        if (StringUtils.isNotBlank(ip)) {
            return ip + ua;
        }
        return request.getRemoteAddr() + ua;
    }

    /**
     * @description 获取密钥
     * @param xfwd
     * @return
     */
    private static String getRemoteIpFromXfwd(String xfwd) {
        if (StringUtils.isNotBlank(xfwd)) {
            String[] ipList = xfwd.split(",");
            return StringUtils.trim(ipList[0]);
        }
        return null;
    }

}
