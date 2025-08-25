package r3;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;
import q3.b;
import s3.e;

public final class a implements Serializable, b {
    public String i;
    public e j;
    public LinkedBlockingQueue k;

    public final void A(int v, String s, Object object0, Object object1) {
        if(object1 instanceof Throwable) {
            this.C(v, new Object[]{object0});
            return;
        }
        this.C(v, new Object[]{object0, object1});
    }

    public final void B(int v, String s, Object[] arr_object) {
        Throwable throwable0;
        if(arr_object.length == 0) {
            throwable0 = null;
        }
        else {
            Object object0 = arr_object[arr_object.length - 1];
            throwable0 = object0 instanceof Throwable ? ((Throwable)object0) : null;
        }
        if(throwable0 != null) {
            if(arr_object.length == 0) {
                throw new IllegalStateException("non-sensical empty or null argument array");
            }
            int v1 = arr_object.length - 1;
            Object[] arr_object1 = new Object[v1];
            if(v1 > 0) {
                System.arraycopy(arr_object, 0, arr_object1, 0, v1);
            }
            this.C(v, arr_object1);
            return;
        }
        this.C(v, arr_object);
    }

    public final void C(int v, Object[] arr_object) {
        r3.b b0 = new r3.b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b0.a = v;
        b0.b = this.j;
        new String("jeb-dexdec-sb-st-1526");
        b0.c = arr_object;
        this.k.add(b0);
    }

    @Override  // q3.b
    public final void a(Object object0, String s) {
        this.C(4, new Object[]{object0});
    }

    @Override  // q3.b
    public final boolean b() {
        return true;
    }

    @Override  // q3.b
    public final void c(String s, Object object0) {
        this.C(1, new Object[]{object0});
    }

    @Override  // q3.b
    public final void d(String s, Object[] arr_object) {
        this.B(4, s, arr_object);
    }

    @Override  // q3.b
    public final boolean e() {
        return true;
    }

    @Override  // q3.b
    public final boolean f() {
        return true;
    }

    @Override  // q3.b
    public final void g(Object[] arr_object) {
        this.B(1, "pipesClientId={} didn\'t receive ready byte from server within StartupTimeoutMillis {}; ms elapsed {}; did read >{}<", arr_object);
    }

    @Override  // q3.b
    public final String getName() {
        return this.i;
    }

    @Override  // q3.b
    public final void h(Integer integer0, String s) {
        this.C(2, new Object[]{integer0});
    }

    @Override  // q3.b
    public final void i(String s, Throwable throwable0) {
        this.C(2, null);
    }

    @Override  // q3.b
    public final void j(String s) {
        this.C(4, null);
    }

    @Override  // q3.b
    public final boolean k() {
        return true;
    }

    @Override  // q3.b
    public final void l(Object object0, String s) {
        this.A(1, "Error assigning value \'{}\' to \'{}\'", object0, s);
    }

    @Override  // q3.b
    public final void m(String s, Object object0, Serializable serializable0) {
        this.A(4, s, object0, serializable0);
    }

    @Override  // q3.b
    public final void n(String s, Throwable throwable0) {
        this.C(4, null);
    }

    @Override  // q3.b
    public final void o(String s, Object object0, Serializable serializable0) {
        this.A(5, s, object0, serializable0);
    }

    @Override  // q3.b
    public final void p(String s, Throwable throwable0) {
        this.C(1, null);
    }

    @Override  // q3.b
    public final void q(Integer integer0, String s) {
        this.C(3, new Object[]{integer0});
    }

    @Override  // q3.b
    public final void r(String s) {
        this.C(3, null);
    }

    @Override  // q3.b
    public final void s(String s, Serializable serializable0) {
        this.C(5, new Object[]{serializable0});
    }

    @Override  // q3.b
    public final void t(String s) {
        this.C(2, null);
    }

    @Override  // q3.b
    public final void u(String s, Object object0, Serializable serializable0) {
        this.A(3, s, object0, serializable0);
    }

    @Override  // q3.b
    public final void v(String s) {
        this.C(5, null);
    }

    @Override  // q3.b
    public final boolean w() {
        return true;
    }

    @Override  // q3.b
    public final boolean x(int v) {
        return d2.b.a(this, v);
    }

    @Override  // q3.b
    public final void y(String s, Object[] arr_object) {
        this.B(2, s, arr_object);
    }

    @Override  // q3.b
    public final void z(Object object0, Object object1, String s) {
        this.A(2, s, object0, object1);
    }
}

