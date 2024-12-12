package cn.tecgui.sso.controller.oauth;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response {

    private int code;
    private String msg;

    public static Response error(String msg) {
        return new Response(500, msg);
    }

    public static Response success(String msg) {
        return new Response(200, msg);
    }
}
