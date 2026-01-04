package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import me.zhyd.oauth.model.AuthUser;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Random;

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

    public SysUser(long uid, String username, String password) {
        this.uid = uid;
        this.nickname = getRandomJianHan(4);
        this.username = username;
        this.password = password;
        this.avatar="http://cdn.tecgui.cn/images/avatar.png";
    }

    public SysUser(AuthUser data, Long uid) {
        this.uid = uid;
        this.username = data.getSource() + "_" + data.getUsername();
        this.nickname = data.getSource() + "_" + data.getNickname();
        this.avatar = data.getAvatar();
        this.email = data.getEmail();
    }

    //自动生成名字（中文）
    public static String getRandomJianHan(int len) {
        StringBuilder ret = new StringBuilder();
        for (int i = 0; i < len; i++) {
            String str = null;
            int hightPos, lowPos; // 定义高低位
            Random random = new Random();
            hightPos = (176 + Math.abs(random.nextInt(39))); // 获取高位值
            lowPos = (161 + Math.abs(random.nextInt(93))); // 获取低位值
            byte[] b = new byte[2];
            b[0] = (new Integer(hightPos).byteValue());
            b[1] = (new Integer(lowPos).byteValue());
            try {
                str = new String(b, "GBK"); // 转成中文
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("GBK encoding not supported", e);
            }
            ret.append(str);
        }
        return ret.toString();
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