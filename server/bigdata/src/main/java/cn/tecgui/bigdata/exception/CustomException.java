package cn.tecgui.bigdata.exception;

import cn.dev33.satoken.util.SaResult;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class CustomException {
    /**
     * 处理异常。
     * @param e 需要处理的异常。
     * @return 返回一个包含错误信息的SaResult对象。
     */
    @ExceptionHandler
    public SaResult handlerException(Exception e) {
        e.printStackTrace();
        return SaResult.error(e.getMessage());
    }
}
