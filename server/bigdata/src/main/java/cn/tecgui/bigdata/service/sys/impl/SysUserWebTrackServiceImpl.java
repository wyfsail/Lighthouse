package cn.tecgui.bigdata.service.sys.impl;

import cn.hutool.core.util.StrUtil;
import cn.tecgui.bigdata.domain.sys.SysUserWebTrack;
import cn.tecgui.bigdata.entity.bo.UserTrackMetrics;
import cn.tecgui.bigdata.entity.vo.sys.UserTrackAggregate;
import cn.tecgui.bigdata.mapper.sys.SysUserWebTrackMapper;
import cn.tecgui.bigdata.service.sys.SysUserWebTrackService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class SysUserWebTrackServiceImpl extends ServiceImpl<SysUserWebTrackMapper, SysUserWebTrack>
        implements SysUserWebTrackService {

    private final SysUserWebTrackMapper sysUserWebTrackMapper;

    public SysUserWebTrackServiceImpl(SysUserWebTrackMapper sysUserWebTrackMapper) {
        this.sysUserWebTrackMapper = sysUserWebTrackMapper;
    }

    @Override
    public SysUserWebTrack findByUid(Long uid) {
        if (uid == null) {
            return null;
        }
        return lambdaQuery().eq(SysUserWebTrack::getUid, uid).one();
    }

    @Override
    public void upsert(Long uid, UserTrackMetrics metrics) {
        if (uid == null || metrics == null) {
            return;
        }
        SysUserWebTrack base = findByUid(uid);
        if (base == null) {
            base = new SysUserWebTrack();
            base.setUid(uid);
            base.setPvCount(metrics.getPvCount());
            base.setClickCount(metrics.getClickCount());
            base.setErrorCount(metrics.getErrorCount());
            base.setDwellCount(metrics.getDwellCount());
            base.setLastEventTime(metrics.getLastEventTime() > 0 ? new Date(metrics.getLastEventTime()) : null);
            base.setLastPageUrl(metrics.getLastPageUrl());
            base.setCreateTime(new Date());
            base.setUpdateTime(new Date());
            save(base);
        } else {
            base.setPvCount((base.getPvCount() == null ? 0 : base.getPvCount()) + metrics.getPvCount());
            base.setClickCount((base.getClickCount() == null ? 0 : base.getClickCount()) + metrics.getClickCount());
            base.setErrorCount((base.getErrorCount() == null ? 0 : base.getErrorCount()) + metrics.getErrorCount());
            base.setDwellCount((base.getDwellCount() == null ? 0 : base.getDwellCount()) + metrics.getDwellCount());
            if (metrics.getLastEventTime() > 0) {
                Date last = base.getLastEventTime();
                if (last == null || metrics.getLastEventTime() > last.getTime()) {
                    base.setLastEventTime(new Date(metrics.getLastEventTime()));
                    base.setLastPageUrl(metrics.getLastPageUrl());
                }
            } else if (StrUtil.isNotBlank(metrics.getLastPageUrl())) {
                base.setLastPageUrl(metrics.getLastPageUrl());
            }
            base.setUpdateTime(new Date());
            updateById(base);
        }
    }

    @Override
    public UserTrackAggregate aggregateTotals() {
        return sysUserWebTrackMapper.selectTotals();
    }
}

