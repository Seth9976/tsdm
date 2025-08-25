package com.dexterous.flutterlocalnotifications.models;

import g.a;
import java.io.Serializable;
import java.util.Map;

@a
public class Time implements Serializable {
    private static final String HOUR = "hour";
    private static final String MINUTE = "minute";
    private static final String SECOND = "second";
    public Integer hour;
    public Integer minute;
    public Integer second;

    public Time() {
        this.hour = 0;
        this.minute = 0;
        this.second = 0;
    }

    public static Time from(Map map0) {
        Time time0 = new Time();
        time0.hour = (Integer)map0.get("hour");
        time0.minute = (Integer)map0.get("minute");
        time0.second = (Integer)map0.get("second");
        return time0;
    }
}

