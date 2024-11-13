package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.SysMenu;
import cn.tecgui.bigdata.domain.SysRolePermission;
import cn.tecgui.bigdata.entity.vo.sys.RolePromiseVO;
import cn.tecgui.bigdata.entity.vo.sys.TreeSelectVO;
import cn.tecgui.bigdata.service.SysMenuService;
import cn.tecgui.bigdata.service.SysRolePermissionService;
import com.dtflys.forest.annotation.Post;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/sys/role")
@Tag(name = "角色，权限")
public class SysRoleController {

    private final SysRolePermissionService sysRolePermissionService;
    private final SysMenuService sysMenuService;

    public SysRoleController(SysRolePermissionService sysRolePermissionService, SysMenuService sysMenuService) {
        this.sysRolePermissionService = sysRolePermissionService;
        this.sysMenuService = sysMenuService;
    }

    @GetMapping("/tree")
    public SaResult tree() {
        List<SysMenu> sysMenuList =sysMenuService.list();
        List<TreeSelectVO> treeSelectVOList = new ArrayList<>();
        for (SysMenu sysMenu : sysMenuList) {
            TreeSelectVO treeSelectVO = new TreeSelectVO();
            treeSelectVO.setName(sysMenu.getName());
            treeSelectVO.setValue(sysMenu.getPermission());
            if(sysMenu.getParent()==0){
                treeSelectVOList.add(treeSelectVO);
            }else{
                for(SysMenu menu : sysMenuList){
                    if(Objects.equals(menu.getId(), sysMenu.getParent())){
                        for(TreeSelectVO tree:treeSelectVOList){
                            if(Objects.equals(tree.getValue(),menu.getPermission())){
                                tree.getChildren().add(treeSelectVO);
                            }
                        }
                    }
                }

            }
        }
        return SaResult.ok().setData(treeSelectVOList);
    }

    @PostMapping("/update")
    public SaResult update(@RequestBody RolePromiseVO rolePromiseVO) {
        sysRolePermissionService.updateListByRoleId(rolePromiseVO.getRole(),rolePromiseVO.getPermissions());
        return SaResult.ok();
    }
}
