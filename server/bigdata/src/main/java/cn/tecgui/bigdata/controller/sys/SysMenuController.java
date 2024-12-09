package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.sys.SysMenu;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sys/menu")
@Tag(name = "菜单接口")
@SaCheckLogin
public class SysMenuController {

    private final SysMenuService sysMenuService;

    public SysMenuController(SysMenuService sysMenuService) {
        this.sysMenuService = sysMenuService;
    }

    /**
     * 获取菜单列表。
     *
     * @return 返回一个包含所有系统菜单的列表，封装在SaResult对象中。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取菜单列表", kind = OPerationEnum.SELECT)
    @Operation(summary = "菜单列表")
    @GetMapping("/list")
    public SaResult getMenuList() {
        List<SysMenu> sysMenuServiceList = sysMenuService.list();
        return SaResult.ok().setData(sysMenuServiceList);
    }

    /**
     * 更新菜单信息。
     *
     * @param sysMenu 需要更新的菜单对象，包含菜单的所有信息。
     * @return 如果更新成功，返回"修改成功"；否则返回"修改失败"。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "更新菜单信息", kind = OPerationEnum.UPDATE)
    @Operation(summary = "更新菜单信息")
    @PostMapping("/update")
    public SaResult updateMenu(@RequestBody SysMenu sysMenu) {
        UpdateWrapper<SysMenu> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", sysMenu.getId());
        boolean flag = sysMenuService.update(sysMenu, updateWrapper);
        if (flag) {
            return SaResult.ok("修改成功");
        } else {
            return SaResult.error("修改失败");
        }
    }

    /**
     * 添加菜单。
     *
     * @param sysMenu 需要添加的菜单对象。
     * @return 如果添加成功，返回"添加成功"；否则返回"添加失败"。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "添加菜单", kind = OPerationEnum.INSERT)
    @Operation(summary = "添加菜单")
    @PostMapping("/add")
    public SaResult addMenu(@RequestBody SysMenu sysMenu) {
        boolean flag = sysMenuService.save(sysMenu);
        if (flag) {
            return SaResult.ok("添加成功");
        } else {
            return SaResult.error("添加失败");
        }
    }

    /**
     * 删除菜单。
     *
     * @param sysMenu 需要删除的菜单对象，包含菜单的id。
     * @return 如果删除成功，返回"删除成功"的消息；否则返回"删除失败"的消息。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "删除菜单", kind = OPerationEnum.DELETE)
    @Operation(summary = "删除菜单")
    @PostMapping("/delete")
    public SaResult deleteMenu(@RequestBody SysMenu sysMenu) {
        boolean flag = sysMenuService.removeById(sysMenu.getId());
        if (flag) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }
}
