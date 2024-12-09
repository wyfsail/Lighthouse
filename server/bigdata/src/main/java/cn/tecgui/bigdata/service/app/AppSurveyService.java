package cn.tecgui.bigdata.service.app;

import cn.tecgui.bigdata.domain.app.AppSurveyAnswer;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface AppSurveyService extends IService<AppSurveyAnswer> {
    
    /**
     * 保存问卷答案
     */
    void saveSurveyAnswers(List<AppSurveyAnswer> answers);
    
    /**
     * 获取答案统计数据
     */
    Map<Integer, Map<String, Integer>> getAnswerStatistics();

    int isWriter(String loginId);
}