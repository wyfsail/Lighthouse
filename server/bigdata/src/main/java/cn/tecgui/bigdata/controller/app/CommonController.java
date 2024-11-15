package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppCommon;
import cn.tecgui.bigdata.entity.vo.app.CommonVO;
import cn.tecgui.bigdata.service.app.AppCommonService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.houbb.sensitive.word.core.SensitiveWordHelper;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/common")
@Tag(name = "评论接口")
public class CommonController {
    private final AppCommonService appCommonService;

    public CommonController(AppCommonService appCommonService) {
        this.appCommonService = appCommonService;
    }

    /**
     * 添加新的数据。
     * @return 如果添加成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.COMMON,msg = "添加评论",kind = OperationEnum.INSERT)
    @PostMapping("/add")
    public SaResult add(AppCommon appCommon){
        if(appCommon.getContent().isEmpty()){
            return SaResult.error("评论内容不能为空");
        }
        appCommon.setUserUid(StpUtil.getLoginIdAsLong());
        //敏感词替换
        appCommon.setContent(SensitiveWordHelper.replace(appCommon.getContent()));
        appCommon.setCreateTime(LocalDateTime.now());
        if(appCommonService.save(appCommon)){
            return SaResult.ok("评论成功");
        }else{
            return SaResult.error("评论失败");
        }
    }

    /**
     * 获取指定页数和大小的列表。
     * @param current 当前页数。
     * @param size 每页的大小。
     * @return 返回一个包含请求结果的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE,msg = "获取文章列表",kind = OperationEnum.SELECT)
    @GetMapping("/list")
    public SaResult list(int current,int size){
        Page<AppCommon> list=appCommonService.page(new Page<AppCommon>(current,size));
        return SaResult.ok().setData(list);
    }
    
    /**
     * 更新操作。
     * @return 返回一个表示成功的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE,msg = "更新文章",kind = OperationEnum.UPDATE)
    @PostMapping("/update")
    public SaResult update(AppCommon appCommon){
        if(appCommon.getContent().isEmpty()){
            return SaResult.error("评论内容不能为空");
        }
        appCommon.setUserUid(StpUtil.getLoginIdAsLong());
        //敏感词替换
        appCommon.setContent(SensitiveWordHelper.replace(appCommon.getContent()));
        if(appCommonService.updateById(appCommon)){
            return SaResult.ok("更新失败");
        }else{
            return SaResult.error("更新成功");
        }
    }

    /**
     * 删除操作。
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE,msg = "删除文章",kind = OperationEnum.DELETE)
    @PostMapping("/delete")
    public SaResult delete(String id){
        if(appCommonService.removeById(id)){
            return SaResult.ok();
        }else{
            return SaResult.error();
        }
    }

    /**
     * 获取指定id的页面列表。
     * @param id 需要获取页面列表的id。
     * @return 如果成功，返回包含页面列表的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE,msg = "指定{id}文章列表",kind = OperationEnum.OTHER)
    @GetMapping("/pageList")
    public SaResult pageList(@Param("id") String id){
        List<CommonVO> list=appCommonService.selectCommonByPageId(id);
        return SaResult.ok().setData(list);
    }
}
