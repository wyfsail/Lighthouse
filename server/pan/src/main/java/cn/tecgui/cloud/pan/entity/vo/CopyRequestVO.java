package cn.tecgui.cloud.pan.entity.vo;

import lombok.Data;

import java.util.List;

@Data
public class CopyRequestVO {
    private List<String> srcPaths;
    private List<String> destPaths;
}
