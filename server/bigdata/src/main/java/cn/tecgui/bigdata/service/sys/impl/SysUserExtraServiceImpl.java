package cn.tecgui.bigdata.service.sys.impl;

import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import cn.tecgui.bigdata.mapper.sys.SysUserExtraMapper;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author LL318
 * @description 针对表【user_extra(用户拓展信息表)】的数据库操作Service实现
 * @createDate 2024-10-28 20:00:42
 */
@Service
public class SysUserExtraServiceImpl extends ServiceImpl<SysUserExtraMapper, SysUserExtra>
        implements SysUserExtraService {
    private final SysUserExtraMapper sysUserExtraMapper;

    public SysUserExtraServiceImpl(SysUserExtraMapper sysUserExtraMapper) {
        this.sysUserExtraMapper = sysUserExtraMapper;
    }

    /**
     * 根据用户ID更新角色。
     *
     * @param userId 需要更新角色的用户ID。
     * @param roleId 新的用户角色ID。
     * @return 如果更新成功，返回影响的行数；否则抛出异常。
     */
    @Override
    public int updateRoleByUid(String userId, String roleId) {
        UpdateWrapper<SysUserExtra> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("uid", userId).set("user_role", roleId);
        return sysUserExtraMapper.update(updateWrapper);
    }

    /**
     * 根据用户ID更新用户类型。
     *
     * @param userId 需要更新的用户ID。
     * @param typeId 新的用户类型ID。
     * @return 如果更新成功，返回影响的行数；否则抛出异常。
     */
    @Override
    public int updateTypeByUid(String userId, String typeId) {
        UpdateWrapper<SysUserExtra> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("uid", userId).set("user_type", typeId);
        return sysUserExtraMapper.update(updateWrapper);
    }

    /**
     * 根据ID列表查询用户额外信息。
     *
     * @param idList 需要查询的用户ID列表。
     * @return 返回一个包含所有查询到的用户额外信息的列表，如果没有找到任何用户额外信息，则返回空列表。
     */
    @Override
    public List<Map<String, Object>> selectListByIds(List<Long> idList) {
        return sysUserExtraMapper.selectMapByIds(idList);
    }

    /**
     * 检查用户是否存在，如果不存在则创建新的用户。
     *
     * @param uid 需要检查的用户ID。
     */
    @Override
    public void notExitSave(Long uid) {
        QueryWrapper<SysUserExtra> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid", uid);
        SysUserExtra sysUserExtra = sysUserExtraMapper.selectOne(queryWrapper);
        if (sysUserExtra == null) {
            SysUserExtra user = new SysUserExtra(uid, 1, 1, 1);
            sysUserExtraMapper.insert(user);
        }
    }

    @Override
    public String selectTypeById(Long id) {
        return sysUserExtraMapper.selectRoleById(id);
    }

    @Override
    public String selectRoleById(Long id) {
        return sysUserExtraMapper.selectTypeById(id);
    }

    @Override
    public long selectNumberWeeklyActive() {
        return sysUserExtraMapper.selectNumberWeeklyActive();
    }

    @Override
    public List<NameValueVO> selectUserDistribution() {
        return sysUserExtraMapper.selectUserType();
    }

    @Override
    public List<LabelValueBO> selectWeeklyCount() {
        return sysUserExtraMapper.selectWeeklyCount();
    }
}




