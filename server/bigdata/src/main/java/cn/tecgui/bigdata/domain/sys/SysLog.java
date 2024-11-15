package cn.tecgui.bigdata.domain.sys;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 系统日志表
 * @TableName sys_log
 */
@TableName(value ="sys_log")
@Data
@AllArgsConstructor
public class SysLog implements Serializable {
    /**
     * 自增id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user_uid")
    private Long userUid;

    /**
     * 日志内容
     */
    @TableField(value = "msg")
    private String msg;

    /**
     * 日志类型
     */
    @TableField(value = "type")
    private String type;

    /**
     * ip地址
     */
    @TableField(value = "ip")
    private String ip;

    /**
     * ip类型
     */
    @TableField(value = "ip_type")
    private String ipType;

    /**
     * ip地区
     */
    @TableField(value = "ip_region")
    private String ipRegion;

    /**
     * 操作对象
     */
    @TableField(value = "for_object")
    private Long forObject;

    /**
     * 操作类型
     */
    @TableField(value = "for_type")
    private String forType;


    /**
     * 额外信息
     */
    @TableField(value = "extra")
    private String extra;

    /**
     * 创建时间
     */
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time",fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除
     */
    @TableLogic
    @TableField(value = "deleted")
    private Integer deleted;

    /**
     * 状态
     */
    @TableField(value = "status")
    private Boolean status;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
    
    public SysLog() {
        this.createTime = LocalDateTime.now();
        this.deleted = 0;
    }
}