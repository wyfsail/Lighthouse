package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("app_mood_log")
public class AppMoodLog implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long uid;
    private String mood;
    private String note;
    private Date createTime;
}

