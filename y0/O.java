package y0;

import C2.X;
import D0.a;
import D0.c;
import P.i;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map.Entry;
import v0.f;
import v0.j;
import v0.k;
import x0.l;

public final class o extends a {
    public int[] A;
    public static final n B;
    public static final Object C;
    public Object[] x;
    public int y;
    public String[] z;

    static {
        o.B = new n();
        o.C = new Object();
    }

    @Override  // D0.a
    public final void E() {
        switch(i.b(this.y())) {
            case 1: {
                this.f();
                return;
            }
            case 3: {
                this.g();
                break;
            }
            case 4: {
                this.K(true);
                return;
            label_6:
                this.M();
                int v = this.y;
                if(v > 0) {
                    ++this.A[v - 1];
                    return;
                }
                break;
            }
            case 9: {
                break;
            }
            default: {
                goto label_6;
            }
        }
    }

    public final void H(int v) {
        if(this.y() != v) {
            throw new IllegalStateException("Expected " + X.n(v) + " but was " + X.n(this.y()) + this.J());
        }
    }

    public final String I(boolean z) {
        StringBuilder stringBuilder0 = new StringBuilder("$");
        for(int v = 0; true; ++v) {
            int v1 = this.y;
            if(v >= v1) {
                break;
            }
            Object[] arr_object = this.x;
            Object object0 = arr_object[v];
            if(object0 instanceof f) {
                ++v;
                if(v < v1 && arr_object[v] instanceof Iterator) {
                    int v2 = this.A[v];
                    if(z && v2 > 0 && (v == v1 - 1 || v == v1 - 2)) {
                        --v2;
                    }
                    stringBuilder0.append('[');
                    stringBuilder0.append(v2);
                    stringBuilder0.append(']');
                }
            }
            else if(object0 instanceof k) {
                ++v;
                if(v < v1 && arr_object[v] instanceof Iterator) {
                    stringBuilder0.append('.');
                    String s = this.z[v];
                    if(s != null) {
                        stringBuilder0.append(s);
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public final String J() {
        return " at path " + this.I(false);
    }

    public final String K(boolean z) {
        this.H(5);
        Object object0 = ((Iterator)this.L()).next();
        String s = (String)((Map.Entry)object0).getKey();
        this.z[this.y - 1] = z ? "<skipped>" : s;
        this.N(((Map.Entry)object0).getValue());
        return s;
    }

    public final Object L() {
        return this.x[this.y - 1];
    }

    public final Object M() {
        Object[] arr_object = this.x;
        int v = this.y - 1;
        this.y = v;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        return object0;
    }

    public final void N(Object object0) {
        int v = this.y;
        Object[] arr_object = this.x;
        if(v == arr_object.length) {
            this.x = Arrays.copyOf(arr_object, v * 2);
            this.A = Arrays.copyOf(this.A, v * 2);
            this.z = (String[])Arrays.copyOf(this.z, v * 2);
        }
        int v1 = this.y;
        this.y = v1 + 1;
        this.x[v1] = object0;
    }

    @Override  // D0.a
    public final void a() {
        this.H(1);
        this.N(((f)this.L()).i.iterator());
        this.A[this.y - 1] = 0;
    }

    @Override  // D0.a
    public final void b() {
        this.H(3);
        this.N(((l)((k)this.L()).i.entrySet()).iterator());
    }

    @Override  // D0.a
    public final void close() {
        this.x = new Object[]{o.C};
        this.y = 1;
    }

    @Override  // D0.a
    public final void f() {
        this.H(2);
        this.M();
        this.M();
        int v = this.y;
        if(v > 0) {
            ++this.A[v - 1];
        }
    }

    @Override  // D0.a
    public final void g() {
        this.H(4);
        this.z[this.y - 1] = null;
        this.M();
        this.M();
        int v = this.y;
        if(v > 0) {
            ++this.A[v - 1];
        }
    }

    @Override  // D0.a
    public final String i() {
        return this.I(false);
    }

    @Override  // D0.a
    public final String k() {
        return this.I(true);
    }

    @Override  // D0.a
    public final boolean l() {
        switch(this.y()) {
            case 2: 
            case 4: 
            case 10: {
                return false;
            }
            default: {
                return true;
            }
        }
    }

    @Override  // D0.a
    public final boolean o() {
        this.H(8);
        boolean z = ((v0.l)this.M()).d();
        int v = this.y;
        if(v > 0) {
            ++this.A[v - 1];
        }
        return z;
    }

    @Override  // D0.a
    public final double p() {
        int v = this.y();
        if(v != 6 && v != 7) {
            throw new IllegalStateException("Expected NUMBER but was " + X.n(v) + this.J());
        }
        double f = ((v0.l)this.L()).n();
        if(this.w != 1 && (Double.isNaN(f) || Double.isInfinite(f))) {
            throw new c("JSON forbids NaN and infinities: " + f);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        this.M();
        int v1 = this.y;
        if(v1 > 0) {
            ++this.A[v1 - 1];
        }
        return f;
    }

    @Override  // D0.a
    public final int q() {
        int v = this.y();
        if(v != 6 && v != 7) {
            throw new IllegalStateException("Expected NUMBER but was " + X.n(v) + this.J());
        }
        v0.l l0 = (v0.l)this.L();
        int v1 = l0.i instanceof Number ? l0.o().intValue() : Integer.parseInt(l0.l());
        this.M();
        int v2 = this.y;
        if(v2 > 0) {
            ++this.A[v2 - 1];
        }
        return v1;
    }

    @Override  // D0.a
    public final long r() {
        int v = this.y();
        if(v != 6 && v != 7) {
            throw new IllegalStateException("Expected NUMBER but was " + X.n(v) + this.J());
        }
        v0.l l0 = (v0.l)this.L();
        long v1 = l0.i instanceof Number ? l0.o().longValue() : Long.parseLong(l0.l());
        this.M();
        int v2 = this.y;
        if(v2 > 0) {
            ++this.A[v2 - 1];
        }
        return v1;
    }

    @Override  // D0.a
    public final String s() {
        return this.K(false);
    }

    @Override  // D0.a
    public final String toString() {
        return o.class.getSimpleName() + this.J();
    }

    @Override  // D0.a
    public final void u() {
        this.H(9);
        this.M();
        int v = this.y;
        if(v > 0) {
            ++this.A[v - 1];
        }
    }

    @Override  // D0.a
    public final String w() {
        int v = this.y();
        if(v != 6 && v != 7) {
            throw new IllegalStateException("Expected STRING but was " + X.n(v) + this.J());
        }
        String s = ((v0.l)this.M()).l();
        int v1 = this.y;
        if(v1 > 0) {
            ++this.A[v1 - 1];
        }
        return s;
    }

    @Override  // D0.a
    public final int y() {
        if(this.y == 0) {
            return 10;
        }
        Object object0 = this.L();
        if(object0 instanceof Iterator) {
            boolean z = this.x[this.y - 2] instanceof k;
            if(((Iterator)object0).hasNext()) {
                if(z) {
                    return 5;
                }
                Object object1 = ((Iterator)object0).next();
                this.N(object1);
                return this.y();
            }
            return z ? 4 : 2;
        }
        if(object0 instanceof k) {
            return 3;
        }
        if(object0 instanceof f) {
            return 1;
        }
        if(object0 instanceof v0.l) {
            Serializable serializable0 = ((v0.l)object0).i;
            if(serializable0 instanceof String) {
                return 6;
            }
            if(serializable0 instanceof Boolean) {
                return 8;
            }
            if(!(serializable0 instanceof Number)) {
                throw new AssertionError();
            }
            return 7;
        }
        if(object0 instanceof j) {
            return 9;
        }
        if(object0 != o.C) {
            throw new c("Custom JsonElement subclass " + object0.getClass().getName() + " is not supported");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        throw new IllegalStateException("JsonReader is closed");
    }
}

