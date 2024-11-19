package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webTrack")
public class WebTrackController {

    @SaIgnore
    @PostMapping("/put")
    public SaResult track(Object data) {
        System.out.println(data);
        return SaResult.ok();
    }
}
