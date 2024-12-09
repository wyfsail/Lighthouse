package cn.tecgui.bigdata.service.sys;

import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author LL318
 * @description 针对表【user_extra(用户拓展信息表)】的数据库操作Service
 * @createDate 2024-10-28 20:00:42
 */
@Service
public interface SysUserExtraService extends IService<SysUserExtra> {

    int updateRoleByUid(String userId, String roleId);

    int updateTypeByUid(String userId, String typeId);

    List<Map<String, Object>> selectListByIds(List<Long> idList);

    void notExitSave(Long uid);

    String selectTypeById(Long id);

    String selectRoleById(Long id);

    long selectNumberWeeklyActive();

    List<NameValueVO> selectUserDistribution();

    List<LabelValueBO> selectWeeklyCount();
}
