package s3;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;
import q3.b;
import r3.a;

public final class e implements b {
    public final String i;
    public volatile b j;
    public Boolean k;
    public Method l;
    public a m;
    public final LinkedBlockingQueue n;
    public final boolean o;

    public e(String s, LinkedBlockingQueue linkedBlockingQueue0, boolean z) {
        this.i = s;
        this.n = linkedBlockingQueue0;
        this.o = z;
    }

    public final b A() {
        if(this.j != null) {
            return this.j;
        }
        if(this.o) {
            return s3.b.i;
        }
        if(this.m == null) {
            a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.j = this;
            a0.i = this.i;
            a0.k = this.n;
            this.m = a0;
        }
        return this.m;
    }

    public final boolean B() {
        Boolean boolean0 = this.k;
        if(boolean0 != null) {
            return boolean0.booleanValue();
        }
        try {
            this.l = this.j.getClass().getMethod("log", r3.b.class);
            this.k = Boolean.TRUE;
            return this.k.booleanValue();
        }
        catch(NoSuchMethodException unused_ex) {
            this.k = Boolean.FALSE;
            return false;
        }
    }

    @Override  // q3.b
    public final void a(Object object0, String s) {
        this.A().a(object0, s);
    }

    @Override  // q3.b
    public final boolean b() {
        return this.A().b();
    }

    @Override  // q3.b
    public final void c(String s, Object object0) {
        this.A().c(s, object0);
    }

    @Override  // q3.b
    public final void d(String s, Object[] arr_object) {
        this.A().d(s, arr_object);
    }

    @Override  // q3.b
    public final boolean e() {
        return this.A().e();
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return e.class == class0 && this.i.equals(((e)object0).i);
        }
        return false;
    }

    @Override  // q3.b
    public final boolean f() {
        return this.A().f();
    }

    @Override  // q3.b
    public final void g(Object[] arr_object) {
        this.A().g(arr_object);
    }

    @Override  // q3.b
    public final String getName() {
        return this.i;
    }

    @Override  // q3.b
    public final void h(Integer integer0, String s) {
        this.A().h(integer0, s);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override  // q3.b
    public final void i(String s, Throwable throwable0) {
        this.A().i(s, throwable0);
    }

    @Override  // q3.b
    public final void j(String s) {
        this.A().j(s);
    }

    @Override  // q3.b
    public final boolean k() {
        return this.A().k();
    }

    @Override  // q3.b
    public final void l(Object object0, String s) {
        this.A().l(object0, s);
    }

    @Override  // q3.b
    public final void m(String s, Object object0, Serializable serializable0) {
        this.A().m(s, object0, serializable0);
    }

    @Override  // q3.b
    public final void n(String s, Throwable throwable0) {
        this.A().n(s, throwable0);
    }

    @Override  // q3.b
    public final void o(String s, Object object0, Serializable serializable0) {
        this.A().o(s, object0, serializable0);
    }

    @Override  // q3.b
    public final void p(String s, Throwable throwable0) {
        this.A().p(s, throwable0);
    }

    @Override  // q3.b
    public final void q(Integer integer0, String s) {
        this.A().q(integer0, s);
    }

    @Override  // q3.b
    public final void r(String s) {
        this.A().r(s);
    }

    @Override  // q3.b
    public final void s(String s, Serializable serializable0) {
        this.A().s(s, serializable0);
    }

    @Override  // q3.b
    public final void t(String s) {
        this.A().t(s);
    }

    @Override  // q3.b
    public final void u(String s, Object object0, Serializable serializable0) {
        this.A().u(s, object0, serializable0);
    }

    @Override  // q3.b
    public final void v(String s) {
        this.A().v(s);
    }

    @Override  // q3.b
    public final boolean w() {
        return this.A().w();
    }

    @Override  // q3.b
    public final boolean x(int v) {
        return this.A().x(v);
    }

    @Override  // q3.b
    public final void y(String s, Object[] arr_object) {
        this.A().y(s, arr_object);
    }

    @Override  // q3.b
    public final void z(Object object0, Object object1, String s) {
        this.A().z(object0, object1, s);
    }
}

