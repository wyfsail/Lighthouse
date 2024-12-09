package cn.tecgui.bigdata.service.app;

import cn.tecgui.bigdata.domain.app.AppMessage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author LL318
 * @description 针对表【app_message(消息表)】的数据库操作Service
 * @createDate 2024-11-14 19:40:45
 */
public interface AppMessageService extends IService<AppMessage> {

    boolean updateReadStatusByUidAndMessageId(String uid, String messageId);
}
