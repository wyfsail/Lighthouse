package cn.tecgui.clientbigdata.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoVO {
    private Long uid;
    private String username;
    private String nickname;
    private String password;
    private String phone;
    private String avatar;
    private String email;
    private Integer age;
    private String sex;
    private String area;
    private String description;
    private String address;
    private String status;
    private String insertTime;
    private String updateTime;
    private String role;
    private String type;
}
