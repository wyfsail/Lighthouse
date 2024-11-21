package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPublicInfoVO {
    private String uid;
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

    public UserPublicInfoVO(UserInfoVO userInfo) {
        this.uid = String.valueOf(userInfo.getUid());
        this.address = userInfo.getAddress();
        this.email = userInfo.getEmail();
        this.phone = userInfo.getPhone();
        this.avatar = userInfo.getAvatar();
        this.age = userInfo.getAge();
        this.area = userInfo.getArea();
        this.nickname = userInfo.getNickname();
        this.sex = userInfo.getSex();
        this.description = userInfo.getDescription();
    }
}
