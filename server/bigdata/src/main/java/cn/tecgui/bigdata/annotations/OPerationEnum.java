package cn.tecgui.bigdata.annotations;

import lombok.Getter;

@Getter
public enum OPerationEnum {
    SELECT("select", "查询"),
    INSERT("insert", "插入"),
    UPDATE("update", "更新"),
    DELETE("delete", "删除"),
    UPLOAD("upload", "上传"),
    DOWNLOAD("download", "下载"),
    OTHER("other", "其它");

    public final String code;
    public final String desc;

    OPerationEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
