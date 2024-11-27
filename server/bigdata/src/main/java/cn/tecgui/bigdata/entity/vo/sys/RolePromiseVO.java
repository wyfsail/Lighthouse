package cn.tecgui.bigdata.entity.vo.sys;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolePromiseVO {
    @JsonProperty("role")
    private String role;
    @JsonProperty("permissions")
    private List<String> permissions;
}
