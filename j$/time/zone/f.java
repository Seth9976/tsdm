package j$.time.zone;

import j..time.Instant;
import j..time.LocalDateTime;
import j..time.chrono.i;
import j..time.g;
import j..time.z;
import j..util.Objects;
import j..util.concurrent.ConcurrentHashMap;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;

public final class f implements Serializable {
    private final long[] a;
    private final z[] b;
    private final long[] c;
    private final LocalDateTime[] d;
    private final z[] e;
    private final e[] f;
    private final TimeZone g;
    private final transient ConcurrentHashMap h;
    private static final long[] i = null;
    private static final e[] j = null;
    private static final LocalDateTime[] k = null;
    private static final b[] l = null;
    private static final long serialVersionUID = 0x2A3F985312278703L;

    static {
        f.i = new long[0];
        f.j = new e[0];
        f.k = new LocalDateTime[0];
        f.l = new b[0];
    }

    private f(z z0) {
        this.h = new ConcurrentHashMap();
        z[] arr_z = new z[1];
        this.b = arr_z;
        arr_z[0] = z0;
        this.a = f.i;
        this.c = f.i;
        this.d = f.k;
        this.e = arr_z;
        this.f = f.j;
        this.g = null;
    }

    f(TimeZone timeZone0) {
        this.h = new ConcurrentHashMap();
        z[] arr_z = new z[1];
        this.b = arr_z;
        arr_z[0] = f.i(timeZone0.getRawOffset());
        this.a = f.i;
        this.c = f.i;
        this.d = f.k;
        this.e = arr_z;
        this.f = f.j;
        this.g = timeZone0;
    }

    private f(long[] arr_v, z[] arr_z, long[] arr_v1, z[] arr_z1, e[] arr_e) {
        this.h = new ConcurrentHashMap();
        this.a = arr_v;
        this.b = arr_z;
        this.c = arr_v1;
        this.e = arr_z1;
        this.f = arr_e;
        if(arr_v1.length == 0) {
            this.d = f.k;
        }
        else {
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_v1.length; ++v) {
                b b0 = new b(arr_v1[v], arr_z1[v], arr_z1[v + 1]);
                if(b0.D()) {
                    arrayList0.add(b0.q());
                    arrayList0.add(b0.o());
                }
                else {
                    arrayList0.add(b0.o());
                    arrayList0.add(b0.q());
                }
            }
            this.d = (LocalDateTime[])arrayList0.toArray(new LocalDateTime[arrayList0.size()]);
        }
        this.g = null;
    }

    private static Object a(LocalDateTime localDateTime0, b b0) {
        LocalDateTime localDateTime1 = b0.q();
        if(b0.D()) {
            if(localDateTime0.c0(localDateTime1)) {
                return b0.w();
            }
            if(!localDateTime0.c0(b0.o())) {
                return b0.t();
            }
        }
        else {
            if(!localDateTime0.c0(localDateTime1)) {
                return b0.t();
            }
            if(localDateTime0.c0(b0.o())) {
                return b0.w();
            }
        }
        return b0;
    }

    private b[] b(int v) {
        Integer integer0 = v;
        ConcurrentHashMap concurrentHashMap0 = this.h;
        b[] arr_b = (b[])concurrentHashMap0.get(integer0);
        if(arr_b != null) {
            return arr_b;
        }
        TimeZone timeZone0 = this.g;
        if(timeZone0 != null) {
            b[] arr_b1 = f.l;
            if(v < 1800) {
                return arr_b1;
            }
            long v2 = i.o(LocalDateTime.d0(v - 1), this.b[0]);
            int v3 = timeZone0.getOffset(v2 * 1000L);
            long v4 = v2 + 31968000L;
            while(v2 < v4) {
                long v5 = v2 + 7776000L;
                if(v3 == timeZone0.getOffset(v5 * 1000L)) {
                    v2 = v5;
                }
                else {
                    while(v5 - v2 > 1L) {
                        long v6 = j..time.b.f(v5 + v2, 2L);
                        if(timeZone0.getOffset(v6 * 1000L) == v3) {
                            v2 = v6;
                        }
                        else {
                            v5 = v6;
                        }
                    }
                    if(timeZone0.getOffset(v2 * 1000L) == v3) {
                        v2 = v5;
                    }
                    z z0 = f.i(v3);
                    v3 = timeZone0.getOffset(v2 * 1000L);
                    z z1 = f.i(v3);
                    if(f.c(v2, z1) != v) {
                        continue;
                    }
                    arr_b1 = (b[])Arrays.copyOf(arr_b1, arr_b1.length + 1);
                    arr_b1[arr_b1.length - 1] = new b(v2, z0, z1);
                }
            }
            if(0x77C <= v && v < 2100) {
                concurrentHashMap0.putIfAbsent(integer0, arr_b1);
            }
            return arr_b1;
        }
        e[] arr_e = this.f;
        b[] arr_b2 = new b[arr_e.length];
        for(int v1 = 0; v1 < arr_e.length; ++v1) {
            arr_b2[v1] = arr_e[v1].a(v);
        }
        if(v < 2100) {
            concurrentHashMap0.putIfAbsent(integer0, arr_b2);
        }
        return arr_b2;
    }

    private static int c(long v, z z0) {
        return g.i0(j..time.b.f(v + ((long)z0.Z()), 86400L)).a0();
    }

    public final z d(Instant instant0) {
        TimeZone timeZone0 = this.g;
        if(timeZone0 != null) {
            return f.i(timeZone0.getOffset(instant0.toEpochMilli()));
        }
        long[] arr_v = this.c;
        if(arr_v.length == 0) {
            return this.b[0];
        }
        long v1 = instant0.T();
        z[] arr_z = this.e;
        if(this.f.length > 0 && v1 > arr_v[arr_v.length - 1]) {
            b[] arr_b = this.b(f.c(v1, arr_z[arr_z.length - 1]));
            b b0 = null;
            for(int v = 0; v < arr_b.length; ++v) {
                b0 = arr_b[v];
                if(v1 < b0.Q()) {
                    return b0.w();
                }
            }
            return b0.t();
        }
        int v2 = Arrays.binarySearch(arr_v, v1);
        if(v2 < 0) {
            v2 = -v2 - 2;
        }
        return arr_z[v2 + 1];
    }

    private Object e(LocalDateTime localDateTime0) {
        Object object0 = null;
        z[] arr_z = this.b;
        int v = 0;
        TimeZone timeZone0 = this.g;
        if(timeZone0 != null) {
            b[] arr_b = this.b(localDateTime0.a0());
            if(arr_b.length == 0) {
                return f.i(timeZone0.getOffset(i.o(localDateTime0, arr_z[0]) * 1000L));
            }
            while(v < arr_b.length) {
                b b0 = arr_b[v];
                Object object1 = f.a(localDateTime0, b0);
                if(!(object1 instanceof b) && !object1.equals(b0.w())) {
                    ++v;
                    object0 = object1;
                    continue;
                }
                return object1;
            }
            return object0;
        }
        if(this.c.length == 0) {
            return arr_z[0];
        }
        LocalDateTime[] arr_localDateTime = this.d;
        if(this.f.length > 0 && localDateTime0.b0(arr_localDateTime[arr_localDateTime.length - 1])) {
            b[] arr_b1 = this.b(localDateTime0.a0());
            while(v < arr_b1.length) {
                b b1 = arr_b1[v];
                Object object2 = f.a(localDateTime0, b1);
                if(!(object2 instanceof b) && !object2.equals(b1.w())) {
                    ++v;
                    object0 = object2;
                    continue;
                }
                return object2;
            }
            return object0;
        }
        int v1 = Arrays.binarySearch(arr_localDateTime, localDateTime0);
        z[] arr_z1 = this.e;
        if(v1 == -1) {
            return arr_z1[0];
        }
        if(v1 < 0) {
            v1 = -v1 - 2;
        }
        else if(v1 < arr_localDateTime.length - 1 && arr_localDateTime[v1].equals(arr_localDateTime[v1 + 1])) {
            ++v1;
        }
        if((v1 & 1) == 0) {
            LocalDateTime localDateTime1 = arr_localDateTime[v1];
            LocalDateTime localDateTime2 = arr_localDateTime[v1 + 1];
            z z0 = arr_z1[v1 / 2];
            z z1 = arr_z1[v1 / 2 + 1];
            return z1.Z() <= z0.Z() ? new b(localDateTime2, z0, z1) : new b(localDateTime1, z0, z1);
        }
        return arr_z1[v1 / 2 + 1];
    }

    // 去混淆评级： 中等(80)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f && Objects.equals(this.g, ((f)object0).g) && Arrays.equals(this.a, ((f)object0).a) && Arrays.equals(this.b, ((f)object0).b) && Arrays.equals(this.c, ((f)object0).c) && Arrays.equals(this.e, ((f)object0).e) && Arrays.equals(this.f, ((f)object0).f);
    }

    public final b f(LocalDateTime localDateTime0) {
        Object object0 = this.e(localDateTime0);
        return object0 instanceof b ? ((b)object0) : null;
    }

    public final List g(LocalDateTime localDateTime0) {
        Object object0 = this.e(localDateTime0);
        return object0 instanceof b ? ((b)object0).B() : Collections.singletonList(((z)object0));
    }

    public static f h(z z0) {
        Objects.requireNonNull(z0, "offset");
        return new f(z0);
    }

    @Override
    public final int hashCode() {
        int v = Arrays.hashCode(this.a);
        int v1 = Arrays.hashCode(this.b);
        int v2 = Arrays.hashCode(this.c);
        int v3 = Arrays.hashCode(this.e);
        int v4 = Arrays.hashCode(this.f);
        return Objects.hashCode(this.g) ^ v ^ v1 ^ v2 ^ v3 ^ v4;
    }

    private static z i(int v) {
        return z.c0(v / 1000);
    }

    static f j(ObjectInput objectInput0) {
        int v = objectInput0.readInt();
        long[] arr_v = f.i;
        long[] arr_v1 = v == 0 ? arr_v : new long[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_v1[v2] = a.a(objectInput0);
        }
        z[] arr_z = new z[v + 1];
        for(int v3 = 0; v3 < v + 1; ++v3) {
            arr_z[v3] = a.b(objectInput0);
        }
        int v4 = objectInput0.readInt();
        if(v4 != 0) {
            arr_v = new long[v4];
        }
        for(int v5 = 0; v5 < v4; ++v5) {
            arr_v[v5] = a.a(objectInput0);
        }
        z[] arr_z1 = new z[v4 + 1];
        for(int v6 = 0; v6 < v4 + 1; ++v6) {
            arr_z1[v6] = a.b(objectInput0);
        }
        int v7 = objectInput0.readByte();
        e[] arr_e = v7 == 0 ? f.j : new e[v7];
        for(int v1 = 0; v1 < v7; ++v1) {
            arr_e[v1] = e.b(objectInput0);
        }
        return new f(arr_v1, arr_z, arr_v, arr_z1, arr_e);
    }

    final void k(ObjectOutput objectOutput0) {
        objectOutput0.writeUTF(this.g.getID());
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override
    public final String toString() {
        return this.g == null ? "ZoneRules[currentStandardOffset=" + this.b[this.b.length - 1] + "]" : "ZoneRules[timeZone=" + this.g.getID() + "]";
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        long[] arr_v = this.a;
        objectOutput0.writeInt(arr_v.length);
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            a.c(arr_v[v1], objectOutput0);
        }
        z[] arr_z = this.b;
        for(int v2 = 0; v2 < arr_z.length; ++v2) {
            a.d(arr_z[v2], objectOutput0);
        }
        long[] arr_v1 = this.c;
        objectOutput0.writeInt(arr_v1.length);
        for(int v3 = 0; v3 < arr_v1.length; ++v3) {
            a.c(arr_v1[v3], objectOutput0);
        }
        z[] arr_z1 = this.e;
        for(int v4 = 0; v4 < arr_z1.length; ++v4) {
            a.d(arr_z1[v4], objectOutput0);
        }
        e[] arr_e = this.f;
        objectOutput0.writeByte(arr_e.length);
        for(int v = 0; v < arr_e.length; ++v) {
            arr_e[v].writeExternal(objectOutput0);
        }
    }

    private Object writeReplace() {
        return this.g == null ? new a(1, this) : new a(100, this);
    }
}

