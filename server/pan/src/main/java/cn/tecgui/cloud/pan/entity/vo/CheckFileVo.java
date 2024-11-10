package cn.tecgui.cloud.pan.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckFileVo {
    private List<String> srcPaths;
    private List<String> destPaths;
}
