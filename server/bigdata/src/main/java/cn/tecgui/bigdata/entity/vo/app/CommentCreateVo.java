package cn.tecgui.bigdata.entity.vo.app;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentCreateVo {
    private String pageId;
    private String parent;
    private String content;
    private String forUser;
}
