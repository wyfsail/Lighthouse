package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.clientbigdata.entity.PageResult;
import cn.tecgui.clientbigdata.entity.UserInfo;
import cn.tecgui.clientbigdata.entity.vo.UserInfoVO;
import cn.tecgui.clientbigdata.utils.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/sys")
@RestController
public class UserController {

    /**
     * 获取用户信息列表。
     * @param current 当前页码。
     * @param size 每页显示的记录数。
     * @return 返回一个包含用户信息的SaResult对象，如果成功，则数据字段包含用户信息列表；否则抛出JsonProcessingException异常。
     */
    @GetMapping("/userInfoList")
    public SaResult getUserList(int current,int size) throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("current", current);
        map.put("size", size);
        map.put("loginId", StpUtil.getLoginId());
        map.put("cn-tecgui", StpUtil.getTokenValue());
        Object resData = SaSsoUtil.getData("/user/userInfoList", map);
        System.out.println("sso-server 返回的信息：" + resData);
        ObjectMapper o=new ObjectMapper();
        SaResult temp=o.readValue((String)resData,SaResult.class);
        System.out.println(temp.getData());
        String json=o.writeValueAsString(temp.getData());
        System.out.println(json);
        PageResult<Object> userInfo=o.readValue(json,PageResult.class);
        PageResult<Map<String,Object>> pageResult=new PageResult<>();
        pageResult.setTotal(userInfo.getTotal());
        pageResult.setCurrent(userInfo.getCurrent());
        pageResult.setSize(userInfo.getSize());
        pageResult.setRecords(new ArrayList<>());
        for (Object user:userInfo.getRecords()){
            Map<String,Object> t=ObjectUtils.objectToMap(user);
            t.put("role","");
            t.put("type","");
            pageResult.getRecords().add(t);
        }
        return SaResult.ok().setData(pageResult);
    }
}
