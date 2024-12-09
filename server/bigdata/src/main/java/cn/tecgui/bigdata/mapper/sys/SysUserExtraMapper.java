package cn.tecgui.bigdata.mapper.sys;

import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * @author LL318
 * @description 针对表【user_extra(用户拓展信息表)】的数据库操作Mapper
 * @createDate 2024-10-28 20:00:42
 * @Entity cn.tecgui.bigdata.domain.app.UserExtra
 */
@Mapper
public interface SysUserExtraMapper extends BaseMapper<SysUserExtra> {

    @MapKey(value = "uid")
    List<Map<String, Object>> selectMapByIds(List<Long> idList);

    String selectRoleById(Long id);

    String selectTypeById(Long id);

    long selectNumberWeeklyActive();

    List<NameValueVO> selectUserType();

    List<LabelValueBO> selectWeeklyCount();
}




