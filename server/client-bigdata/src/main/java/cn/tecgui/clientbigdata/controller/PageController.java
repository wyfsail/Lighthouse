package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.domain.AppPages;
import cn.tecgui.clientbigdata.entity.UserInfo;
import cn.tecgui.clientbigdata.entity.vo.AppCreatePageVo;
import cn.tecgui.clientbigdata.entity.vo.PagePublicVo;
import cn.tecgui.clientbigdata.service.AppPagesService;
import cn.tecgui.clientbigdata.utils.RedisUtils;
import cn.tecgui.clientbigdata.utils.UserInfoUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/page")
public class PageController {
    private final UserInfoUtils userInfoUtils;
    private final RedisUtils redisUtils;
    private final AppPagesService appPagesService;

    public PageController(UserInfoUtils userInfoUtils, RedisUtils redisUtils, AppPagesService appPagesService) {
        this.userInfoUtils = userInfoUtils;
        this.redisUtils = redisUtils;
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

    /**
     * 删除操作。
     *
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @GetMapping("/home")
    public SaResult homeTenList() throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        List<AppPages> result = appPagesService.selectHomeList();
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
    @GetMapping("/myPageList")
    public SaResult myPageList() {
        return SaResult.ok().setData(appPagesService.selectMyPageList(StpUtil.getLoginIdAsLong()));
    }


    /**
     * 获取文章详情。
     * @param id 需要查询的文章id。
     * @return 返回包含文章详细信息的SaResult对象，如果获取失败则抛出JsonProcessingException异常。
     */
    @GetMapping("/detail")
    public SaResult detail(Integer id) throws JsonProcessingException {
//        //传递参数
//        Map<String, Object> map = new HashMap<>();
//        //查文章id
        AppPages page = appPagesService.getById(id);
//        //创建视图对象
//        PagePublicVo pagePublicVo = new PagePublicVo(page);
//        //尝试从缓存中获取
//        String json = redisUtils.get("cache:info:" + String.valueOf(page.getUserUid()));
//        //创建ObjectMapper对象
//        ObjectMapper om = new ObjectMapper();
//        //创建map临时保存信息
//        Map<String, Object> userInfo = new HashMap<>();
//        //获取缓存失败
//        if (json == null) {
//            //构建参数
//            map.put("uid", String.valueOf(page.getUserUid()));
//            map.put("cn-tecgui", StpUtil.getTokenValue());
//            //发起SSO请求
//            Object resData = SaSsoUtil.getData("/sso/getUserData", map);
//            //结果转换
//            SaResult temp = om.readValue((String) resData, SaResult.class);
//            //读取data
//            json = om.writeValueAsString(temp.getData());
//            //强制转换
//            userInfo = om.readValue((String) json, Map.class);
//            //设置过期时间
//            long timeout = 1;
//            //放入缓存
//            redisUtils.setEx("cache:info:" + String.valueOf(page.getUserUid()), json, timeout, TimeUnit.HOURS);
//        } else {
//            //获取缓存成功，强制转换
//            userInfo = om.readValue((String) json, Map.class);
//        }
        UserInfo userInfo=userInfoUtils.getUserInfo(String.valueOf(page.getUserUid()));
        //创建视图对象
        PagePublicVo vo = new PagePublicVo(page);
        //放入额外信息
        vo.getUser().setName(userInfo.getNickName());
        vo.getUser().setAvatar(userInfo.getAvatar());
        vo.getUser().setUid(userInfo.getUid());
        return SaResult.ok().setData(vo);
    }
}
