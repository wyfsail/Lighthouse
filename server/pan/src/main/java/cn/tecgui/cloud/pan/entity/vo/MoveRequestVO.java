package cn.tecgui.cloud.pan.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoveRequestVO {
    private List<String> srcPaths;
    private List<String> destPaths;
    private List<String> types;
}
