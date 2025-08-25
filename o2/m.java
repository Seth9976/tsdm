package O2;

import java.util.concurrent.CancellationException;
import y1.b;
import z1.i;

public final class m {
    public final Object a;
    public final E b;
    public final b c;
    public final Object d;
    public final Throwable e;

    public m(Object object0, E e0, b b0, Object object1, Throwable throwable0) {
        this.a = object0;
        this.b = e0;
        this.c = b0;
        this.d = object1;
        this.e = throwable0;
    }

    public m(Object object0, E e0, b b0, CancellationException cancellationException0, int v) {
        this(object0, ((v & 2) == 0 ? e0 : null), ((v & 4) == 0 ? b0 : null), null, ((v & 16) == 0 ? cancellationException0 : null));
    }

    public static m a(m m0, E e0, CancellationException cancellationException0, int v) {
        Object object0 = m0.a;
        if((v & 2) != 0) {
            e0 = m0.b;
        }
        b b0 = m0.c;
        Object object1 = m0.d;
        if((v & 16) != 0) {
            cancellationException0 = m0.e;
        }
        m0.getClass();
        return new m(object0, e0, b0, object1, cancellationException0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(!i.a(this.a, ((m)object0).a)) {
            return false;
        }
        if(!i.a(this.b, ((m)object0).b)) {
            return false;
        }
        if(!i.a(this.c, ((m)object0).c)) {
            return false;
        }
        return i.a(this.d, ((m)object0).d) ? i.a(this.e, ((m)object0).e) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        Throwable throwable0 = this.e;
        if(throwable0 != null) {
            v = throwable0.hashCode();
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }
}

