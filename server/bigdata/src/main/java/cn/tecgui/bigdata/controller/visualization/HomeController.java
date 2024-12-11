package cn.tecgui.bigdata.controller.visualization;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.BodyDataVO;
import cn.tecgui.bigdata.entity.vo.GenderBullyingVO;
import cn.tecgui.bigdata.service.visualization.BaseSelectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RequestMapping("/visualization/home")
@RestController
@Tag(name = "可视化首页接口")
public class HomeController {

    private final BaseSelectService baseSelectService;

    public HomeController(BaseSelectService baseSelectService) {
        this.baseSelectService = baseSelectService;
    }

    /**
     * 获取词云数据。
     *
     * @return 返回一个包含词云数据的SaResult对象，其中数据部分为LabelValueBO类型的列表，表示各个词及其对应的值。
     */
    @GetMapping("/word")
    @Operation(summary = "词云")
    public SaResult word() {
        List<LabelValueBO> words = baseSelectService.getWordsList();
        return SaResult.ok().setData(words);
    }

    /**
     * 获取性别比例。
     *
     * @return 返回一个包含性别比例的SaResult对象，其中数据部分是一个LabelValueBO列表，每个元素代表一种性别及其对应的数量。
     */
    @GetMapping("/gender")
    @Operation(summary = "性别比例")
    public SaResult gender() {
        List<GenderBullyingVO> result = baseSelectService.getGenderNumber();
        return SaResult.ok().setData(result);
    }

    /**
     * 获取性别比例。
     *
     * @return 返回一个包含性别比例的SaResult对象，其中数据部分是一个LabelValueBO列表，每个元素代表一种性别及其对应的数量。
     */
    @GetMapping("/body")
    @Operation(summary = "体重影响")
    public SaResult body() {
        List<BodyDataVO> result = baseSelectService.getBodyNumber();
        for (BodyDataVO vo : result) {
            System.out.println(vo);
            if(vo.getStatus().equals("Normal")){
                vo.setStatus("正常");
            }
            if(vo.getStatus().equals("Underweight")){
                vo.setStatus("过轻");
            }
            if(vo.getStatus().equals("Overweight")){
                vo.setStatus("过重");
            }
        }
        return SaResult.ok().setData(result);
    }
    
    /**
     * 获取年龄组数据。
     * @return 返回一个包含年龄组数据的SaResult对象，如果查询成功，则在SaResult的data字段中返回年龄组数据列表；否则返回错误信息。
     */
    @Operation(summary = "年龄数据分组")
    @GetMapping("/ageGroup")
    public SaResult ageGroup() {
        List<Map<String,Object>> result = baseSelectService.getAgeGroupData();
        return SaResult.ok().setData(result);
    }

    /**
     * 获取受帮助的次数。
     * @return 返回一个包含所有受帮助次数的列表，每个元素是一个Map，其中包含了具体的受帮助信息。
     */
    @Operation(summary = "受帮助的次数")
    @GetMapping("/kindness")
    public SaResult kindness() {
        List<Map<String,Object>> result = baseSelectService.getKindnessData();
        return SaResult.ok().setData(result);
    }

    /**
     * 获取受帮助的次数。
     * @return 返回一个包含所有受帮助次数的列表，每个元素是一个Map，其中包含了具体的受帮助信息。
     */
    @Operation(summary = "受帮助的影响")
    @GetMapping("/help")
    public SaResult help() {
        List<Map<String,Object>> result = baseSelectService.getHelpData();
        return SaResult.ok().setData(result);
    }

    /**
     * 分析比例。
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "分析比例")
    @GetMapping("/multiple")
    public SaResult multiple() {
        List<Map<String,Object>> result = baseSelectService.getMultipleData();
        return SaResult.ok().setData(result);
    }
}
