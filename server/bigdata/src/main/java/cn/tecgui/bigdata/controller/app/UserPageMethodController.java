package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodVO;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/page/method")
@Tag(name="用户行为接口")
public class UserPageMethodController {
    
    private final AppUserPageMethodService appUserPageMethodService;

    public UserPageMethodController(AppUserPageMethodService appUserPageMethodService) {
        this.appUserPageMethodService = appUserPageMethodService;
    }
    
    /**
     * 添加用户页面方法。
     * @return 如果添加成功，返回一个包含"添加成功"消息的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.DATA,msg = "行为数据上传",kind = OperationEnum.UPLOAD)
    @Operation(summary = "行为数据上传")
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
    @OperationLog(type = LogTypeEnum.SYS,msg = "行为数据列表获取",kind = OperationEnum.SELECT)
    @Operation(summary = "行为数据列表")
    @GetMapping("/list")
    public SaResult getUserPageMethodList() {
        List<AppUserPageMethod> result= appUserPageMethodService.list();
        return SaResult.ok().setData(result);
    }
}
