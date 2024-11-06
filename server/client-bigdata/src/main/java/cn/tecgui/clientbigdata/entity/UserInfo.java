package cn.tecgui.clientbigdata.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfo implements Serializable {
    private String uid;
    private String userName;
    private String nickName;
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
}
