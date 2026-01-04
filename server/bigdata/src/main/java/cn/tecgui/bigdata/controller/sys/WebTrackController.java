package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.Snowflake;
import cn.tecgui.bigdata.domain.mongo.IBaseInfo;
import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import cn.tecgui.bigdata.service.MongoPlusService;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/sys/webTrack")
@Tag(name = "Web数据埋点")
public class WebTrackController {

    private static final Logger log = LoggerFactory.getLogger(WebTrackController.class);

    private final MongoPlusService mongoPlusService;

    public WebTrackController(MongoPlusService mongoPlusService) {
        this.mongoPlusService = mongoPlusService;
    }

    /**
     * @param data 需要打印的对象数据。
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @PostMapping("/put")
    @Operation(summary = "埋点数据上报")
    @SaIgnore
    public SaResult track(@RequestBody WebEventInfo data) throws JsonProcessingException {
        Snowflake snowflake = new Snowflake(1, 1);
        long snow = snowflake.nextId();
        try{
            mongoPlusService.save(new IBaseInfo(snow, data.getBaseInfo()));
            for (Map<String, Object> res : data.getEventInfo()) {
                res.put("id", snow);
                mongoPlusService.save(res);
            }
        }catch (Exception e){
            log.error("Failed to save web track data", e);
        }
        return SaResult.ok();
    }
}
