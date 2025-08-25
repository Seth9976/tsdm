package j$.time.chrono;

import j..time.c;
import j..time.g;
import j..time.temporal.Temporal;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

public final class z implements n, Serializable {
    private final transient int a;
    private final transient g b;
    private final transient String c;
    public static final z d = null;
    private static final z[] e = null;
    private static final long serialVersionUID = 0x145A0D680453ED8AL;

    static {
        z z0 = new z(-1, g.g0(0x74C, 1, 1), "Meiji");
        z.d = z0;
        z z1 = new z(0, g.g0(0x778, 7, 30), "Taisho");
        z z2 = new z(1, g.g0(0x786, 12, 25), "Showa");
        z z3 = new z(2, g.g0(0x7C5, 1, 8), "Heisei");
        z z4 = new z(3, g.g0(2019, 5, 1), "Reiwa");
        z[] arr_z = new z[5];
        z.e = arr_z;
        arr_z[0] = z0;
        arr_z[1] = z1;
        arr_z[2] = z2;
        arr_z[3] = z3;
        arr_z[4] = z4;
    }

    private z(int v, g g0, String s) {
        this.a = v;
        this.b = g0;
        this.c = s;
    }

    static long A() [...] // 潜在的解密器

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return i.n(this, r0);
    }

    public static z[] C() {
        return (z[])Arrays.copyOf(z.e, z.e.length);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(((long)this.getValue()), a.ERA);
    }

    final void H(DataOutput dataOutput0) {
        dataOutput0.writeByte(this.a);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return i.j(this, q0);
    }

    @Override  // j$.time.chrono.n
    public final int getValue() {
        return this.a;
    }

    static z h(g g0) {
        if(g0.b0(y.d)) {
            throw new c("JapaneseDate before Meiji 6 are not supported");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        z[] arr_z = z.e;
        for(int v = arr_z.length - 1; v >= 0; --v) {
            z z0 = arr_z[v];
            if(g0.O(z0.b) >= 0) {
                return z0;
            }
        }
        return null;
    }

    static z m() {
        return z.e[z.e.length - 1];
    }

    final g n() {
        return this.b;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return i.f(this, ((a)q0));
    }

    final z r() {
        return this == z.m() ? null : z.v(this.a + 1);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return q0 == a.ERA ? w.d.K(a.ERA) : l.d(this, q0);
    }

    @Override
    public final String toString() {
        return this.c;
    }

    public static z v(int v) {
        if(v + 1 >= 0) {
            z[] arr_z = z.e;
            if(v + 1 < arr_z.length) {
                return arr_z[v + 1];
            }
        }
        throw new c("Invalid era: " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        return i.g(this, q0);
    }

    private Object writeReplace() {
        return new F(5, this);
    }

    static long y() {
        long v = a.DAY_OF_YEAR.o().f();
        z[] arr_z = z.e;
        for(int v1 = 0; v1 < arr_z.length; ++v1) {
            z z0 = arr_z[v1];
            v = Math.min(v, (z0.b.c0() ? 366 : 365) - z0.b.X() + 1);
            if(z0.r() != null) {
                v = Math.min(v, z0.r().b.X() - 1);
            }
        }
        return v;
    }
}

