package cn.tecgui.bigdata.controller.visualization;

import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.TypeReference;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.BodyDataVO;
import cn.tecgui.bigdata.entity.vo.GenderBullyingVO;
import cn.tecgui.bigdata.service.sys.SysLogService;
import cn.tecgui.bigdata.service.visualization.BaseSelectService;
import com.anwen.mongo.mapper.BaseMapper;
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

    private final BaseMapper baseMapper;
    private final BaseSelectService baseSelectService;
    private final SysLogService sysLogService;

    public HomeController(BaseMapper baseMapper, BaseSelectService baseSelectService, SysLogService sysLogService) {
        this.baseMapper = baseMapper;
        this.baseSelectService = baseSelectService;
        this.sysLogService = sysLogService;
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

    /**
     * 日志数量。
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "日志数量")
    @GetMapping("/logNumber")
    public SaResult logNumber() {
        long result=sysLogService.count();
        return SaResult.ok().setData(result);
    }

    /**
     * 事件数量。
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "事件数量")
    @GetMapping("/eventNumber")
    public SaResult eventNumber() {
        long result= baseMapper.count("linkedhashmap");
        result+= baseMapper.count("base_info");
        return SaResult.ok().setData(result);
    }

    /**
     * 事件数量。
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "数据数量")
    @GetMapping("/dataNumber")
    public SaResult dataNumber() {
        long result=baseSelectService.selectDataCount();
        return SaResult.ok().setData(result);
    }

    /**
     * 分析心理状态
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "分析心理状态")
    @GetMapping("/psychological")
    public SaResult psychologicalData() {
        List<Map<String,Object>> result=baseSelectService.selectPsychologicalData();
        return SaResult.ok().setData(result);
    }

    /**
     * 分析心理状态
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "缺勤天数与校内和校外霸凌比率之间的关系")
    @GetMapping("/absence")
    public SaResult absenceData() {
        List<Map<String,Object>> result=baseSelectService.selectAbsenceData();
        return SaResult.ok().setData(result);
    }

    /**
     * 分析心理状态
     * @return 返回一个包含多个数据的结果集，结果集中的数据以键值对的形式存在。
     */
    @Operation(summary = "不同父母了解情况（ParentsAware）的孩子孤独感和善意行为表现次数的分布情况")
    @GetMapping("/awareness")
    public SaResult awarenessData() {
        List<Map<String,Object>> result=baseSelectService.selectAwarenessData();
        return SaResult.ok().setData(result);
    }
}
