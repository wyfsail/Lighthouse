package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppSurveyAnswer;
import cn.tecgui.bigdata.service.app.AppSurveyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/app/survey")
@Tag(name = "问卷接口")
public class SurveyController {

    private final AppSurveyService surveyService;

    public SurveyController(AppSurveyService surveyService) {
        this.surveyService = surveyService;
    }

    /**
     * 提交问卷答案。
     *
     * @param answers 用户填写的问卷答案列表，每个答案都包含问题ID和用户的答案内容。
     * @return 如果问卷答案保存成功，返回操作成功的信息；否则抛出异常。
     */
    @PostMapping("/submit")
    @Operation(summary = "提交问卷答案")
    public SaResult submitSurvey(@RequestBody List<AppSurveyAnswer> answers) {
        for (AppSurveyAnswer answer : answers) {
            answer.setUserId(StpUtil.getLoginIdAsLong());
            answer.setCreateTime(new Date());
        }
        surveyService.saveSurveyAnswers(answers);
        return SaResult.ok();
    }

    /**
     * 获取问卷统计数据。
     *
     * @return 返回一个包含问卷统计数据的SaResult对象，如果成功获取数据，则返回状态为ok，否则返回错误信息。
     */
    @GetMapping("/statistics")
    @Operation(summary = "获取问卷统计数据")
    public SaResult getStatistics() {
        return SaResult.ok().setData(surveyService.getAnswerStatistics());
    }

    /**
     * 检查用户是否填写问卷。
     *
     * @return 如果用户已经填写过问卷，返回true；否则返回false。
     */
    @GetMapping("/isWriter")
    @Operation(summary = "是否填写问卷")
    public SaResult isWriter() {
        int num = surveyService.isWriter(StpUtil.getLoginIdAsString());
        if (num > 0) {
            return SaResult.ok().setData(true);
        } else {
            return SaResult.ok().setData(false);
        }
    }
}
