package cn.tecgui.sso.entity.bo;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OauthResponse {

    private int code;
    private String msg;

    /**
     * 返回一个包含错误信息的OauthResponse对象。
     * @param msg 需要返回的错误信息。
     * @return 返回一个状态码为500，消息内容为msg的OauthResponse对象。
     */
    public static OauthResponse error(String msg) {
        return new OauthResponse(500, msg);
    }

    /**
     * 返回一个成功的OauthResponse对象。
     * @param msg 需要返回的消息内容。
     * @return 返回一个状态码为200，消息内容为msg的OauthResponse对象。
     */
    public static OauthResponse success(String msg) {
        return new OauthResponse(200, msg);
    }
}
