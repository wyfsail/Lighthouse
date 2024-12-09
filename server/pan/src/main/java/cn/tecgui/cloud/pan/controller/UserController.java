package cn.tecgui.cloud.pan.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.cloud.pan.entity.vo.LoginVo;
import cn.tecgui.cloud.pan.utils.ResponseResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
public class UserController {

    /**
     * 用户登录。
     *
     * @param user 包含用户名和密码的LoginVo对象。
     * @return 如果用户名为"admin"且密码为"123456"，返回登录成功的ResponseResult；否则返回账号或者密码错误的ResponseResult。
     */
    @PostMapping("/login")
    public ResponseEntity<ResponseResult<Object>> login(@RequestBody LoginVo user) {
        if (user.getUsername().equals("admin") && user.getPassword().equals("123456")) {
            StpUtil.login("test");
            return ResponseEntity.ok(ResponseResult.success("登录成功"));
        } else {
            return ResponseEntity.ok(ResponseResult.get(401, "账号或者密码错误", null));
        }
    }

    /**
     * 检查用户是否登录。
     *
     * @return 如果用户已登录，返回一个包含"登录成功"消息的ResponseResult对象；如果用户未登录，返回一个状态码为401，消息为"未登录"的ResponseResult对象。
     */
    @GetMapping("/loginCheck")
    public ResponseEntity<ResponseResult<Object>> loginCheck() {
        if (StpUtil.isLogin()) {
            return ResponseEntity.ok(ResponseResult.success("登录成功"));
        } else {
            return ResponseEntity.ok(ResponseResult.get(401, "未登录", null));
        }
    }
}
