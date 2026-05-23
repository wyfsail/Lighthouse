package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("app_psych_test_record")
public class AppPsychTestRecord implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long uid;
    private String testName;
    private String result;
    private Date createTime;
}
