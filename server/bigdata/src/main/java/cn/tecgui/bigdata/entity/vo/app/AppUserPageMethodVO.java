package cn.tecgui.bigdata.entity.vo.app;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUserPageMethodVO {
    private String startTime;
    private String endTime;
    private Long id;
    private boolean isCommon;
    private boolean isThumbsUp;
}
