package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppMessage;
import cn.tecgui.bigdata.mapper.app.AppMessageMapper;
import cn.tecgui.bigdata.service.app.AppMessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author LL318
 * @description 针对表【app_message(消息表)】的数据库操作Service实现
 * @createDate 2024-11-14 19:40:45
 */
@Service
public class AppMessageServiceImpl extends ServiceImpl<AppMessageMapper, AppMessage>
        implements AppMessageService {

    private final AppMessageMapper appMessageMapper;

    public AppMessageServiceImpl(AppMessageMapper appMessageMapper) {
        this.appMessageMapper = appMessageMapper;
    }

    /**
     * 根据用户ID和消息ID更新阅读状态。
     *
     * @param uid       用户的唯一标识符。
     * @param messageId 消息的唯一标识符。
     * @return 如果成功更新阅读状态，返回true；否则返回false。
     */
    @Override
    public boolean updateReadStatusByUidAndMessageId(String uid, String messageId) {
        int num = appMessageMapper.updateReadStatus(uid, messageId);
        return num > 0;
    }
}




