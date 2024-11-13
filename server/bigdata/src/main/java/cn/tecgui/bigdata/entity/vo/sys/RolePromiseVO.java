package cn.tecgui.bigdata.entity.vo.sys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolePromiseVO {
    private String role;
    private List<String> permissions;
}
