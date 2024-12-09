package cn.tecgui.cloud.pan.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
@AllArgsConstructor
public class ResponseResult<T> {
    private int code;
    private String msg;
    private T data;

    /**
     * 返回成功的响应结果。
     *
     * @param data 需要返回的数据。
     * @return 返回一个包含状态码200，消息"Success"和数据的ResponseResult对象。
     */
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "Success", data);
    }

    /**
     * 返回成功的响应结果。
     *
     * @param data 需要返回的数据。
     * @return 返回一个包含状态码200，消息"Success"和数据的ResponseResult对象。
     */
    public static <T> ResponseResult<T> success(String msg, T data) {
        return new ResponseResult<>(200, msg, data);
    }

    /**
     * 返回成功的响应结果。
     *
     * @param msg 需要返回的信息。
     * @return 返回一个包含状态码200，消息"Success"和数据的ResponseResult对象。
     */
    public static <T> ResponseResult<T> success(String msg) {
        return new ResponseResult<>(200, msg, null);
    }

    /**
     * 返回一个失败的响应结果。
     *
     * @param code 错误代码，用于标识错误的类型。
     * @param msg  错误信息，用于描述错误的详细信息。
     * @return 返回一个包含错误代码、错误信息和空数据的ResponseResult对象。
     */
    public static <T> ResponseResult<T> failure(int code, String msg) {
        return new ResponseResult<>(code, msg, null);
    }

    /**
     * 获取ResponseResult对象。
     *
     * @param code 响应码，用于标识请求的处理结果。
     * @param msg  响应消息，用于描述请求的处理结果。
     * @param data 响应数据，可以是任何类型的数据，根据实际需求进行设置。
     * @return 返回一个包含code、msg和data的ResponseResult对象。
     */
    public static <T> ResponseResult<T> get(int code, String msg, T data) {
        ResponseResult<T> result = new ResponseResult<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }
}
