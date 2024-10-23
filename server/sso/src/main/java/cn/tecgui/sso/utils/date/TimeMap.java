package cn.tecgui.sso.utils.date;

public class TimeMap {
    public static boolean getTimeout(long time,int min){
        long timeout = System.currentTimeMillis() + (long) min * 60 * 1000;
        return timeout>time;
    }
}
