package cn.tecgui.sso.domain;

import cn.hutool.core.lang.Snowflake;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import me.zhyd.oauth.model.AuthUser;

import java.io.Serializable;

/**
 * @TableName sys_user
 */
@TableName(value = "sys_user")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SysUser implements Serializable {
    /**
     *
     */
    @TableId(value = "uid")
    private Long uid;

    /**
     * 用户名
     */
    @TableField(value = "username")
    private String username;

    /**
     * 用户名
     */
    @TableField(value = "nickname")
    private String nickname;

    /**
     * 密码
     */
    @JsonIgnore
    @TableField(value = "password")
    private String password;

    /**
     * 手机号
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 头像
     */
    @TableField(value = "avatar")
    private String avatar;

    /**
     * 邮箱
     */
    @TableField(value = "email")
    private String email;

    /**
     * 年龄
     */
    @TableField(value = "age")
    private Integer age;

    /**
     * 性别
     */
    @TableField(value = "sex")
    private String sex;

    /**
     * 地区
     */
    @TableField(value = "area")
    private String area;

    /**
     * 地区
     */
    @TableField(value = "description")
    private String description;

    /**
     * 地区
     */
    @TableField(value = "address")
    private String address;

    /**
     * 状态
     */
    @TableField(value = "status")
    private String status;

    /**
     * 创建时间
     */
    @TableField(value = "insert_time", fill = FieldFill.INSERT)
    private String insertTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private String updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public SysUser(long uid,String username, String password) {
        this.uid = uid;
        this.username = username;
        this.password = password;
    }

    public SysUser(AuthUser data,Long uid) {
        this.uid = uid;
        this.username = data.getSource()+"_"+data.getUsername();
        this.nickname=data.getSource()+"_"+data.getNickname();
        this.avatar=data.getAvatar();
        this.email=data.getEmail();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", uid=" + uid +
                ", username=" + username +
                ", nickname=" + nickname +
                ", password=" + password +
                ", phone=" + phone +
                ", avatar=" + avatar +
                ", email=" + email +
                ", age=" + age +
                ", sex=" + sex +
                ", area=" + area +
                ", status=" + status +
                ", serialVersionUID=" + serialVersionUID +
                "]";
    }
}