package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @TableName log_user
 */
@TableName(value = "log_user")
@Data
public class LogUser implements Serializable {
    /**
     *
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     *
     */
    @TableField(value = "user_uid")
    private Long userUid;

    /**
     *
     */
    @TableField(value = "ip")
    private String ip;

    @TableField(value = "ip_type")
    private String ipType;

    @TableField(value = "ip_region")
    private String ipRegion;

    /**
     *
     */
    @TableField(value = "type")
    private String type;

    /**
     *
     */
    @TableField(value = "log_time", fill = FieldFill.INSERT)
    private LocalDateTime logTime;

    /**
     *
     */
    @TableField(value = "device")
    private String device;

    /**
     *
     */
    @TableField(value = "msg")
    private String msg;

    /**
     *
     */
    @TableLogic
    @TableField(value = "deleted")
    private Integer deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public LogUser(String ip, String ipType, String ipRegion, String type, Long userUid, String device, String msg) {
        this.ip = ip;
        this.type = type;
        this.ipType = ipType;
        this.ipRegion = ipRegion;
        this.userUid = userUid;
        this.device = device;
    }
}