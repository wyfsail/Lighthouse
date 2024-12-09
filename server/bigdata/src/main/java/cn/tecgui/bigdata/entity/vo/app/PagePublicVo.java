package cn.tecgui.bigdata.entity.vo.app;

import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.vo.sys.UserNameVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagePublicVo implements Serializable {
    private Long id;
    private Long userUid;
    private String title;
    private String content;
    private Integer commonNum;
    private Integer thumbsUpNum;
    private LocalDateTime updateTime;
    private LocalDateTime createTime;
    private UserNameVO user;
    private String topic;
    private String type;

    public PagePublicVo(AppPages pages) {
        this.commonNum = pages.getCommonNum();
        this.thumbsUpNum = pages.getThumbsUpNum();
        this.updateTime = pages.getUpdateTime();
        this.createTime = pages.getCreateTime();
        this.id = pages.getId();
        this.title = pages.getTitle();
        this.content = pages.getContent();
        this.topic = pages.getTopic();
        this.type = pages.getType();
        this.user = new UserNameVO();
        this.userUid = pages.getUserUid();
    }
}
