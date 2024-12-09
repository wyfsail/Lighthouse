package cn.tecgui.sso.utils.date;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeMap {
    public static boolean getTimeout(long time, int min) {
        long timeout = System.currentTimeMillis() + (long) min * 60 * 1000;
        return timeout > time;
    }

    public static String formatTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter);
    }
}
