package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppMoodLog;
import cn.tecgui.bigdata.mapper.app.AppMoodLogMapper;
import cn.tecgui.bigdata.service.app.AppMoodLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AppMoodLogServiceImpl extends ServiceImpl<AppMoodLogMapper, AppMoodLog> implements AppMoodLogService {
}

