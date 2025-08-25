package j$.time.chrono;

import j..time.k;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.m;
import j..time.temporal.p;
import j..time.temporal.q;

public interface b extends Temporal, m, Comparable {
    n E();

    b I(p arg1);

    b M(long arg1, TemporalUnit arg2);

    int O(b arg1);

    j..time.chrono.m a();

    b d(long arg1, q arg2);

    b e(long arg1, TemporalUnit arg2);

    @Override
    boolean equals(Object arg1);

    @Override  // j$.time.temporal.Temporal
    long f(Temporal arg1, TemporalUnit arg2);

    @Override  // j$.time.temporal.TemporalAccessor
    boolean g(q arg1);

    @Override
    int hashCode();

    b l(m arg1);

    @Override
    String toString();

    long x();

    e z(k arg1);
}

