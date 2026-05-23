package cn.tecgui.bigdata.service.sys;

import cn.tecgui.bigdata.domain.sys.SysUserWebTrack;
import cn.tecgui.bigdata.entity.bo.UserTrackMetrics;
import cn.tecgui.bigdata.entity.vo.sys.UserTrackAggregate;
import com.baomidou.mybatisplus.extension.service.IService;

public interface SysUserWebTrackService extends IService<SysUserWebTrack> {

    SysUserWebTrack findByUid(Long uid);

    void upsert(Long uid, UserTrackMetrics metrics);

    UserTrackAggregate aggregateTotals();
}

