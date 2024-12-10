package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailVo{
    @JsonProperty("uid")
    private String uid;
    @JsonProperty("username")
    private String username;
    @JsonProperty("nickname")
    private String nickname;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("avatar")
    private String avatar;
    @JsonProperty("email")
    private String email;
    @JsonProperty("age")
    private Integer age;
    @JsonProperty("sex")
    private String sex;
    @JsonProperty("area")
    private String area;
    @JsonProperty("description")
    private String description;
    @JsonProperty("address")
    private String address;
    @JsonProperty("status")
    private String status;
    @JsonProperty("insertTime")
    private String insertTime;
    @JsonProperty("updateTime")
    private String updateTime;
    private Long role;
    private Long type;

    public UserDetailVo(UserInfoVO userInfo, Long userType, Long userRole) {
        this.role=userRole;
        this.type=userType;
        this.uid=userInfo.getUid();
        this.username=userInfo.getUsername();
        this.nickname=userInfo.getNickname();
        this.phone=userInfo.getPhone();
        this.avatar=userInfo.getAvatar();
        this.email=userInfo.getEmail();
        this.age=userInfo.getAge();
        this.sex=userInfo.getSex();
        this.area=userInfo.getArea();
        this.description=userInfo.getDescription();
        this.address=userInfo.getAddress();
        this.status=userInfo.getStatus();
        this.insertTime=userInfo.getInsertTime();
        this.updateTime=userInfo.getUpdateTime();
    }
}
