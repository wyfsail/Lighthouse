package cn.tecgui.bigdata.service.sys.impl;

import cn.tecgui.bigdata.domain.sys.SysAnnouncement;
import cn.tecgui.bigdata.mapper.sys.SysAnnouncementMapper;
import cn.tecgui.bigdata.service.sys.SysAnnouncementService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 系统通知公告Service实现
 */
@Service
public class SysAnnouncementServiceImpl extends ServiceImpl<SysAnnouncementMapper, SysAnnouncement>
        implements SysAnnouncementService {
}


