package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppGameRecord;
import cn.tecgui.bigdata.mapper.app.AppGameRecordMapper;
import cn.tecgui.bigdata.service.app.AppGameRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AppGameRecordServiceImpl extends ServiceImpl<AppGameRecordMapper, AppGameRecord> implements AppGameRecordService {
}
