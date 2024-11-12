package cn.tecgui.bigdata.entity.vo.sys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRoleVo {
    private String userId;
    private String roleId;
}
