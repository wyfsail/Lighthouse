package cn.tecgui.bigdata.mapper.app;

import cn.tecgui.bigdata.domain.app.AppMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author LL318
 * @description 针对表【app_message(消息表)】的数据库操作Mapper
 * @createDate 2024-11-14 19:40:45
 * @Entity cn.tecgui.bigdata.domain.app.AppMessage
 */
@Mapper
public interface AppMessageMapper extends BaseMapper<AppMessage> {

    int updateReadStatus(@Param("uid") String uid, @Param("msg") String msg);
}




