package cn.tecgui.bigdata.service.sys.impl;

import cn.tecgui.bigdata.domain.app.UserExtra;
import cn.tecgui.bigdata.mapper.sys.UserExtraMapper;
import cn.tecgui.bigdata.service.sys.UserExtraService;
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
public class UserExtraServiceImpl extends ServiceImpl<UserExtraMapper, UserExtra>
    implements UserExtraService{
    private final UserExtraMapper userExtraMapper;

    public UserExtraServiceImpl(UserExtraMapper userExtraMapper) {
        this.userExtraMapper = userExtraMapper;
    }

    /**
     * 根据用户ID更新角色。
     * @param userId 需要更新角色的用户ID。
     * @param roleId 新的用户角色ID。
     * @return 如果更新成功，返回影响的行数；否则抛出异常。
     */
    @Override
    public int updateRoleByUid(String userId,String roleId) {
        UpdateWrapper<UserExtra> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("uid", userId).set("user_role", roleId);
        return  userExtraMapper.update(updateWrapper);
    }

    /**
     * 根据用户ID更新用户类型。
     * @param userId 需要更新的用户ID。
     * @param typeId 新的用户类型ID。
     * @return 如果更新成功，返回影响的行数；否则抛出异常。
     */
    @Override
    public int updateTypeByUid(String userId, String typeId) {
        UpdateWrapper<UserExtra> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("uid", userId).set("user_type", typeId);
        return  userExtraMapper.update(updateWrapper);
    }

    /**
     * 根据ID列表查询用户额外信息。
     * @param idList 需要查询的用户ID列表。
     * @return 返回一个包含所有查询到的用户额外信息的列表，如果没有找到任何用户额外信息，则返回空列表。
     */
    @Override
    public List<Map<String,Object>> selectListByIds(List<Long> idList) {
        return userExtraMapper.selectMapByIds(idList);
    }

    /**
     * 检查用户是否存在，如果不存在则创建新的用户。
     * @param uid 需要检查的用户ID。
     */
    @Override
    public void notExitSave(Long uid) {
        QueryWrapper<UserExtra> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid", uid);
        UserExtra userExtra = userExtraMapper.selectOne(queryWrapper);
        if(userExtra == null) {
          UserExtra user = new UserExtra(uid,1,1,1);
         userExtraMapper.insert(user);
        }
    }

    @Override
    public String selectTypeById(Long id) {
        return userExtraMapper.selectRoleById(id);
    }

    @Override
    public String selectRoleById(Long id) {
        return userExtraMapper.selectTypeById(id);
    }

    @Override
    public long selectNumberWeeklyActive() {
        return userExtraMapper.selectNumberWeeklyActive();
    }
}




