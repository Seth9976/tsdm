package j$.util;

import j..time.ZoneId;
import java.util.TimeZone;

public class DesugarTimeZone {
    public static TimeZone getTimeZone(ZoneId zoneId0) {
        String s = zoneId0.n();
        switch(s.charAt(0)) {
            case 43: 
            case 45: {
                return TimeZone.getTimeZone(("GMT" + s));
            }
            case 90: {
                return s.length() == 1 ? TimeZone.getTimeZone("UTC") : TimeZone.getTimeZone(s);
            }
            default: {
                return TimeZone.getTimeZone(s);
            }
        }
    }

    public static TimeZone getTimeZone(String s) {
        return TimeZone.getTimeZone(s);
    }
}

