package cn.tecgui.im.utils.request.utils;

import cn.hutool.core.lang.Snowflake;
import cn.tecgui.im.config.IMConfig;
import cn.tecgui.im.utils.TLSSigAPIv2;

public class URLUtils {

    public static String getRequestUrl(String serviceName, String command) {
        long expire = 60 * 60 * 24 * 90;
        Snowflake snowflake = new Snowflake();
        TLSSigAPIv2 t = new TLSSigAPIv2(Long.parseLong(IMConfig.sdkappid), IMConfig.key);
        String url = "https://" + IMConfig.host + "/v4/" + serviceName + "/" + command + "?sdkappid=" + IMConfig.sdkappid + "&identifier=" + IMConfig.identifier + "&usersig=" + t.genUserSig(IMConfig.identifier, expire) + "&random=" + snowflake.nextId() + "&contenttype=json";
        System.out.println(url);
        return url;
    }
}
