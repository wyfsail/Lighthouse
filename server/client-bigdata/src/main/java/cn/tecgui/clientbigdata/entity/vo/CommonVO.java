package cn.tecgui.clientbigdata.entity.vo;

import cn.tecgui.clientbigdata.domain.AppCommon;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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

    public CommonVO(AppCommon appCommon) {
        this.id = appCommon.getId();
        this.pageId = appCommon.getPageId();
        this.parent = appCommon.getParent();
        this.content = appCommon.getContent();
        this.forUser = appCommon.getForUser();
        this.thumbsUp = appCommon.getThumbsUp();
        this.updateTime = appCommon.getUpdateTime();
        this.createTime = appCommon.getCreateTime();
        this.children = new ArrayList<>();
    }
}
