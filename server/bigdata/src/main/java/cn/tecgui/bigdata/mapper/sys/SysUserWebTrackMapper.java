package cn.tecgui.bigdata.mapper.sys;

import cn.tecgui.bigdata.domain.sys.SysUserWebTrack;
import cn.tecgui.bigdata.entity.vo.sys.UserTrackAggregate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 用户埋点汇总Mapper
 */
@Mapper
public interface SysUserWebTrackMapper extends BaseMapper<SysUserWebTrack> {

    @Select("SELECT " +
            "COALESCE(SUM(pv_count),0) AS pv_count, " +
            "COALESCE(SUM(click_count),0) AS click_count, " +
            "COALESCE(SUM(error_count),0) AS error_count, " +
            "COALESCE(SUM(dwell_count),0) AS dwell_count " +
            "FROM sys_user_web_track")
    UserTrackAggregate selectTotals();
}

