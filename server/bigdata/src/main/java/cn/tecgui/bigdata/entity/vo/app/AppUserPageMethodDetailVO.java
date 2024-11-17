package cn.tecgui.bigdata.entity.vo.app;

import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.vo.sys.UserPublicInfoVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUserPageMethodDetailVO {
    private UserPublicInfoVO user;
    private AppPages page;
    private String startTime;
    private String endTime;
    private Long id;
    private boolean isCommon;
    private boolean isThumbsUp;
}
