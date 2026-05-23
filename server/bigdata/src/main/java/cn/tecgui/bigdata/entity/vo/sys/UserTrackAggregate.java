package cn.tecgui.bigdata.entity.vo.sys;

import lombok.Data;

@Data
public class UserTrackAggregate {
    private Long pvCount;
    private Long clickCount;
    private Long errorCount;
    private Long dwellCount;
}

