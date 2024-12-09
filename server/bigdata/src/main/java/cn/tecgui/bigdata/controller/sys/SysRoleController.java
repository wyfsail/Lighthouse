package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.sys.SysMenu;
import cn.tecgui.bigdata.entity.vo.sys.RolePromiseVO;
import cn.tecgui.bigdata.entity.vo.sys.TreeSelectVO;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import cn.tecgui.bigdata.service.sys.SysRolePermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/sys/role")
@Tag(name = "角色，权限接口")
public class SysRoleController {

    private final SysRolePermissionService sysRolePermissionService;
    private final SysMenuService sysMenuService;

    public SysRoleController(SysRolePermissionService sysRolePermissionService, SysMenuService sysMenuService) {
        this.sysRolePermissionService = sysRolePermissionService;
        this.sysMenuService = sysMenuService;
    }

    /**
     * 获取系统菜单的树形结构。
     *
     * @return SaResult 返回包含树形结构的系统菜单列表，如果成功则返回状态码200和数据，否则返回错误信息。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取菜单树", kind = OPerationEnum.SELECT)
    @Operation(summary = "获取菜单权限树")
    @GetMapping("/tree")
    public SaResult tree() {
        List<SysMenu> sysMenuList = sysMenuService.list();
        List<TreeSelectVO> treeSelectVOList = new ArrayList<>();
        for (SysMenu sysMenu : sysMenuList) {
            TreeSelectVO treeSelectVO = new TreeSelectVO();
            treeSelectVO.setName(sysMenu.getName());
            treeSelectVO.setValue(sysMenu.getPermission());
            if (sysMenu.getParent() == 0) {
                treeSelectVOList.add(treeSelectVO);
            } else {
                for (SysMenu menu : sysMenuList) {
                    if (Objects.equals(menu.getId(), sysMenu.getParent())) {
                        for (TreeSelectVO tree : treeSelectVOList) {
                            if (Objects.equals(tree.getValue(), menu.getPermission())) {
                                tree.getChildren().add(treeSelectVO);
                            }
                        }
                    }
                }

            }
        }
        return SaResult.ok().setData(treeSelectVOList);
    }

    /**
     * 更新角色权限。
     *
     * @param rolePromiseVO 包含角色和权限信息的对象。
     * @return 如果更新成功，返回一个表示成功的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "更新角色权限", kind = OPerationEnum.UPDATE)
    @Operation(summary = "更新角色权限")
    @PostMapping("/update")
    public SaResult update(@RequestBody RolePromiseVO rolePromiseVO) {
        System.out.println(rolePromiseVO.getPermissions());
        sysRolePermissionService.updateListByRoleId(rolePromiseVO.getRole(), rolePromiseVO.getPermissions());
        return SaResult.ok();
    }
}
