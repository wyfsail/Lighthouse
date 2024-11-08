package cn.tecgui.cloud.pan.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HadoopFileDetail {
    private String fileName;
    private String filePath;
    private String fileSize;
    private String fileType;
    private String modificationTime;
    private String permission;
}
