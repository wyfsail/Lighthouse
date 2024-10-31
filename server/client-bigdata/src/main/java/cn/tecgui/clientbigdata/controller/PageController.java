package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.domain.AppPages;
import cn.tecgui.clientbigdata.entity.vo.AppCreatePageVo;
import cn.tecgui.clientbigdata.service.AppPagesService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/page")
public class PageController {
    private final AppPagesService appPagesService;

    public PageController(AppPagesService appPagesService) {
        this.appPagesService = appPagesService;
    }

    /**
     * 添加新的数据。
     *
     * @return 如果添加成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @PostMapping("/add")
    public SaResult add(AppCreatePageVo pageVo) {
        AppPages appPages = new AppPages(pageVo, StpUtil.getLoginIdAsLong());
        if (appPagesService.save(appPages)) {
            return SaResult.ok("添加成功");
        } else {
            return SaResult.error("添加失败");
        }
    }

    /**
     * 获取指定页数和大小的列表。
     *
     * @param current 当前页数。
     * @param size    每页的大小。
     * @return 返回一个包含请求结果的SaResult对象。
     */
    @PostMapping("/list")
    public SaResult list(int current, int size) {
        Page<AppPages> list = appPagesService.page(new Page<>(current, size));
        return SaResult.ok().setData(list);
    }

    /**
     * 更新操作。
     *
     * @return 返回一个表示成功的SaResult对象。
     */
    @PostMapping("/update")
    public SaResult update(AppPages appPages) {
        if (appPagesService.updateById(appPages)) {
            return SaResult.ok("更新成功");
        } else {
            return SaResult.error("更新失败");
        }
    }

    /**
     * 删除操作。
     *
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @PostMapping("/delete")
    public SaResult delete(String id) {
        if (appPagesService.removeById(id)) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }
}
