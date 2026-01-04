package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.entity.PageResult;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.sys.UserDetailVo;
import cn.tecgui.bigdata.entity.vo.sys.UserUpdateRoleVo;
import cn.tecgui.bigdata.entity.vo.sys.UserUpdateTypeVo;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import cn.tecgui.bigdata.utils.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sys/user")
@Tag(name = "系统用户管理")
public class SysUserController {

    private final SysUserExtraService sysUserExtraService;
    private final AppInfoUtils appInfoUtils;

    public SysUserController(SysUserExtraService sysUserExtraService, AppInfoUtils appInfoUtils) {
        this.sysUserExtraService = sysUserExtraService;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 获取用户信息列表。
     *
     * @param current 当前页码。
     * @param size    每页显示的记录数。
     * @return 返回一个包含用户信息的SaResult对象，如果成功，则数据字段包含用户信息列表；否则抛出JsonProcessingException异常。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取用户列表", kind = OPerationEnum.SELECT)
    @Operation(summary = "获取用户列表")
    @GetMapping("/infoList")
    public SaResult getUserList(int current, int size) throws JsonProcessingException {
        if (current <= 0 || size <= 0) {
            return SaResult.error("分页参数错误");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("current", current);
        map.put("size", size);
        map.put("loginId", StpUtil.getLoginId());
        map.put(StpUtil.getTokenName(), StpUtil.getTokenValue());
        
        Page<SysUserExtra> params=new Page<>(current, size);
        Page<SysUserExtra> temp=sysUserExtraService.page(params);
        Page<UserDetailVo> result=new Page<>();
        result.setRecords(new ArrayList<>());
        for (SysUserExtra sysUserExtra : temp.getRecords()) {
            UserInfoVO userInfo=appInfoUtils.getUserInfo(String.valueOf(sysUserExtra.getUid()));
            UserDetailVo userDetailVo=new UserDetailVo(userInfo, sysUserExtra.getUserType(), sysUserExtra.getUserRole());
            result.getRecords().add(userDetailVo);
        }
        result.setTotal(temp.getTotal());
        result.setSize(temp.getSize());
        result.setCurrent(temp.getCurrent());
        return SaResult.ok().setData(result);
    }

    /**
     * 更新用户角色
     *
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @Operation(summary = "更新角色")
    @OperationLog(type = LogTypeEnum.SSO, msg = "更新角色", kind = OPerationEnum.UPDATE)
    @PostMapping("/updateRole")
    public SaResult updateUserRole(@RequestBody UserUpdateRoleVo user) {
        if (user.getUserId().isEmpty()) {
            return SaResult.error("userId为空");
        }
        if (user.getRoleId().isEmpty()) {
            return SaResult.error("角色为空");
        }
        if (sysUserExtraService.updateRoleByUid(user.getUserId(), user.getRoleId()) > 0) {
            return SaResult.ok("更新成功");
        } else {
            return SaResult.error("更新失败");
        }
    }

    /**
     * 更新用户类型。
     *
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "更新类型", kind = OPerationEnum.UPDATE)
    @Operation(summary = "更新类型")
    @PostMapping("/updateType")
    public SaResult updateUserType(@RequestBody UserUpdateTypeVo user) {
        if (user.getUserId().isEmpty()) {
            return SaResult.error("userId为空");
        }
        if (user.getTypeId().isEmpty()) {
            return SaResult.error("typeId为空");
        }
        if (sysUserExtraService.updateTypeByUid(user.getUserId(), user.getTypeId()) > 0) {
            return SaResult.ok("更新成功");
        } else {
            return SaResult.error("更新失败");
        }
    }

    /**
     * 删除用户
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "删除用户", kind = OPerationEnum.DELETE)
    @Operation(summary = "删除用户")
    @PostMapping("/delete")
    public SaResult deleteUser(@RequestBody Map<String, String> params) {
        String uid = params.get("uid");
        if (uid == null || uid.isEmpty()) {
            return SaResult.error("uid为空");
        }
        // 这里只是删除了 user_extra 表的记录，实际生产环境可能需要级联删除或软删除
        if (sysUserExtraService.removeById(uid)) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }
}
