package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.domain.SysMenu;
import cn.tecgui.clientbigdata.domain.SysRole;
import cn.tecgui.clientbigdata.domain.SysUserType;
import cn.tecgui.clientbigdata.entity.PageResult;
import cn.tecgui.clientbigdata.entity.vo.SysMenuVO;
import cn.tecgui.clientbigdata.service.SysMenuService;
import cn.tecgui.clientbigdata.service.SysRoleService;
import cn.tecgui.clientbigdata.service.SysUserTypeService;
import cn.tecgui.clientbigdata.service.UserExtraService;
import cn.tecgui.clientbigdata.utils.ObjectUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/sys")
@RestController
public class UserController {
    private final UserExtraService userExtraService;
    private final SysRoleService sysRoleService;
    private final SysUserTypeService sysUserTypeService;
    private final SysMenuService sysMenuService;

    public UserController(UserExtraService userExtraService, SysRoleService sysRoleService, SysUserTypeService sysUserTypeService, SysMenuService sysMenuService) {
        this.userExtraService = userExtraService;
        this.sysRoleService = sysRoleService;
        this.sysUserTypeService = sysUserTypeService;
        this.sysMenuService = sysMenuService;
    }

    /**
     * 获取用户信息列表。
     * @param current 当前页码。
     * @param size 每页显示的记录数。
     * @return 返回一个包含用户信息的SaResult对象，如果成功，则数据字段包含用户信息列表；否则抛出JsonProcessingException异常。
     */
    @GetMapping("/userInfoList")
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
            Map<String,Object> t=ObjectUtils.objectToMap(user);
            idList.add((long)t.get("uid"));
        }
        System.out.println(idList);
        List<Map<String,Object>> userExtraList=userExtraService.selectListByIds(idList);
        System.out.println(userExtraList);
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
     * 更新用户角色。
     * @param userId 需要更新角色的用户ID。
     * @param roleId 新的用户角色ID。
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @PostMapping("/updateUserRole")
    public SaResult updateUserRole(String userId,String roleId) {
        if(userExtraService.updateRoleByUid(userId,roleId)>0){
            return SaResult.ok("更新成功");
        }else{
            return SaResult.error("更新失败");
        }
    }

    /**
     * 更新用户类型。
     * @param userId 需要更新类型的用户ID。
     * @param typeId 新的用户类型ID。
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @PostMapping("/updateUserType")
    public SaResult updateUserType(String userId,String typeId) {
        if(userExtraService.updateTypeByUid(userId,typeId)>0){
            return SaResult.ok("更新成功");
        }else{
            return SaResult.error("更新失败");
        }
    }

    /**
     * 获取角色列表。
     * @return 返回一个包含所有角色的SaResult对象。
     */
    @GetMapping("/role/list")
    public SaResult getRoleList(){
        return SaResult.ok().setData(sysRoleService.list(new QueryWrapper<SysRole>()));
    }

    /**
     * 获取用户类型列表。
     * @return 返回一个包含所有用户类型的SaResult对象，如果成功则状态为ok，数据为用户类型列表；否则返回错误信息。
     */
    @GetMapping("/type/list")
    public SaResult getTypeList(){
        return SaResult.ok().setData(sysUserTypeService.list(new QueryWrapper<SysUserType>()));
    }
    
    /**
     * 获取用户菜单。
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @GetMapping("/user/menu")
    public SaResult getMenu(){
        List<SysMenu> list=sysMenuService.selectMenuListByUserId(StpUtil.getLoginIdAsLong());
        List<SysMenuVO> menuVOList=new ArrayList<>();
        for(SysMenu sysMenu:list){
            if(sysMenu.getParent()==0){
                menuVOList.add(new SysMenuVO(sysMenu));
            }else{
                for (SysMenuVO sysMenuHasChildren:menuVOList){
                    sysMenuHasChildren.getChildren().add(new SysMenuVO(sysMenu));
                }
            }
        }
        return SaResult.ok().setData(menuVOList);
    }
}
