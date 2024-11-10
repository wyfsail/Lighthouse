package cn.tecgui.cloud.pan.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoveFilePath {
    private String src;
    private String dest;
}
