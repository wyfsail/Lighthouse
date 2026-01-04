package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.sys.SysMenuVO;
import cn.tecgui.bigdata.entity.vo.sys.UserPublicInfoVO;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import cn.tecgui.bigdata.utils.ObjectUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/user")
@RestController
@SaCheckLogin
@Tag(name = "系统配置")
public class UserController {
    private final AppInfoUtils appInfoUtils;
    private final SysUserExtraService sysUserExtraService;
    private final SysMenuService sysMenuService;

    public UserController(AppInfoUtils appInfoUtils, SysUserExtraService sysUserExtraService, SysMenuService sysMenuService) {
        this.appInfoUtils = appInfoUtils;
        this.sysUserExtraService = sysUserExtraService;
        this.sysMenuService = sysMenuService;
    }

    @OperationLog(type = LogTypeEnum.USER, msg = "更新头像")
    @Operation(summary = "更新头像")
    @PostMapping("/updateAvatar")
    public SaResult updateAvatar(@RequestBody Map<String, String> params) {
        String avatar = params.get("avatar");
        if (avatar == null) {
            return SaResult.error("avatar为空");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("apiType", "updateUserData");
        map.put("uid", StpUtil.getLoginId());
        map.put("avatar", avatar);
        // 调用SSO更新接口
        Object resData = SaSsoUtil.getData("/sso/updateUserData", map);
        System.out.println("sso-server 返回的信息：" + resData);
        return SaResult.ok("更新成功");
    }

    /**
     * 获取用户菜单。
     *
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.USER, msg = "获取菜单")
    @Operation(summary = "获取目录")
    @GetMapping("/menu")
    public SaResult getMenu() {
        List<SysMenuVO> list = sysMenuService.selectMenuListByUserId(StpUtil.getLoginIdAsLong());
        return SaResult.ok().setData(list);
    }

    /**
     * 获取用户菜单。
     *
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.USER, msg = "获取公共用户信息")
    @Operation(summary = "获取用户公共信息")
    @GetMapping("/publicInfo")
    public SaResult getPublicInfo(String uid) throws JsonProcessingException {
        UserInfoVO userInfo = appInfoUtils.getUserInfo(uid);
        UserPublicInfoVO user = new UserPublicInfoVO();
        user.setAddress(userInfo.getAddress());
        user.setAvatar(userInfo.getAvatar());
        user.setEmail(userInfo.getEmail());
        user.setPhone(userInfo.getPhone());
        user.setNickname(userInfo.getNickname());
        user.setUid(String.valueOf(userInfo.getUid()));
        user.setUsername(userInfo.getUsername());
        user.setDescription(userInfo.getDescription());
        user.setAge(userInfo.getAge());
        user.setArea(userInfo.getArea());
        user.setSex(userInfo.getSex());
        return SaResult.ok().setData(user);
    }

    /**
     * 获取当前登录用户的信息。
     *
     * @return 返回一个包含用户信息的Map对象，其中包含apiType和loginId两个键值对。如果获取成功，会打印出"sso-server 返回的信息："以及返回的数据；否则抛出异常。
     */
    @SaCheckLogin
    @OperationLog(type = LogTypeEnum.SSO, msg = "获取用户信息")
    @Operation(summary = "用户信息")
    @GetMapping("/userinfo")
    public SaResult myInfo() throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("apiType", "userinfo");
        map.put("loginId", StpUtil.getLoginId());
        Object resData = SaSsoUtil.getData(map);
        System.out.println("sso-server 返回的信息：" + resData);
        ObjectMapper o = new ObjectMapper();
        SaResult temp = o.readValue((String) resData, SaResult.class);
        String json = o.writeValueAsString(temp.getData());
        UserInfo userInfo = o.readValue(json, UserInfo.class);
        sysUserExtraService.notExitSave(Long.valueOf(userInfo.getUid()));
        Map<String, Object> result = ObjectUtils.objectToMap(userInfo);
        String role = sysUserExtraService.selectRoleById(StpUtil.getLoginIdAsLong());
        String type = sysUserExtraService.selectTypeById(StpUtil.getLoginIdAsLong());
        result.put("type", type);
        result.put("role", role);
        result.put("id", String.valueOf(result.get("id")));
        return SaResult.ok().setData(result);
    }
}
