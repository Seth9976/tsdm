package j$.time.temporal;

import j..time.Duration;

public interface TemporalUnit {
    long between(Temporal arg1, Temporal arg2);

    Temporal o(Temporal arg1, long arg2);

    Duration q();
}

