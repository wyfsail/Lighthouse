package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sys_client
 */
@TableName(value ="sys_client")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysClient implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    @TableField(value = "url")
    private String url;

    /**
     * 系统id
     */
    @TableField(value = "client_id")
    private String clientId;

    /**
     * 系统名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 系统名称
     */
    @TableField(value = "description")
    private String description;

    /**
     * 系统创建时间
     */
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 系统更新时间
     */
    @TableField(value = "insert_time",fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime insertTime;

    /**
     * 逻辑删除
     */
    @TableLogic
    @TableField(value = "deleted")
    private Integer deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}