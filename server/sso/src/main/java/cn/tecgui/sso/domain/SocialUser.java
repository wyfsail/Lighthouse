package cn.tecgui.sso.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("social_user")
@NoArgsConstructor
@AllArgsConstructor
public class SocialUser implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO) // 主键自增
    private Integer id;

    @TableField(value = "uuid", fill = FieldFill.INSERT)
    private String uuid; // 第三方系统的唯一ID

    @TableField("source")
    private String source; // 第三方用户来源

    @TableField("access_token")
    private String accessToken; // 用户的授权令牌

    @TableField("expire_in")
    private Integer expireIn; // 授权令牌的有效期

    @TableField("refresh_token")
    private String refreshToken; // 刷新令牌

    @TableField("open_id")
    private String openId; // 第三方用户的 open id

    @TableField("uid")
    private String uid; // 第三方用户的 ID

    @TableField("access_code")
    private String accessCode; // 个别平台的授权信息

    @TableField("union_id")
    private String unionId; // 第三方用户的 union id

    @TableField("scope")
    private String scope; // 第三方用户授予的权限

    @TableField("token_type")
    private String tokenType; // 个别平台的授权信息

    @TableField("id_token")
    private String idToken; // id token

    @TableField("mac_algorithm")
    private String macAlgorithm; // 小米平台用户的附带属性

    @TableField("mac_key")
    private String macKey; // 小米平台用户的附带属性

    @TableField("code")
    private String code; // 用户的授权code

    @TableField("oauth_token")
    private String oauthToken; // Twitter平台用户的附带属性

    @TableField("oauth_token_secret")
    private String oauthTokenSecret; // Twitter平台用户的附带属性

    @Version // 乐观锁版本字段（如果有）
    private Long version;

    @TableLogic // 逻辑删除字段（如果有）
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}
