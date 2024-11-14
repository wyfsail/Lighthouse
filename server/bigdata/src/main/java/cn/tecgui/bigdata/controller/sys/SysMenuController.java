package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.sys.SysMenu;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sys/menu")
public class SysMenuController {

    private final SysMenuService sysMenuService;

    public SysMenuController(SysMenuService sysMenuService) {
        this.sysMenuService = sysMenuService;
    }

    @GetMapping("/list")
    public SaResult getMenuList() {
        List<SysMenu> sysMenuServiceList=sysMenuService.list();
        return SaResult.ok().setData(sysMenuServiceList);
    }

    @PostMapping("/update")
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

    @PostMapping("/add")
    public SaResult addMenu(@RequestBody SysMenu sysMenu) {
        boolean flag=sysMenuService.save(sysMenu);
        if(flag){
            return SaResult.ok("添加成功");
        }else{
            return SaResult.error("添加失败");
        }
    }

    @PostMapping("/delete")
    public SaResult deleteMenu(@RequestBody SysMenu sysMenu) {
        boolean flag=sysMenuService.removeById(sysMenu.getId());
        if(flag){
            return SaResult.ok("删除成功");
        }else{
            return SaResult.error("删除失败");
        }
    }
}
