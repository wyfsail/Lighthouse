package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.domain.SysMenu;
import cn.tecgui.clientbigdata.entity.PageResult;
import cn.tecgui.clientbigdata.entity.UserInfo;
import cn.tecgui.clientbigdata.entity.vo.SysMenuVO;
import cn.tecgui.clientbigdata.entity.vo.UserPublicInfoVO;
import cn.tecgui.clientbigdata.service.SysMenuService;
import cn.tecgui.clientbigdata.service.UserExtraService;
import cn.tecgui.clientbigdata.utils.ObjectUtils;
import cn.tecgui.clientbigdata.utils.UserInfoUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "系统配置")
public class UserController {
    private final UserInfoUtils userInfoUtils;
    private final UserExtraService userExtraService;
    private final SysMenuService sysMenuService;

    public UserController(UserInfoUtils userInfoUtils, UserExtraService userExtraService, SysMenuService sysMenuService) {
        this.userInfoUtils = userInfoUtils;
        this.userExtraService = userExtraService;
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
        List<Map<String,Object>> userExtraList=userExtraService.selectListByIds(idList);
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
     * @param userId 需要更新角色的用户ID。
     * @param roleId 新的用户角色ID。
     * @return 如果更新成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @PostMapping("/updateUserRole")
    public SaResult updateUserRole(String userId,String roleId) {
        if(userId.isEmpty()){
            return SaResult.error("userId为空");
        }
        if(roleId.isEmpty()){
            return SaResult.error("角色为空");
        }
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
        if(userId.isEmpty()){
            return SaResult.error("userId为空");
        }
        if(typeId.isEmpty()){
            return SaResult.error("typeId为空");
        }
        if(userExtraService.updateTypeByUid(userId,typeId)>0){
            return SaResult.ok("更新成功");
        }else{
            return SaResult.error("更新失败");
        }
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

    /**
     * 获取用户菜单。
     * @return 返回一个包含用户菜单的SaResult对象。
     */
    @GetMapping("/user/publicInfo")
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
