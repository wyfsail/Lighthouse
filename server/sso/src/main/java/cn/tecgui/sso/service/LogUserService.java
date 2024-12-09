package cn.tecgui.sso.service;

import cn.tecgui.sso.domain.LogUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author LL318
 * @description 针对表【log_user】的数据库操作Service
 * @createDate 2024-10-17 12:23:08
 */
public interface LogUserService extends IService<LogUser> {
    void insertLogUser(LogUser logUser);
}
