package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("app_game_record")
public class AppGameRecord implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long uid;
    private String gameName;
    private Integer score;
    private String detail;
    private Date createTime;
}
