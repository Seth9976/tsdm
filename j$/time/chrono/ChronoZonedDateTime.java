package j$.time.chrono;

import j..time.Instant;
import j..time.ZoneId;
import j..time.k;
import j..time.temporal.Temporal;
import j..time.z;

public interface ChronoZonedDateTime extends Temporal, Comparable {
    e G();

    long Q();

    m a();

    k b();

    b c();

    z i();

    boolean isBefore(ChronoZonedDateTime arg1);

    ChronoZonedDateTime j(ZoneId arg1);

    ChronoZonedDateTime k(ZoneId arg1);

    Instant toInstant();

    ZoneId u();
}

