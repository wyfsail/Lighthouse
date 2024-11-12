package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.SysMenu;
import cn.tecgui.bigdata.service.SysMenuService;
import cn.tecgui.bigdata.service.SysRoleService;
import cn.tecgui.bigdata.service.SysUserTypeService;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sys")
@Tag(name = "系统设置")
public class SysController {

    private final SysMenuService sysMenuService;
    private final SysRoleService sysRoleService;
    private final SysUserTypeService sysUserTypeService;

    public SysController(SysMenuService sysMenuService, SysRoleService sysRoleService, SysUserTypeService sysUserTypeService) {
        this.sysMenuService = sysMenuService;
        this.sysRoleService = sysRoleService;
        this.sysUserTypeService = sysUserTypeService;
    }

    @GetMapping("/menu/list")
    public SaResult getMenuList() {
        List<SysMenu> sysMenuServiceList=sysMenuService.list();
        return SaResult.ok().setData(sysMenuServiceList);
    }

    @PostMapping("/menu/update")
    public SaResult updateMenu(@RequestBody SysMenu sysMenu) {
        UpdateWrapper<SysMenu> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", sysMenu.getId());
        boolean flag=sysMenuService.update(sysMenu,updateWrapper);
        if(flag){
            return SaResult.ok("修改成功");
        }else{
            return SaResult.error("修改失败");
        }
    }

    @PostMapping("/menu/add")
    public SaResult addMenu(@RequestBody SysMenu sysMenu) {
        boolean flag=sysMenuService.save(sysMenu);
        if(flag){
            return SaResult.ok("添加成功");
        }else{
            return SaResult.error("添加失败");
        }
    }

    @PostMapping("/menu/delete")
    public SaResult deleteMenu(@RequestBody SysMenu sysMenu) {
        boolean flag=sysMenuService.removeById(sysMenu.getId());
        if(flag){
            return SaResult.ok("删除成功");
        }else{
            return SaResult.error("删除失败");
        }
    }
}
