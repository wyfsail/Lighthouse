package cn.tecgui.cloud.pan.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteFileVO {
    private List<String> paths;
    private Boolean recursive;
}
