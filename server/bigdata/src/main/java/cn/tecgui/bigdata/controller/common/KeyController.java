package cn.tecgui.bigdata.controller.common;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.entity.vo.common.KeyVO;
import cn.tecgui.bigdata.utils.RedisUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/key")
@Tag(name = "密钥配置")
public class KeyController {

    private final RedisUtils redisUtils;

    public KeyController(RedisUtils redisUtils) {
        this.redisUtils = redisUtils;
    }

    /**
     * 处理PUT请求，将数据存储在session和redis中。
     *
     * @param data    需要存储的数据，封装在KeyVO对象中。
     * @param request HttpServletRequest对象，用于获取session。
     * @return 如果session中没有"app-key"，则生成一个新的uuid，将其作为"app-key"存入session，并将数据存入redis；如果session中已有"app-key"，则直接将数据存入redis。返回操作结果。
     */
    @OperationLog(type = LogTypeEnum.USER, msg = "获取分析数据", kind = OPerationEnum.OTHER)
    @Operation(summary = "密钥上传")
    @SaIgnore
    @PutMapping("/put")
    public SaResult put(@RequestBody KeyVO data, HttpServletRequest request) {
        HttpSession session = request.getSession();
        String value = (String) session.getAttribute("app-key");
        System.out.println("data:" + data);
        if (value == null) {
            String uuid = UUID.randomUUID().toString().replaceAll("-", "");
            session.setAttribute("app-key", uuid);
            redisUtils.setEx("key:" + uuid, data.getKey(), 1, TimeUnit.DAYS);
            return SaResult.get(200, "set session", null);
        } else {
            redisUtils.setEx("key:" + value, data.getKey(), 1, TimeUnit.DAYS);
            return SaResult.get(200, "session is exit skip", null);
        }
    }
}
