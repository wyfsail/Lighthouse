package cn.tecgui.bigdata.entity.vo.app;

import cn.tecgui.bigdata.domain.app.AppComments;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommonVO implements Serializable {
    private Long id;
    private Long pageId;
    private Long parent;
    private String content;
    private Long forUser;
    private Integer thumbsUp;
    private LocalDateTime updateTime;
    private LocalDateTime createTime;
    private List<CommonVO> children;

    public CommonVO(AppComments appComments) {
        this.id = appComments.getId();
        this.pageId = appComments.getPageId();
        this.parent = appComments.getParent();
        this.content = appComments.getContent();
        this.forUser = appComments.getForUser();
        this.thumbsUp = appComments.getThumbsUp();
        this.updateTime = appComments.getUpdateTime();
        this.createTime = appComments.getCreateTime();
        this.children = new ArrayList<>();
    }
}
