package cn.tecgui.sso.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysUserVo {
    private Long uid;
    private String username;
    private String nickname;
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

    public SysUserVo(SysUser sysUser) {
        this.uid = sysUser.getUid();
        this.username = sysUser.getUsername();
        this.nickname = sysUser.getNickname();
        this.phone = sysUser.getPhone();
        this.avatar = sysUser.getAvatar();
        this.email = sysUser.getEmail();
        this.age = sysUser.getAge();
        this.sex = sysUser.getSex();
        this.area = sysUser.getArea();
        this.description = sysUser.getDescription();
        this.address = sysUser.getAddress();
        this.status = sysUser.getStatus();
        this.insertTime = sysUser.getInsertTime();
        this.updateTime = sysUser.getUpdateTime();
    }
}
