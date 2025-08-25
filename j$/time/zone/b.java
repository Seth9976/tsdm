package j$.time.zone;

import j..time.Duration;
import j..time.LocalDateTime;
import j..time.chrono.i;
import j..time.z;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public final class b implements Serializable, Comparable {
    private final long a;
    private final LocalDateTime b;
    private final z c;
    private final z d;
    private static final long serialVersionUID = 0x9F9AB17D4C397C9EL;

    b(long v, z z0, z z1) {
        this.a = v;
        this.b = LocalDateTime.g0(v, 0, z0);
        this.c = z0;
        this.d = z1;
    }

    b(LocalDateTime localDateTime0, z z0, z z1) {
        localDateTime0.getClass();
        this.a = i.o(localDateTime0, z0);
        this.b = localDateTime0;
        this.c = z0;
        this.d = z1;
    }

    // 去混淆评级： 低(20)
    final List B() {
        return this.D() ? Collections.EMPTY_LIST : j..time.b.d(new Object[]{this.c, this.d});
    }

    public final boolean D() {
        return this.d.Z() > this.c.Z();
    }

    public final long Q() {
        return this.a;
    }

    @Override
    public final int compareTo(Object object0) {
        return Long.compare(this.a, ((b)object0).a);
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this ? true : object0 instanceof b && this.a == ((b)object0).a && this.c.equals(((b)object0).c) && this.d.equals(((b)object0).d);
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode() ^ this.c.hashCode() ^ Integer.rotateLeft(this.d.hashCode(), 16);
    }

    public final LocalDateTime o() {
        return this.b.i0(((long)(this.d.Z() - this.c.Z())));
    }

    public final LocalDateTime q() {
        return this.b;
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final Duration s() {
        return Duration.ofSeconds(this.d.Z() - this.c.Z());
    }

    public final z t() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    @Override
    public final String toString() {
        return "Transition[" + (this.D() ? "Gap" : "Overlap") + " at " + this.b + this.c + " to " + this.d + ']';
    }

    public final z w() {
        return this.c;
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        a.c(this.a, objectOutput0);
        a.d(this.c, objectOutput0);
        a.d(this.d, objectOutput0);
    }

    private Object writeReplace() {
        return new a(2, this);
    }
}

