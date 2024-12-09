package cn.tecgui.bigdata.domain.sys;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户拓展信息表
 *
 * @TableName user_extra
 */
@TableName(value = "sys_user_extra")
@Data
public class SysUserExtra implements Serializable {
    /**
     *
     */
    @TableId(value = "uid")
    private Long uid;

    /**
     * 角色
     */
    @TableField(value = "user_role")
    private Long userRole;

    /**
     * 权限
     */
    @TableField(value = "user_permission")
    private Long userPermission;

    /**
     * 类别
     */
    @TableField(value = "user_type")
    private Long userType;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public SysUserExtra(Long uid, long role, long type, long permission) {
        this.uid = uid;
        this.userRole = role;
        this.userType = type;
        this.userPermission = permission;
    }
}