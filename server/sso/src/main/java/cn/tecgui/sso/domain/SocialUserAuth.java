package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("social_user_auth")
public class SocialUserAuth implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO) // 主键自增
    private Integer id;

    @TableField("user_id")
    private String userId; // 系统用户ID

    @TableField("social_user_id")
    private Integer socialUserId; // 社会化用户ID
}
