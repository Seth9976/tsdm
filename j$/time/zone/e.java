package j$.time.zone;

import j..time.DayOfWeek;
import j..time.LocalDateTime;
import j..time.chrono.t;
import j..time.g;
import j..time.k;
import j..time.m;
import j..time.temporal.n;
import j..time.z;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

public final class e implements Serializable {
    private final m a;
    private final byte b;
    private final DayOfWeek c;
    private final k d;
    private final boolean e;
    private final d f;
    private final z g;
    private final z h;
    private final z i;
    private static final long serialVersionUID = 0x5F9ACF201199524BL;

    e(m m0, int v, DayOfWeek dayOfWeek0, k k0, boolean z, d d0, z z1, z z2, z z3) {
        this.a = m0;
        this.b = (byte)v;
        this.c = dayOfWeek0;
        this.d = k0;
        this.e = z;
        this.f = d0;
        this.g = z1;
        this.h = z2;
        this.i = z3;
    }

    public final b a(int v) {
        g g0;
        DayOfWeek dayOfWeek0 = this.c;
        m m0 = this.a;
        int v1 = this.b;
        if(v1 < 0) {
            t.d.getClass();
            g0 = g.h0(v, m0, m0.S(t.S(v)) + 1 + v1);
            if(dayOfWeek0 != null) {
                g0 = g0.r0(new n(dayOfWeek0.getValue(), 1));
            }
        }
        else {
            g0 = g.h0(v, m0, v1);
            if(dayOfWeek0 != null) {
                g0 = g0.r0(new n(dayOfWeek0.getValue(), 0));
            }
        }
        if(this.e) {
            g0 = g0.l0(1L);
        }
        LocalDateTime localDateTime0 = LocalDateTime.f0(g0, this.d);
        this.f.getClass();
        z z0 = this.h;
        switch(this.f) {
            case 1: {
                return new b(localDateTime0.i0(((long)(z0.Z() - z.f.Z()))), z0, this.i);
            }
            case 2: {
                return new b(localDateTime0.i0(((long)(z0.Z() - this.g.Z()))), z0, this.i);
            }
            default: {
                return new b(localDateTime0, z0, this.i);
            }
        }
    }

    static e b(ObjectInput objectInput0) {
        int v = objectInput0.readInt();
        m m0 = m.U(v >>> 28);
        int v1 = ((0xFC00000 & v) >>> 22) - 0x20;
        int v2 = (0x380000 & v) >>> 19;
        DayOfWeek dayOfWeek0 = v2 == 0 ? null : DayOfWeek.R(v2);
        int v3 = (0x7C000 & v) >>> 14;
        d d0 = d.values()[(v & 0x3000) >>> 12];
        int v4 = (v & 0xFF0) >>> 4;
        int v5 = (v & 12) >>> 2;
        k k0 = v3 == 0x1F ? k.c0(objectInput0.readInt()) : k.Z(v3 % 24);
        z z0 = z.c0((v4 == 0xFF ? objectInput0.readInt() : (v4 - 0x80) * 900));
        z z1 = z.c0((v5 == 3 ? objectInput0.readInt() : v5 * 1800 + z0.Z()));
        z z2 = (v & 3) == 3 ? z.c0(objectInput0.readInt()) : z.c0((v & 3) * 1800 + z0.Z());
        Objects.requireNonNull(m0, "month");
        Objects.requireNonNull(k0, "time");
        Objects.requireNonNull(d0, "timeDefnition");
        Objects.requireNonNull(z0, "standardOffset");
        Objects.requireNonNull(z1, "offsetBefore");
        Objects.requireNonNull(z2, "offsetAfter");
        if(v1 < -28 || v1 > 0x1F || v1 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if(v3 == 24 && !k0.equals(k.g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if(k0.X() != 0) {
            throw new IllegalArgumentException("Time\'s nano-of-second must be zero");
        }
        return new e(m0, v1, dayOfWeek0, k0, v3 == 24, d0, z0, z1, z2);
    }

    // 去混淆评级： 中等(60)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this ? true : object0 instanceof e && this.a == ((e)object0).a && this.b == ((e)object0).b && this.c == ((e)object0).c && this.f == ((e)object0).f && this.d.equals(((e)object0).d) && this.e == ((e)object0).e && this.g.equals(((e)object0).g) && this.h.equals(((e)object0).h) && this.i.equals(((e)object0).i);
    }

    @Override
    public final int hashCode() {
        int v = (this.d.k0() + this.e << 15) + (this.a.ordinal() << 11) + (this.b + 0x20 << 5);
        return this.c == null ? this.g.hashCode() ^ this.f.ordinal() + (v + 28) ^ this.h.hashCode() ^ this.i.hashCode() : this.g.hashCode() ^ this.f.ordinal() + (v + (this.c.ordinal() << 2)) ^ this.h.hashCode() ^ this.i.hashCode();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TransitionRule[");
        stringBuilder0.append((this.h.X(this.i) <= 0 ? "Overlap " : "Gap "));
        stringBuilder0.append(this.h);
        stringBuilder0.append(" to ");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", ");
        m m0 = this.a;
        int v = this.b;
        DayOfWeek dayOfWeek0 = this.c;
        if(dayOfWeek0 == null) {
            stringBuilder0.append(m0.name());
            stringBuilder0.append(' ');
            stringBuilder0.append(v);
        }
        else if(v == -1) {
            stringBuilder0.append(dayOfWeek0.name());
            stringBuilder0.append(" on or before last day of ");
            stringBuilder0.append(m0.name());
        }
        else if(v < 0) {
            stringBuilder0.append(dayOfWeek0.name());
            stringBuilder0.append(" on or before last day minus ");
            stringBuilder0.append(-v - 1);
            stringBuilder0.append(" of ");
            stringBuilder0.append(m0.name());
        }
        else {
            stringBuilder0.append(dayOfWeek0.name());
            stringBuilder0.append(" on or after ");
            stringBuilder0.append(m0.name());
            stringBuilder0.append(' ');
            stringBuilder0.append(v);
        }
        stringBuilder0.append(" at ");
        stringBuilder0.append((this.e ? "24:00" : this.d.toString()));
        stringBuilder0.append(" ");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", standard offset ");
        stringBuilder0.append(this.g);
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        int v4;
        k k0 = this.d;
        boolean z = this.e;
        int v = z ? 86400 : k0.k0();
        int v1 = this.g.Z();
        z z1 = this.h;
        int v2 = z1.Z() - v1;
        z z2 = this.i;
        int v3 = z2.Z() - v1;
        if(v % 3600 != 0) {
            v4 = 0x1F;
        }
        else if(z) {
            v4 = 24;
        }
        else {
            v4 = k0.V();
        }
        int v5 = v1 % 900 == 0 ? v1 / 900 + 0x80 : 0xFF;
        int v6 = v2 == 0 || v2 == 1800 || v2 == 3600 ? v2 / 1800 : 3;
        int v7 = v3 == 0 || v3 == 1800 || v3 == 3600 ? v3 / 1800 : 3;
        objectOutput0.writeInt((this.a.getValue() << 28) + (this.b + 0x20 << 22) + ((this.c == null ? 0 : this.c.getValue()) << 19) + (v4 << 14) + (this.f.ordinal() << 12) + (v5 << 4) + (v6 << 2) + v7);
        if(v4 == 0x1F) {
            objectOutput0.writeInt(v);
        }
        if(v5 == 0xFF) {
            objectOutput0.writeInt(v1);
        }
        if(v6 == 3) {
            objectOutput0.writeInt(z1.Z());
        }
        if(v7 == 3) {
            objectOutput0.writeInt(z2.Z());
        }
    }

    private Object writeReplace() {
        return new a(3, this);
    }
}

