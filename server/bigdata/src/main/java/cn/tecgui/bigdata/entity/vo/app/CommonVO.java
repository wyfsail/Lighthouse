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
    private String id;
    private String pageId;
    private String parent;
    private String content;
    private UserInfoVO forUser;
    private UserInfoVO user;
    private Integer thumbsUp;
    private LocalDateTime updateTime;
    private LocalDateTime createTime;
    private List<CommonVO> children;

    public CommonVO(AppComments appComments) {
        this.id = String.valueOf(appComments.getId());
        this.pageId = String.valueOf(appComments.getPageId());
        this.parent = String.valueOf(appComments.getParent());
        this.content = appComments.getContent();
        this.thumbsUp = appComments.getThumbsUp();
        this.updateTime = appComments.getUpdateTime();
        this.createTime = appComments.getCreateTime();
        this.children = new ArrayList<>();
    }
}
