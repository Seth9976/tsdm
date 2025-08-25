package j$.time.temporal;

import j..time.Duration;

enum h implements TemporalUnit {
    WEEK_BASED_YEARS("WeekBasedYears", Duration.q(v, 0)),
    QUARTER_YEARS("QuarterYears", Duration.q(v1, 0));

    private final String a;
    private final Duration b;

    private h(String s1, Duration duration0) {
        this.a = s1;
        this.b = duration0;
    }

    @Override  // j$.time.temporal.TemporalUnit
    public final long between(Temporal temporal0, Temporal temporal1) {
        if(temporal0.getClass() != temporal1.getClass()) {
            return temporal0.f(temporal1, this);
        }
        switch(b.a[this.ordinal()]) {
            case 1: {
                return j..time.b.h(temporal1.w(i.c), temporal0.w(i.c));
            }
            case 2: {
                return temporal0.f(temporal1, ChronoUnit.MONTHS) / 3L;
            }
            default: {
                throw new IllegalStateException("Unreachable");
            }
        }
    }

    @Override  // j$.time.temporal.TemporalUnit
    public final Temporal o(Temporal temporal0, long v) {
        switch(b.a[this.ordinal()]) {
            case 1: {
                return temporal0.d(j..time.b.b(temporal0.q(i.c), v), i.c);
            }
            case 2: {
                return temporal0.e(v / 4L, ChronoUnit.YEARS).e(v % 4L * 3L, ChronoUnit.MONTHS);
            }
            default: {
                throw new IllegalStateException("Unreachable");
            }
        }
    }

    @Override  // j$.time.temporal.TemporalUnit
    public final Duration q() {
        return this.b;
    }

    @Override
    public final String toString() {
        return this.a;
    }
}

