package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppSurveyAnswer;
import cn.tecgui.bigdata.service.app.AppSurveyService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/survey")
public class SurveyController {

    private final AppSurveyService surveyService;

    public SurveyController(AppSurveyService surveyService) {
        this.surveyService = surveyService;
    }

    @PostMapping("/submit")
    @Operation(summary = "提交问卷答案")
    public SaResult submitSurvey(@RequestBody List<AppSurveyAnswer> answers) {
        surveyService.saveSurveyAnswers(answers);
        return SaResult.ok();
    }

    @GetMapping("/statistics")
    @Operation(summary = "获取问卷统计数据")
    public SaResult getStatistics() {
        return SaResult.ok().setData(surveyService.getAnswerStatistics());
    }
}
