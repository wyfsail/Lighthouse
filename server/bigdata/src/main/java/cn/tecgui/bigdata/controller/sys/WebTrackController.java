package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.Snowflake;
import cn.tecgui.bigdata.domain.mongo.IBaseInfo;
import cn.tecgui.bigdata.domain.mongo.WebLog;
import cn.tecgui.bigdata.entity.vo.strcing.EventInfo;
import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import cn.tecgui.bigdata.service.MongoPlusService;
import com.alibaba.fastjson.JSONObject;
import com.anwen.mongo.annotation.collection.CollectionName;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sys/webTrack")
public class WebTrackController {

    private final MongoPlusService mongoPlusService;

    public WebTrackController(MongoPlusService mongoPlusService) {
        this.mongoPlusService = mongoPlusService;
    }

    /**
     * @param data 需要打印的对象数据。
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @PostMapping("/put")
    @SaIgnore
    public SaResult track(@RequestBody WebEventInfo data) throws JsonProcessingException {
        Snowflake snowflake=new Snowflake(1, 1);
        long snow = snowflake.nextId();
        mongoPlusService.save(new IBaseInfo(snow,data.getBaseInfo()));
        for(Map<String,Object> res:data.getEventInfo()){
            res.put("id",snow);
            mongoPlusService.save(res);
        }
        return SaResult.ok();
    }
}
