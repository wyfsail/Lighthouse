package cn.tecgui.clientbigdata.service;

import cn.tecgui.clientbigdata.domain.AppPages;
import cn.tecgui.clientbigdata.entity.vo.PagePublicVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author LL318
* @description 针对表【app_pages(贴子)】的数据库操作Service
* @createDate 2024-10-30 14:25:34
*/
public interface AppPagesService extends IService<AppPages> {

    List<AppPages> selectHomeList();

    List<PagePublicVo> selectMyPageList(long loginIdAsLong);
}
