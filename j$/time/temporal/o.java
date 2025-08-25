package j$.time.temporal;

import j..time.ZoneId;
import j..time.g;
import j..time.k;
import j..time.z;

public final class o implements m, r {
    public final int a;

    public o(int v) {
        this.a = v;
        super();
    }

    @Override  // j$.time.temporal.m
    public Temporal D(Temporal temporal0) {
        return temporal0.d(temporal0.t(a.DAY_OF_MONTH).d(), a.DAY_OF_MONTH);
    }

    @Override  // j$.time.temporal.r
    public Object h(TemporalAccessor temporalAccessor0) {
        switch(this.a) {
            case 1: {
                return (ZoneId)temporalAccessor0.B(l.a);
            }
            case 2: {
                return (j..time.chrono.m)temporalAccessor0.B(l.b);
            }
            case 3: {
                return (TemporalUnit)temporalAccessor0.B(l.c);
            }
            case 4: {
                a a1 = a.OFFSET_SECONDS;
                return temporalAccessor0.g(a1) ? z.c0(temporalAccessor0.q(a1)) : null;
            }
            case 5: {
                ZoneId zoneId0 = (ZoneId)temporalAccessor0.B(l.a);
                return zoneId0 == null ? ((ZoneId)temporalAccessor0.B(l.d)) : zoneId0;
            }
            case 6: {
                a a2 = a.EPOCH_DAY;
                return temporalAccessor0.g(a2) ? g.i0(temporalAccessor0.w(a2)) : null;
            }
            default: {
                a a0 = a.NANO_OF_DAY;
                return temporalAccessor0.g(a0) ? k.b0(temporalAccessor0.w(a0)) : null;
            }
        }
    }

    @Override
    public String toString() {
        switch(this.a) {
            case 1: {
                return "ZoneId";
            }
            case 2: {
                return "Chronology";
            }
            case 3: {
                return "Precision";
            }
            case 4: {
                return "ZoneOffset";
            }
            case 5: {
                return "Zone";
            }
            case 6: {
                return "LocalDate";
            }
            case 7: {
                return "LocalTime";
            }
            default: {
                return super.toString();
            }
        }
    }
}

