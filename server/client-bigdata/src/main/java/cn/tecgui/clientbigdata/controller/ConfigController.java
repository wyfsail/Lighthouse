package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.service.SysRoleService;
import cn.tecgui.clientbigdata.service.SysUserTypeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sys/config")
@Tag(name="系统配置")
public class ConfigController {

    private final SysRoleService sysRoleService;
    private final SysUserTypeService sysUserTypeService;

    public ConfigController(SysRoleService sysRoleService, SysUserTypeService sysUserTypeService) {
        this.sysRoleService = sysRoleService;
        this.sysUserTypeService = sysUserTypeService;
    }

    /**
     * 获取角色列表。
     * @return 返回一个包含所有角色的SaResult对象，如果成功则状态为ok，数据为角色列表；否则返回错误信息。
     */
    @GetMapping("/role")
    public SaResult getRoleList() {
        return SaResult.ok().setData(sysRoleService.list());
    }

    /**
     * 获取用户类型列表。
     * @return 返回一个包含所有用户类型的SaResult对象，如果成功则状态码为200，否则为其他错误码。
     */
    @GetMapping("/type")
    public SaResult getTypeList() {
        return SaResult.ok().setData(sysUserTypeService.list());
    }
}
