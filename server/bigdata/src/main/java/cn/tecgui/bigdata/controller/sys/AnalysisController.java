package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.service.AppCommonService;
import cn.tecgui.bigdata.service.AppPagesService;
import cn.tecgui.bigdata.service.UserExtraService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/sys/analysis")
public class AnalysisController {

    private final AppCommonService appCommonService;
    private final AppPagesService appPagesService;
    private final UserExtraService userExtraService;

    public AnalysisController(AppCommonService appCommonService, AppPagesService appPagesService, UserExtraService userExtraService) {
        this.appCommonService = appCommonService;
        this.appPagesService = appPagesService;
        this.userExtraService = userExtraService;
    }

    /**
     * 获取论坛文章，评论，用户数量，用户数量总数
     */
    @GetMapping
    public SaResult getAnalysis() {
        Map<String,Object> result=new HashMap<>();
        long commonNumber=appCommonService.count();
        long pagesNumber=appPagesService.count();
        long userNumber=userExtraService.count();
        long userActiveNumber=userExtraService.selectNumberWeeklyActive();
        result.put("commonTotal",commonNumber);
        result.put("pagesTotal",pagesNumber);
        result.put("userTotal",userNumber);
        return SaResult.ok().setData(result);
    }
}
