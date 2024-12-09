package cn.tecgui.sso.service.impl;

import cn.tecgui.sso.domain.LogUser;
import cn.tecgui.sso.mapper.LogUserMapper;
import cn.tecgui.sso.service.LogUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author LL318
 * @description 针对表【log_user】的数据库操作Service实现
 * @createDate 2024-10-17 12:23:08
 */
@Service
public class LogUserServiceImpl extends ServiceImpl<LogUserMapper, LogUser>
        implements LogUserService {

    private final LogUserMapper logUserMapper;

    public LogUserServiceImpl(LogUserMapper logUserMapper) {
        this.logUserMapper = logUserMapper;
    }

    @Override
    public void insertLogUser(LogUser logUser) {
        logUserMapper.insert(logUser);
    }
}




