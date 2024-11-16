package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.entity.vo.sys.SysMenuVO;
import cn.tecgui.bigdata.entity.vo.sys.UserPublicInfoVO;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.UserInfoUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/user")
@RestController
@Tag(name = "系统配置")
public class UserController {
    private final UserInfoUtils userInfoUtils;
    private final SysUserExtraService sysUserExtraService;
    private final SysMenuService sysMenuService;

    public UserController(UserInfoUtils userInfoUtils, SysUserExtraService sysUserExtraService, SysMenuService sysMenuService) {
        this.userInfoUtils = userInfoUtils;
        this.sysUserExtraService = sysUserExtraService;
        this.sysMenuService = sysMenuService;
    }

    /**
     * 获取用户菜单。
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.USER,msg = "获取菜单")
    @Operation(summary = "获取目录")
    @GetMapping("/menu")
    public SaResult getMenu(){
        List<SysMenuVO> list=sysMenuService.selectMenuListByUserId(StpUtil.getLoginIdAsLong());
        return SaResult.ok().setData(list);
    }

    /**
     * 获取用户菜单。
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.USER,msg = "获取公共用户信息")
    @Operation(summary = "获取用户公共信息")
    @GetMapping("/publicInfo")
    public SaResult getPublicInfo(String uid) throws JsonProcessingException {
        UserInfo userInfo=userInfoUtils.getUserInfo(uid);
        UserPublicInfoVO user=new UserPublicInfoVO();
        user.setAddress(userInfo.getAddress());
        user.setAvatar(userInfo.getAvatar());
        user.setEmail(userInfo.getEmail());
        user.setPhone(userInfo.getPhone());
        user.setNickname(userInfo.getNickName());
        user.setUid(userInfo.getUid());
        user.setUsername(userInfo.getUserName());
        user.setDescription(userInfo.getDescription());
        user.setAge(userInfo.getAge());
        user.setArea(userInfo.getArea());
        user.setSex(userInfo.getSex());
        return SaResult.ok().setData(user);
    }
}
