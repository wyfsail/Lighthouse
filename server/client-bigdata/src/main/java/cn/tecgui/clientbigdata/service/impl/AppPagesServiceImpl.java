package cn.tecgui.clientbigdata.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.clientbigdata.domain.AppPages;
import cn.tecgui.clientbigdata.service.AppPagesService;
import cn.tecgui.clientbigdata.mapper.AppPagesMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
* @author LL318
* @description 针对表【app_pages(贴子)】的数据库操作Service实现
* @createDate 2024-10-30 14:25:34
*/
@Service
public class AppPagesServiceImpl extends ServiceImpl<AppPagesMapper, AppPages>
    implements AppPagesService{
    private final AppPagesMapper mapper;

    public AppPagesServiceImpl(AppPagesMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public List<AppPages> selectHomeList() {
        return mapper.selectRandomList();
    }
}




