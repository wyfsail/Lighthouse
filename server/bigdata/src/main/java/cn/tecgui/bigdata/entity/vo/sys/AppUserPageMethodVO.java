package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUserPageMethodVO {
    private Long id;
    private Long page;
    private UserInfoVO user;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long totalTime;
    private Boolean isCommon;
    private Boolean isThumbsUp;

    public AppUserPageMethodVO(AppUserPageMethod item, UserInfoVO user) {
        this.id = item.getId();
        this.page = item.getPage();
        this.startTime = item.getStartTime();
        this.endTime = item.getEndTime();
        this.totalTime = item.getTotalTime();
        this.isCommon = item.getIsCommon() > 0;
        this.isThumbsUp = item.getIsThumbsUp() > 0;
        this.user = user;
    }
}
