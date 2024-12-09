package cn.tecgui.bigdata.utils;

import com.alibaba.fastjson.JSONObject;

import java.util.HashMap;

public class ObjectUtils {
    /**
     * 将对象转换为HashMap。
     *
     * @param object 需要转换的对象。
     * @return 返回一个HashMap，其内容为输入对象的JSON字符串表示形式。
     */
    public static HashMap objectToMap(Object object) {
        return JSONObject.parseObject(JSONObject.toJSONString(object), HashMap.class);
    }
}
