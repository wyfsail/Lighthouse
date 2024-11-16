package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.entity.PageResult;
import cn.tecgui.bigdata.entity.vo.sys.UserUpdateRoleVo;
import cn.tecgui.bigdata.entity.vo.sys.UserUpdateTypeVo;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import cn.tecgui.bigdata.service.sys.SysRoleService;
import cn.tecgui.bigdata.service.sys.SysUserTypeService;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.ObjectUtils;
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

    private final SysMenuService sysMenuService;
    private final SysRoleService sysRoleService;
    private final SysUserTypeService sysUserTypeService;
    private final SysUserExtraService sysUserExtraService;

    public SysUserController(SysMenuService sysMenuService, SysRoleService sysRoleService, SysUserTypeService sysUserTypeService, SysUserExtraService sysUserExtraService) {
        this.sysMenuService = sysMenuService;
        this.sysRoleService = sysRoleService;
        this.sysUserTypeService = sysUserTypeService;
        this.sysUserExtraService = sysUserExtraService;
    }


    /**
     * 获取用户信息列表。
     * @param current 当前页码。
     * @param size 每页显示的记录数。
     * @return 返回一个包含用户信息的SaResult对象，如果成功，则数据字段包含用户信息列表；否则抛出JsonProcessingException异常。
     */
    @OperationLog(type = LogTypeEnum.SYS,msg = "获取用户列表",kind = OPerationEnum.SELECT)
    @Operation(summary = "获取用户列表")
    @GetMapping("/infoList")
    public SaResult getUserList(int current,int size) throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("current", current);
        map.put("size", size);
        map.put("loginId", StpUtil.getLoginId());
        map.put("cn-tecgui", StpUtil.getTokenValue());
        Object resData = SaSsoUtil.getData("/user/userInfoList", map);
        ObjectMapper o=new ObjectMapper();
        SaResult temp=o.readValue((String)resData,SaResult.class);
        String json=o.writeValueAsString(temp.getData());
        //结果转换
        PageResult<Object> userInfo=o.readValue(json,PageResult.class);
        PageResult<Map<String,Object>> pageResult=new PageResult<>();
        pageResult.setTotal(userInfo.getTotal());
        pageResult.setCurrent(userInfo.getCurrent());
        pageResult.setSize(userInfo.getSize());
        pageResult.setRecords(new ArrayList<>());
        //插入额外数据
        List<Long> idList=new ArrayList<>();
        for (Object user:userInfo.getRecords()){
            Map<String,Object> t= ObjectUtils.objectToMap(user);
            idList.add((long)t.get("uid"));
        }
        List<Map<String,Object>> userExtraList= sysUserExtraService.selectListByIds(idList);
        for (Object user:userInfo.getRecords()){
            for(Map<String,Object> userExtra:userExtraList){
                Map<String,Object> t=ObjectUtils.objectToMap(user);
                if(t.get("uid").equals(userExtra.get("uid"))){
                    t.put("uid",String.valueOf(t.get("uid")));
                    t.put("role",userExtra.get("role"));
                    t.put("type",userExtra.get("type"));
                    pageResult.getRecords().add(t);
                }
            }
        }
        return SaResult.ok().setData(pageResult);
    }

    /**
     * 更新用户角色
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @Operation(summary = "更新角色")
    @OperationLog(type = LogTypeEnum.SSO,msg = "更新角色",kind = OPerationEnum.UPDATE)
    @PostMapping("/updateRole")
    public SaResult updateUserRole(@RequestBody UserUpdateRoleVo user) {
        if(user.getUserId().isEmpty()){
            return SaResult.error("userId为空");
        }
        if(user.getRoleId().isEmpty()){
            return SaResult.error("角色为空");
        }
        if(sysUserExtraService.updateRoleByUid(user.getUserId(),user.getRoleId())>0){
            return SaResult.ok("更新成功");
        }else{
            return SaResult.error("更新失败");
        }
    }

    /**
     * 更新用户类型。
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.SYS,msg = "更新类型",kind = OPerationEnum.UPDATE)
    @Operation(summary = "更新类型")
    @PostMapping("/updateType")
    public SaResult updateUserType(@RequestBody UserUpdateTypeVo user) {
        if(user.getUserId().isEmpty()){
            return SaResult.error("userId为空");
        }
        if(user.getTypeId().isEmpty()){
            return SaResult.error("typeId为空");
        }
        if(sysUserExtraService.updateTypeByUid(user.getUserId(),user.getTypeId())>0){
            return SaResult.ok("更新成功");
        }else{
            return SaResult.error("更新失败");
        }
    }
}
