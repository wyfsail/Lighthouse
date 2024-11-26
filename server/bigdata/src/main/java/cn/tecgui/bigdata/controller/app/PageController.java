package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppPageTopic;
import cn.tecgui.bigdata.domain.app.AppPageType;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.bo.ModelPageBO;
import cn.tecgui.bigdata.entity.vo.app.AppCreatePageVo;
import cn.tecgui.bigdata.entity.vo.app.PagePublicVo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import cn.tecgui.bigdata.service.app.AppPageTopicService;
import cn.tecgui.bigdata.service.app.AppPageTypeService;
import cn.tecgui.bigdata.service.app.AppPagesService;
import cn.tecgui.bigdata.utils.RedisUtils;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.anwen.mongo.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.houbb.sensitive.word.core.SensitiveWordHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/page")
@Tag(name="文章接口")
public class PageController {
    @Value("${flask.url}")
    private String flaskUrl;
    
    private final AppInfoUtils appInfoUtils;
    private final RedisUtils redisUtils;
    private final AppPagesService appPagesService;
    private final AppPageTypeService appPageTypeService;
    private final AppPageTopicService appPageTopicService;
    private final RestTemplate restTemplate;

    public PageController(AppInfoUtils appInfoUtils, RedisUtils redisUtils, AppPagesService appPagesService, AppPageTypeService appPageTypeService, AppPageTopicService appPageTopicService, RestTemplate restTemplate) {
        this.appInfoUtils = appInfoUtils;
        this.redisUtils = redisUtils;
        this.appPagesService = appPagesService;
        this.appPageTypeService = appPageTypeService;
        this.appPageTopicService = appPageTopicService;
        this.restTemplate = restTemplate;
    }

    /**
     * 添加新的数据。
     *
     * @return 如果添加成功，返回一个表示成功的SaResult对象；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "新增文章")
    @Operation(summary = "新增文章")
    @PostMapping("/add")
    public SaResult add(@RequestBody AppCreatePageVo pageVo) {
        if(pageVo.getContent().isEmpty()){
            return SaResult.ok("内容不能为空");
        }
        //敏感词替换
        String replaceContent=SensitiveWordHelper.replace(pageVo.getContent());
        pageVo.setContent(replaceContent);
        AppPages appPages = new AppPages(pageVo, StpUtil.getLoginIdAsLong());
        if (appPagesService.save(appPages)) {
            if(replaceContent.equals(appPages.getContent())){
                return SaResult.ok("添加成功");
            }else{
                return SaResult.ok("添加成功,已替换文章内敏感词汇");
            }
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
    @OperationLog(type = LogTypeEnum.PAGE,msg = "文章列表")
    @Operation(summary = "文章列表")
    @GetMapping("/list")
    public SaResult list(int current, int size) {
        Page<AppPages> list = appPagesService.page(new Page<>(current, size));
        return SaResult.ok().setData(list);
    }

    /**
     * 更新操作。
     *
     * @return 返回一个表示成功的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "更新文章")
    @Operation(summary = "更新文章")
    @PostMapping("/update")
    public SaResult update(@RequestBody AppPages appPages) {
        if(appPages.getContent().isEmpty()){
            return SaResult.ok("内容不能为空");
        }
        //敏感词替换
        appPages.setContent(SensitiveWordHelper.replace(appPages.getContent()));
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
    @OperationLog(type = LogTypeEnum.PAGE,msg = "删除文章")
    @Operation(summary = "删除文章")
    @PostMapping("/delete")
    public SaResult delete(String id) {
        if (appPagesService.removeById(id)) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }

    /**
     * 获取首页列表。
     * @return 返回一个包含首页列表的SaResult对象，如果成功，则数据部分为PagePublicVo对象的列表；否则抛出JsonProcessingException异常。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "获取首页文章列表")
    @Operation(summary = "首页文章")
    @GetMapping("/home")
    public SaResult homeTenList() throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        List<AppPages> result;
        try{
            Map<String, Object> params = new HashMap<>();
            params.put("uid",StpUtil.getLoginIdAsLong());
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String,Object>> entity = new HttpEntity<>(params, headers);
            ModelPageBO flaskResult=restTemplate.postForObject(flaskUrl+"/page",entity,ModelPageBO.class);
            assert flaskResult != null;
            result = appPagesService.flaskList(flaskResult.getIds());
        }catch (Exception e){
            result=appPagesService.selectHomeList();
        }
        List<PagePublicVo> resultList = new ArrayList<>();
        for (AppPages pages : result) {
            String json = redisUtils.get("cache:info:" + String.valueOf(pages.getUserUid()));
            ObjectMapper om = new ObjectMapper();
            Map<String, Object> userInfo = new HashMap<>();
            if (json == null) {
                map.put("uid", String.valueOf(pages.getUserUid()));
                map.put("cn-tecgui", StpUtil.getTokenValue());
                Object resData = SaSsoUtil.getData("/sso/getUserData", map);
                SaResult temp = om.readValue((String) resData, SaResult.class);
                json = om.writeValueAsString(temp.getData());
                userInfo = om.readValue((String) json, Map.class);
                long timeout = 1;
                redisUtils.setEx("cache:info:" + String.valueOf(pages.getUserUid()), json, timeout, TimeUnit.HOURS);
            } else {
                userInfo = om.readValue((String) json, Map.class);
            }
            PagePublicVo vo = new PagePublicVo(pages);
            vo.getUser().setName((String) userInfo.get("nickName"));
            vo.getUser().setAvatar((String) userInfo.get("avatar"));
            vo.getUser().setUid(String.valueOf(userInfo.get("id")));
            resultList.add(vo);
        }
        return SaResult.ok().setData(resultList);
    }


    /**
     * 获取我的页面列表。
     * @return 返回一个SaResult对象，表示操作成功。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "获取我的文章")
    @Operation(summary = "获取我的文章")
    @GetMapping("/myPageList")
    public SaResult myPageList() {
        return SaResult.ok().setData(appPagesService.selectMyPageList(StpUtil.getLoginIdAsLong()));
    }


    /**
     * 获取文章详情。
     * @param id 需要查询的文章id。
     * @return 返回包含文章详细信息的SaResult对象，如果获取失败则抛出JsonProcessingException异常。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "获取文章详情")
    @Operation(summary = "获取文章详情")
    @GetMapping("/detail")
    public SaResult detail(Integer id) throws JsonProcessingException {
        AppPages page = appPagesService.getById(id);
        UserInfoVO userInfo= appInfoUtils.getUserInfo(String.valueOf(page.getUserUid()));
        PagePublicVo vo = new PagePublicVo(page);
        vo.getUser().setName(userInfo.getNickname());
        vo.getUser().setAvatar(userInfo.getAvatar());
        vo.getUser().setUid(String.valueOf(userInfo.getUid()));
        return SaResult.ok().setData(vo);
    }
    
    /**
     * 获取文章详情。
     * @return 返回一个包含所有文章类型的列表，每个类型包括名称和值（即ID）。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "获取文章分类列表")
    @Operation(summary = "获取文章分类列表")
    @GetMapping("/type/list")
    public SaResult typeList() {
        List<AppPageType> typeList=appPageTypeService.list();
        List<NameValueVO> result=new ArrayList<>();
        for (AppPageType appPageType : typeList) {
            NameValueVO vo = new NameValueVO();
            vo.setName(appPageType.getName());
            vo.setValue(String.valueOf(appPageType.getId()));
            result.add(vo);
        }
        return SaResult.ok().setData(result);
    }

    /**
     * 获取文章详情。
     * @return 返回一个包含所有文章类型的列表，每个类型包括名称和值（即ID）。
     */
    @OperationLog(type = LogTypeEnum.PAGE,msg = "获取文章话题列表")
    @Operation(summary = "获取文章话题列表")
    @GetMapping("/topic/list")
    public SaResult topicList() {
        List<AppPageTopic> typeList=appPageTopicService.list();
        List<NameValueVO> result=new ArrayList<>();
        for (AppPageTopic appPageTopic : typeList) {
            NameValueVO vo = new NameValueVO();
            vo.setName(appPageTopic.getName());
            vo.setValue(String.valueOf(appPageTopic.getId()));
            result.add(vo);
        }
        return SaResult.ok().setData(result);
    }
}
