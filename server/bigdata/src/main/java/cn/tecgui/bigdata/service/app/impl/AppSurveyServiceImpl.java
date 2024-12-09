package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppSurveyAnswer;
import cn.tecgui.bigdata.mapper.app.AppSurveyMapper;
import cn.tecgui.bigdata.service.app.AppSurveyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AppSurveyServiceImpl extends ServiceImpl<AppSurveyMapper, AppSurveyAnswer> implements AppSurveyService {

    private final AppSurveyMapper appSurveyMapper;

    public AppSurveyServiceImpl(AppSurveyMapper appSurveyMapper) {
        this.appSurveyMapper = appSurveyMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveSurveyAnswers(List<AppSurveyAnswer> answers) {
        // 批量保存答案
        baseMapper.batchInsertAnswers(answers);
    }

    @Override
    public Map<Integer, Map<String, Integer>> getAnswerStatistics() {
        List<Map<String, Object>> statistics = baseMapper.getAnswerStatistics();
        Map<Integer, Map<String, Integer>> result = new HashMap<>();
        
        // 处理统计数据
        for (Map<String, Object> stat : statistics) {
            Integer questionId = (Integer) stat.get("question_id");
            String answers = (String) stat.get("answers");
            Long count = (Long) stat.get("count");
            
            result.computeIfAbsent(questionId, k -> new HashMap<>());
            
            // 处理多选题的情况
            String[] answerArray = answers.split(",");
            for (String answer : answerArray) {
                Map<String, Integer> questionStats = result.get(questionId);
                questionStats.merge(answer, count.intValue(), Integer::sum);
            }
        }
        
        return result;
    }

    /**
     * 判断用户是否为作者。
     * @param loginId 用户的登录ID。
     * @return 如果用户是作者，返回1；否则返回0。
     */
    @Override
    public int isWriter(String loginId) {
        return appSurveyMapper.isWriter(loginId);
    }
} 