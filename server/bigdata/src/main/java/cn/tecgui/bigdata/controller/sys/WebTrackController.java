package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sys/webTrack")
public class WebTrackController {

    /**
     * @param data 需要打印的对象数据。
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @PostMapping("/put")
    @SaIgnore
    public SaResult track(@RequestBody WebEventInfo data) {
        System.out.println(data);
        return SaResult.ok();
    }
}
