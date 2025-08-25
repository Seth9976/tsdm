package j$.time.format;

import j..time.ZoneId;
import j..time.chrono.b;
import j..time.chrono.m;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;

final class s implements TemporalAccessor {
    final b a;
    final TemporalAccessor b;
    final m c;
    final ZoneId d;

    s(b b0, TemporalAccessor temporalAccessor0, m m0, ZoneId zoneId0) {
        this.a = b0;
        this.b = temporalAccessor0;
        this.c = m0;
        this.d = zoneId0;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 == l.e()) {
            return this.c;
        }
        if(r0 == l.k()) {
            return this.d;
        }
        return r0 == l.i() ? this.b.B(r0) : r0.h(this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return this.a == null || !q0.D() ? this.b.g(q0) : this.a.g(q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return l.a(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return this.a == null || !q0.D() ? this.b.t(q0) : this.a.t(q0);
    }

    @Override
    public final String toString() {
        String s = "";
        String s1 = this.c == null ? "" : " with chronology " + this.c;
        ZoneId zoneId0 = this.d;
        if(zoneId0 != null) {
            s = " with zone " + zoneId0;
        }
        return this.b + s1 + s;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        return this.a == null || !q0.D() ? this.b.w(q0) : this.a.w(q0);
    }
}

