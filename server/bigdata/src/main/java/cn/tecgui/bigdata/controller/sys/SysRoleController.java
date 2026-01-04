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
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import cn.tecgui.bigdata.service.sys.SysRoleService;

@RestController
@RequestMapping("/sys/role")
@Tag(name = "角色，权限接口")
@Slf4j
public class SysRoleController {

    private final SysRolePermissionService sysRolePermissionService;
    private final SysMenuService sysMenuService;
    private final SysRoleService sysRoleService;

    public SysRoleController(SysRolePermissionService sysRolePermissionService, SysMenuService sysMenuService, SysRoleService sysRoleService) {
        this.sysRolePermissionService = sysRolePermissionService;
        this.sysMenuService = sysMenuService;
        this.sysRoleService = sysRoleService;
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
        Map<Long, TreeSelectVO> menuMap = new HashMap<>();

        // First pass: create VOs and map them by ID
        for (SysMenu sysMenu : sysMenuList) {
            TreeSelectVO treeSelectVO = new TreeSelectVO();
            treeSelectVO.setName(sysMenu.getName());
            treeSelectVO.setValue(sysMenu.getPermission());
            menuMap.put(sysMenu.getId(), treeSelectVO);
        }

        // Second pass: build tree structure
        for (SysMenu sysMenu : sysMenuList) {
            TreeSelectVO currentVO = menuMap.get(sysMenu.getId());
            if (sysMenu.getParent() == 0) {
                treeSelectVOList.add(currentVO);
            } else {
                TreeSelectVO parentVO = menuMap.get(sysMenu.getParent());
                if (parentVO != null) {
                    parentVO.getChildren().add(currentVO);
                } else {
                    // Handle case where parent is missing (optional: add to root or log warning)
                    // For now, treat as root if parent not found to avoid data loss, or skip.
                    // Let's add to root to be safe, or maybe it's a data inconsistency.
                    // treeSelectVOList.add(currentVO); 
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
        if (StringUtils.isEmpty(rolePromiseVO.getRole())) {
            return SaResult.error("角色不能为空");
        }
        log.info("Updating permissions for role: {}, permissions: {}", rolePromiseVO.getRole(), rolePromiseVO.getPermissions());
        sysRolePermissionService.updateListByRoleId(rolePromiseVO.getRole(), rolePromiseVO.getPermissions());
        return SaResult.ok();
    }

    /**
     * 删除角色
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "删除角色", kind = OPerationEnum.DELETE)
    @Operation(summary = "删除角色")
    @PostMapping("/delete")
    public SaResult delete(@RequestBody Map<String, String> params) {
        String id = params.get("id");
        if (StringUtils.isEmpty(id)) {
            return SaResult.error("id为空");
        }
        if (sysRoleService.removeById(id)) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }
}
