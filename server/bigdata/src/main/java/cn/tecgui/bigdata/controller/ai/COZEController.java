package cn.tecgui.bigdata.controller.ai;

import cn.tecgui.bigdata.utils.CozeClients;
import cn.tecgui.bigdata.utils.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai/coze")
public class COZEController {
    private final JwtUtil jwtUtil;
    private final CozeClients cozeClients;

    public COZEController(JwtUtil jwtUtil, CozeClients cozeClients) {
        this.jwtUtil = jwtUtil;
        this.cozeClients = cozeClients;
    }

    @PostMapping("/test")
    public String test() {
        return jwtUtil.generateToken();
    }
}
