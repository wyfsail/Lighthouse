package cn.tecgui.im.controller;

import cn.tecgui.im.utils.request.IMRequestService;
import cn.tecgui.im.utils.request.entity.Request.Account;
import cn.tecgui.im.utils.request.utils.URLUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {
    @Resource
    private IMRequestService imRequestService;

    @GetMapping("/test")
    public String test() throws JsonProcessingException {
        Account account=new Account("18387422146","昵称","");
        String url= URLUtils.getRequestUrl("im_open_login_svc","account_import");
        ObjectMapper objectMapper=new ObjectMapper();
        Map<String,Object> map=new HashMap<>();
        map.put("UserID","18387422146");
        map.put("Nick","昵称");
        map.put("FaceUrl","");
        String t=objectMapper.writeValueAsString(map);
        String res=imRequestService.addAccount(url,t);
        System.out.println(res);
        return res;
    }
}
