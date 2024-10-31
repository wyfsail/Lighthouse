package cn.tecgui.clientbigdata.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 应用创建帖子视图对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppCreatePageVo {
    private String title;
    private String content;
    private String author;
    private String type;
    private String topic;
}
