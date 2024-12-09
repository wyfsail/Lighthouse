package cn.tecgui.bigdata.mapper.app;

import cn.tecgui.bigdata.domain.app.AppSurveyAnswer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface AppSurveyMapper extends BaseMapper<AppSurveyAnswer> {
    
    // 获取每个问题的答案统计
    List<Map<String, Object>> getAnswerStatistics();
    
    // 批量插入答案
    int batchInsertAnswers(@Param("answers") List<AppSurveyAnswer> answers);

    int isWriter(String user);
}