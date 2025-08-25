package j$.time.chrono;

import j..time.Instant;
import j..time.ZoneId;
import j..time.format.y;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.t;
import java.util.List;
import java.util.Map;

public interface m extends Comparable {
    ChronoZonedDateTime A(Temporal arg1);

    e C(Temporal arg1);

    b H(int arg1, int arg2, int arg3);

    b J(Map arg1, y arg2);

    t K(a arg1);

    ChronoZonedDateTime L(Instant arg1, ZoneId arg2);

    List N();

    n P(int arg1);

    @Override
    boolean equals(Object arg1);

    int h(n arg1, int arg2);

    @Override
    int hashCode();

    b m(long arg1);

    String n();

    b r(TemporalAccessor arg1);

    @Override
    String toString();

    String v();

    b y(int arg1, int arg2);
}

