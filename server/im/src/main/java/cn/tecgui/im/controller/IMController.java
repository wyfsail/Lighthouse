package cn.tecgui.im.controller;

import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.im.config.IMConfig;
import cn.tecgui.im.domain.ImUser;
import cn.tecgui.im.service.ImUserService;
import cn.tecgui.im.utils.TLSSigAPIv2;
import cn.tecgui.im.utils.request.IMRequestService;
import cn.tecgui.im.utils.request.entity.Request.Account;
import cn.tecgui.im.utils.request.utils.URLUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/im")
public class IMController {
    @Resource
    private IMRequestService imRequestService;
    private final ImUserService imUserService;

    public IMController(ImUserService imUserService) {
        this.imUserService = imUserService;
    }

    @GetMapping("/login")
    public String test() throws JsonProcessingException {
        Account account = new Account("18387422146", "昵称", "");
        String url = URLUtils.getRequestUrl("im_open_login_svc", "account_import");
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> map = new HashMap<>();
        map.put("UserID", "18387422146");
        map.put("Nick", "昵称");
        map.put("FaceUrl", "");
        String t = objectMapper.writeValueAsString(map);
        String res = imRequestService.addAccount(url, t);
        System.out.println(res);
        return res;
    }

    @GetMapping("/getLoginInfo")
    public SaResult getLoginInfo() throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        map.put("apiType", "userinfo");
        map.put("loginId", StpUtil.getLoginId());
        Object resData = SaSsoUtil.getData(map);
        ObjectMapper objectMapper = new ObjectMapper();
        SaResult res = objectMapper.readValue((String) resData, SaResult.class);
        Map<String, Object> ui = (Map<String, Object>) res.getData();
        TLSSigAPIv2 t = new TLSSigAPIv2(Long.parseLong(IMConfig.sdkappid), IMConfig.key);
        QueryWrapper<ImUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid", StpUtil.getLoginId());
        ImUser imUser = imUserService.getOne(queryWrapper);
        if (imUser == null) {
            String url = URLUtils.getRequestUrl("im_open_login_svc", "account_import");
            ObjectMapper om = new ObjectMapper();
            Map<String, Object> map1 = new HashMap<>();
            map1.put("UserID", ui.get("userName"));
            map1.put("Nick", ui.get("nickName"));
            map1.put("FaceUrl", ui.get("avatar"));
            String data = om.writeValueAsString(map1);
            ImUser imUser1 = new ImUser(StpUtil.getLoginIdAsLong(), (String) ui.get("userName"));
            imUserService.save(imUser1);
            imRequestService.addAccount(url, data);
        }
        Map<String, Object> result = new HashMap<>();
        long expire = 60 * 60 * 24 * 90;
        result.put("usersign", t.genUserSig((String) ui.get("userName"), expire));
        result.put("username", ui.get("userName"));
        return SaResult.ok().setData(result);
    }
}
