package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.domain.app.AppThumbsUp;
import cn.tecgui.bigdata.entity.vo.app.ThumbsUpVO;
import cn.tecgui.bigdata.service.app.AppCommentsService;
import cn.tecgui.bigdata.service.app.AppPagesService;
import cn.tecgui.bigdata.service.app.AppThumbsUpService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/thumbsUp")
@Tag(name = "点赞相关接口")
public class ThumbsupController {
    
    private final AppCommentsService appCommentsService;
    private final AppPagesService appPagesService;
    private final AppThumbsUpService appThumbsUpService;

    public ThumbsupController(AppCommentsService appCommentsService, AppPagesService appPagesService, AppThumbsUpService appThumbsUpService) {
        this.appCommentsService = appCommentsService;
        this.appPagesService = appPagesService;
        this.appThumbsUpService = appThumbsUpService;
    }

    /**
     * 添加点赞。
     * 如果已经点赞则减少，没有点赞则增加
     * @return 如果成功，返回SaResult.ok()；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.THUMBSUP,msg = "点赞或取消",kind = OPerationEnum.UPDATE)
    @Operation(summary = "点赞或取消")
    @Transactional(rollbackFor = Exception.class)
    @PostMapping("/add")
    public SaResult addThumbsUp(@RequestBody ThumbsUpVO thumbsUpVO) {
        if(thumbsUpVO.getType().equals("page")){
            QueryWrapper<AppThumbsUp> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("for_type","page").eq("user",StpUtil.getLoginIdAsLong()).eq("for_uid",thumbsUpVO.getId());
            AppThumbsUp appThumbsUp = appThumbsUpService.getOne(queryWrapper);
            if(appThumbsUp == null){
                UpdateWrapper<AppPages> updateWrapper = new UpdateWrapper<>();
                updateWrapper.eq("user_uid",StpUtil.getLoginIdAsLong()).eq("id", StpUtil.getLoginIdAsLong());
                updateWrapper.setSql("thumbs_up_num=thumbs_up_num+1");
                appPagesService.update(updateWrapper);
                AppThumbsUp _appThumbsUp = new AppThumbsUp(StpUtil.getLoginIdAsLong(),"page",thumbsUpVO.getId());
                appThumbsUpService.save(_appThumbsUp);
                return SaResult.ok("成功").setData(true);
            }else {
                UpdateWrapper<AppPages> updateWrapper = new UpdateWrapper<>();
                updateWrapper.eq("id",thumbsUpVO.getId()).eq("user_uid", StpUtil.getLoginIdAsLong());
                updateWrapper.setSql("thumbs_up_num=thumbs_up_num-1");
                appPagesService.update(updateWrapper);
                appThumbsUpService.remove(queryWrapper);
                return SaResult.ok("取消点赞").setData(false);
            }
        }else if(thumbsUpVO.getType().equals("common")){
            QueryWrapper<AppThumbsUp> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("for_type","common").eq("user",StpUtil.getLoginIdAsLong()).eq("for_uid",thumbsUpVO.getId());
            AppThumbsUp appThumbsUp = appThumbsUpService.getOne(queryWrapper);
            if(appThumbsUp == null){
                UpdateWrapper<AppComments> updateWrapper = new UpdateWrapper<>();
                updateWrapper.eq("user_uid",StpUtil.getLoginIdAsLong()).eq("id",thumbsUpVO.getId());
                updateWrapper.setSql("thumbs_up_num=thumbs_up_num+1");
                appCommentsService.update(updateWrapper);
                AppThumbsUp _appThumbsUp = new AppThumbsUp(StpUtil.getLoginIdAsLong(),"page",thumbsUpVO.getId());
                appThumbsUpService.save(_appThumbsUp);
                return SaResult.ok("成功").setData(true);
            }else{
                UpdateWrapper<AppComments> updateWrapper = new UpdateWrapper<>();
                updateWrapper.eq("user_uid",StpUtil.getLoginIdAsLong()).eq("id",thumbsUpVO.getId());
                updateWrapper.setSql("thumbs_up_num=thumbs_up_num-1");
                appCommentsService.update(updateWrapper);
                appThumbsUpService.remove(queryWrapper);
                return SaResult.ok("取消点赞").setData(false);
            }
        }else{
            return SaResult.error("参数错误");
        }
    }
    
    /**
     * 获取点赞列表。
     * @return 返回一个包含所有点赞信息的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.THUMBSUP,msg = "获取点赞列表",kind = OPerationEnum.SELECT)
    @Operation(summary = "点赞列表")
    @GetMapping("/list")
    public SaResult listThumbsUp() {
        List<AppThumbsUp> list = appThumbsUpService.list();
        return SaResult.ok().setData(list);
    }
}
