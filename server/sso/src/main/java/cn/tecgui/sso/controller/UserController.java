package cn.tecgui.sso.controller;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.service.SysUserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private final SysUserService sysUserService;

    public UserController(SysUserService sysUserService) {
        this.sysUserService = sysUserService;
    }

    /**
     * 获取用户信息列表。
     *
     * @param current 当前页码。
     * @param size    每页显示的记录数。
     * @return 返回一个包含用户信息的分页结果，如果成功则返回SaResult.ok()并设置数据为list，否则返回错误信息。
     */
    @GetMapping("/userInfoList")
    public SaResult getUserInfoList(int current, int size) {
        Page<SysUser> sysUserPage = new Page<>(current, size);
        Page<SysUser> list = sysUserService.page(sysUserPage, new QueryWrapper<SysUser>());
        return SaResult.ok().setData(list);
    }
}
