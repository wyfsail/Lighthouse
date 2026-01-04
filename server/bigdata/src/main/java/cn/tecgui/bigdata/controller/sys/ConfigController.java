package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import cn.tecgui.bigdata.service.sys.SysRoleService;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.service.sys.SysUserTypeService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sys/config")
@Tag(name = "系统配置")
public class ConfigController {

    private final SysRoleService sysRoleService;
    private final SysUserTypeService sysUserTypeService;
    private final SysUserExtraService sysUserExtraService;
    private final AppInfoUtils appInfoUtils;

    public ConfigController(SysRoleService sysRoleService, SysUserTypeService sysUserTypeService, SysUserExtraService sysUserExtraService, AppInfoUtils appInfoUtils) {
        this.sysRoleService = sysRoleService;
        this.sysUserTypeService = sysUserTypeService;
        this.sysUserExtraService = sysUserExtraService;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 获取角色列表。
     *
     * @return 返回一个包含所有角色的SaResult对象，如果成功则状态为ok，数据为角色列表；否则返回错误信息。
     */
    @OperationLog(type = LogTypeEnum.SYS, kind = OPerationEnum.SELECT, msg = "获取角色列表")
    @Operation(summary = "获取角色列表")
    @GetMapping("/role")
    public SaResult getRoleList() {
        return SaResult.ok().setData(sysRoleService.list());
    }

    /**
     * 获取用户类型列表。
     *
     * @return 返回一个包含所有用户类型的SaResult对象，如果成功则状态码为200，否则为其他错误码。
     */
    @OperationLog(type = LogTypeEnum.SYS, kind = OPerationEnum.SELECT, msg = "获取用户类型列表")
    @Operation(summary = "获取类型列表")
    @GetMapping("/type")
    public SaResult getTypeList() {
        return SaResult.ok().setData(sysUserTypeService.list());
    }

    /**
     * 获取用户概要信息列表
     */
    //fixme null报错
    @OperationLog(type = LogTypeEnum.SYS, kind = OPerationEnum.SELECT, msg = "获取用户概要信息列表")
    @Operation(summary = "获取用户概要信息列表")
    @GetMapping("/userList")
    public SaResult getUserList() throws JsonProcessingException {
        List<SysUserExtra> list = sysUserExtraService.list();
        List<NameValueVO> result = new ArrayList<>();
        for (SysUserExtra sysUserExtra : list) {
            UserInfoVO user = appInfoUtils.getUserInfo(String.valueOf(sysUserExtra.getUid()));
            if (user != null) {
                String name = user.getNickname();
                if (name == null || name.isEmpty()) {
                    name = user.getUsername();
                }
                if (name == null) {
                    name = "Unknown";
                }
                NameValueVO userNameUidVO = new NameValueVO(
                        name,
                        String.valueOf(sysUserExtra.getUid()));
                result.add(userNameUidVO);
            }
        }
        return SaResult.ok().setData(result);
    }
}
