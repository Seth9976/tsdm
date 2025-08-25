package j$.time.format;

import j..time.ZoneId;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.l;
import j..time.temporal.r;
import j..time.z;

public final class a implements r {
    @Override  // j$.time.temporal.r
    public final Object h(TemporalAccessor temporalAccessor0) {
        ZoneId zoneId0 = (ZoneId)temporalAccessor0.B(l.k());
        return zoneId0 != null && !(zoneId0 instanceof z) ? zoneId0 : null;
    }
}

