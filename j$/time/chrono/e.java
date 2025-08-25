package j$.time.chrono;

import j..time.temporal.Temporal;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;

public enum E implements n {
    BEFORE_ROC,
    ROC;

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return i.n(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(((long)this.getValue()), a.ERA);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return i.j(this, q0);
    }

    @Override  // j$.time.chrono.n
    public final int getValue() {
        return this.ordinal();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return i.f(this, ((a)q0));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return l.d(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        return i.g(this, q0);
    }
}

