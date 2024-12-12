package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("social_user_auth")
public class SocialUserAuth implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO) // 主键自增
    private Long id;

    @TableField("sys_user_uid")
    private Long sysUserUid; // 系统用户ID

    @TableField("social_user_id")
    private Long socialUserId; // 社会化用户ID
}
