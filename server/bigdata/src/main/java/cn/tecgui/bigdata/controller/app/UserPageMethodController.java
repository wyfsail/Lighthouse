package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodVO;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/page/method")
public class UserPageMethodController {
    
    private final AppUserPageMethodService appUserPageMethodService;

    public UserPageMethodController(AppUserPageMethodService appUserPageMethodService) {
        this.appUserPageMethodService = appUserPageMethodService;
    }
    
    /**
     * 添加用户页面方法。
     * @return 如果添加成功，返回一个包含"添加成功"消息的SaResult对象。
     */
    @PostMapping("/add")
    public SaResult addUserPageMethod(@RequestBody AppUserPageMethodVO appUserPageMethodVO) {
        AppUserPageMethod appUserPageMethod = new AppUserPageMethod(appUserPageMethodVO);
        boolean flag=appUserPageMethodService.save(appUserPageMethod);
        if(flag){
            return SaResult.ok("添加成功");
        }else{
            return SaResult.error("添加失败");  
        }
    }
    
    /**
     * 获取用户页面方法列表。
     * @return 返回一个包含所有用户页面方法的列表，如果成功则返回SaResult.ok()。
     */
    @GetMapping("/list")
    public SaResult getUserPageMethodList() {
        List<AppUserPageMethod> result= appUserPageMethodService.list();
        return SaResult.ok().setData(result);
    }
}
