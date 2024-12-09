package cn.tecgui.sso.mapper;

import cn.tecgui.sso.domain.LogUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author LL318
 * @description 针对表【log_user】的数据库操作Mapper
 * @createDate 2024-10-17 12:23:08
 * @Entity cn.tecgui.sso.domain.LogUser
 */
@Mapper
public interface LogUserMapper extends BaseMapper<LogUser> {

}




