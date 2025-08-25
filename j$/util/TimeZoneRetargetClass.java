package j$.util;

import j..time.ZoneId;
import java.util.TimeZone;

public final class TimeZoneRetargetClass {
    public static ZoneId toZoneId(TimeZone timeZone0) {
        String s = timeZone0.getID();
        Objects.requireNonNull(s, "zoneId");
        Objects.requireNonNull(ZoneId.a, "aliasMap");
        String s1 = (String)ZoneId.a.get(s);
        if(s1 == null) {
            s1 = Objects.requireNonNull(s, "defaultObj");
        }
        return ZoneId.of(s1);
    }
}

