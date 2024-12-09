package cn.tecgui.bigdata.annotations;

import lombok.Getter;

@Getter
public enum LogTypeEnum {
    PAGE("page", "页面操作"),
    COMMON("common", "评论操作"),
    MESSAGE("message", "消息操作"),
    THUMBSUP("thumbsup", "点赞操作"),
    USER("user", "用户操作"),
    SSO("sso", "SSO相关操作"),
    DATA("data", "数据相关操作"),
    SYS("sys", "系统管理");

    public final String code;
    public final String desc;

    LogTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
