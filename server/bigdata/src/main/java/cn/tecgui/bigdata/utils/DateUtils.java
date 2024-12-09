package cn.tecgui.bigdata.utils;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class DateUtils {
    /**
     * 将长整型时间戳转换为本地日期时间。
     *
     * @param time 需要转换的长整型时间戳。
     * @return 返回对应的本地日期时间。
     */
    public static LocalDateTime toLocalDateTime(Long time) {
        Instant instant = Instant.ofEpochMilli(time);
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }
}
