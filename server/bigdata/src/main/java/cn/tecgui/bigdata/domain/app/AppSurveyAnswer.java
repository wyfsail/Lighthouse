package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("app_survey_answer")
public class AppSurveyAnswer {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Integer questionId;
    private String answers;
    private Date createTime;
}