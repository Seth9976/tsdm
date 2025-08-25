package f0;

import android.graphics.Rect;
import z1.i;

public final class b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public b(Rect rect0) {
        int v = rect0.left;
        int v1 = rect0.top;
        int v2 = rect0.right;
        int v3 = rect0.bottom;
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        if(v > v2) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + v + ", right: " + v2).toString());
        }
        if(v1 > v3) {
            throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + v1 + ", bottom: " + v3).toString());
        }
    }

    public final Rect a() {
        return new Rect(this.a, this.b, this.c, this.d);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!b.class.equals(class0)) {
            return false;
        }
        i.c(object0, "null cannot be cast to non-null type androidx.window.core.Bounds");
        if(this.a != ((b)object0).a) {
            return false;
        }
        if(this.b != ((b)object0).b) {
            return false;
        }
        return this.c == ((b)object0).c ? this.d == ((b)object0).d : false;
    }

    @Override
    public final int hashCode() {
        return ((this.a * 0x1F + this.b) * 0x1F + this.c) * 0x1F + this.d;
    }

    @Override
    public final String toString() {
        return b.class.getSimpleName() + " { [" + this.a + ',' + this.b + ',' + this.c + ',' + this.d + "] }";
    }
}

