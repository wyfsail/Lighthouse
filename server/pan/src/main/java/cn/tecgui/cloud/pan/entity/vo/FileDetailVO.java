package cn.tecgui.cloud.pan.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDetailVO {
    private String fileName;
    private String filePath;
    private String fileSize;
    private String fileType;
    private String updateTime;
    private String permissions;
}
