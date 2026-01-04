package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.entity.vo.app.CommentCreateVo;
import cn.tecgui.bigdata.entity.vo.app.CommonVO;
import cn.tecgui.bigdata.service.app.AppCommentsService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.github.houbb.sensitive.word.core.SensitiveWordHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@Tag(name = "评论接口")
public class CommentController {
    private final AppCommentsService appCommentsService;

    public CommentController(AppCommentsService appCommentsService) {
        this.appCommentsService = appCommentsService;
    }

    /**
     * 添加新的数据。
     *
     * @return 如果添加成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.COMMON, msg = "添加评论", kind = OPerationEnum.INSERT)
    @Operation(summary = "添加评论")
    @PostMapping("/add")
    public SaResult add(@RequestBody CommentCreateVo appComment) {
        if (appComment.getContent().isEmpty()) {
            return SaResult.error("评论内容不能为空");
        }
        //敏感词替换
        String old = appComment.getContent();
        String result = SensitiveWordHelper.replace(appComment.getContent());
        appComment.setContent(result);
        AppComments comments = new AppComments(appComment);
        comments.setUserUid(StpUtil.getLoginIdAsLong());
        if (appCommentsService.save(comments)) {
            if (!old.equals(result)) {
                return SaResult.ok("评论成功,已替换铭敏感词");
            }
            return SaResult.ok("评论成功");
        } else {
            return SaResult.error("评论失败");
        }
    }

    /**
     * 获取指定页数和大小的列表。
     *
     * @param current 当前页数。
     * @param size    每页的大小。
     * @return 返回一个包含请求结果的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "获取文章列表", kind = OPerationEnum.SELECT)
    @Operation(summary = "获取评论列表")
    @GetMapping("/list")
    public SaResult list(int current, int size) {
        Page<AppComments> list = appCommentsService.page(new Page<AppComments>(current, size));
        return SaResult.ok().setData(list);
    }

    /**
     * 更新操作。
     *
     * @return 返回一个表示成功的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "更新文章", kind = OPerationEnum.UPDATE)
    @Operation(summary = "更新评论")
    @PostMapping("/update")
    public SaResult update(@RequestBody AppComments appComments) {
        if (appComments.getContent().isEmpty()) {
            return SaResult.error("评论内容不能为空");
        }
        appComments.setUserUid(StpUtil.getLoginIdAsLong());
        //敏感词替换
        appComments.setContent(SensitiveWordHelper.replace(appComments.getContent()));
        if (appCommentsService.updateById(appComments)) {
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
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "删除文章", kind = OPerationEnum.DELETE)
    @Operation(summary = "删除评论")
    @PostMapping("/delete")
    public SaResult delete(@RequestBody java.util.Map<String, String> params) {
        String id = params.get("id");
        if (id == null) {
            return SaResult.error("id为空");
        }
        if (appCommentsService.removeById(id)) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }

    /**
     * 获取指定id的页面列表。
     *
     * @param id 需要获取页面列表的id。
     * @return 如果成功，返回包含页面列表的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "指定{id}文章列表", kind = OPerationEnum.OTHER)
    @Operation(summary = "获取文章评论列表")
    @GetMapping("/pageList")
    public SaResult pageList(@Param("id") String id) throws JsonProcessingException {
        List<CommonVO> list = appCommentsService.selectCommonByPageId(id);
        return SaResult.ok().setData(list);
    }
}
