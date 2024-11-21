package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.domain.sys.SysLog;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class SysLogVO{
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


    public SysLogVO(SysLog log,UserInfoVO user){
        this.id = log.getId();
        this.user =user;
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