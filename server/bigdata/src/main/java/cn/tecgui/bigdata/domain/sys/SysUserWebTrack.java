package cn.tecgui.bigdata.domain.sys;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author
 * 用户埋点汇总表
 */
@TableName("sys_user_web_track")
@Data
public class SysUserWebTrack implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "uid")
    private Long uid;

    @TableField(value = "pv_count")
    private Long pvCount;

    @TableField(value = "click_count")
    private Long clickCount;

    @TableField(value = "error_count")
    private Long errorCount;

    @TableField(value = "dwell_count")
    private Long dwellCount;

    @TableField(value = "last_event_time")
    private Date lastEventTime;

    @TableField(value = "last_page_url")
    private String lastPageUrl;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}

