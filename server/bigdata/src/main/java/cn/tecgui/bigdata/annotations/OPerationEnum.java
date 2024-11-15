package cn.tecgui.bigdata.annotations;

import lombok.Getter;

@Getter
public enum OperationEnum {
    SELECT("select","查询"),
    INSERT("insert","插入"),
    UPDATE("update","更新"),
    DELETE("delete","删除"),
    OTHER("other","其它");

    public final String code;
    public final String desc;

    OperationEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
