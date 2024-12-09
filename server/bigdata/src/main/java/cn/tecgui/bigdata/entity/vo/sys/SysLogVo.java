package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.domain.sys.SysLog;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SysLogVo {
    private Long id;
    private UserInfoVO user;
    private String msg;
    private String type;
    private String ip;
    private String ipType;
    private String ipRegion;
    private Long forObject;
    private String forType;
    private String extra;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Boolean status;


    public SysLogVo(SysLog log, UserInfoVO user) {
        this.id = log.getId();
        this.user = user;
        this.msg = log.getMsg();
        this.type = log.getType();
        this.ip = log.getIp();
        this.ipType = log.getIpType();
        this.ipRegion = log.getIpRegion();
        this.forObject = log.getForObject();
        this.forType = log.getForType();
        this.extra = log.getExtra();
        this.createTime = log.getCreateTime();
        this.updateTime = log.getUpdateTime();
        this.status = log.getStatus();
    }
}