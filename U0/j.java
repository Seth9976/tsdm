package U0;

import B2.a;
import I1.u;
import android.os.Build.VERSION;
import android.os.Trace;
import c1.f;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import z2.d;

public final class j implements k, f {
    public final FlutterJNI i;
    public final HashMap j;
    public final HashMap k;
    public final Object l;
    public final AtomicBoolean m;
    public final HashMap n;
    public int o;
    public final l p;
    public final WeakHashMap q;
    public final a r;

    public j(FlutterJNI flutterJNI0) {
        a a0 = new a(21, false);
        a0.j = (ExecutorService)u.H().l;
        super();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new Object();
        this.m = new AtomicBoolean(false);
        this.n = new HashMap();
        this.o = 1;
        this.p = new l();
        this.q = new WeakHashMap();
        this.i = flutterJNI0;
        this.r = a0;
    }

    @Override  // c1.f
    public final d A() {
        this.r.getClass();
        i i0 = new i(((ExecutorService)this.r.j));
        d d0 = new d(18);
        this.q.put(d0, i0);
        return d0;
    }

    @Override  // c1.f
    public final void C(String s, c1.d d0, d d1) {
        e e0;
        if(d0 == null) {
            synchronized(this.l) {
                this.j.remove(s);
            }
            return;
        }
        if(d1 == null) {
            e0 = null;
        }
        else {
            e0 = (e)this.q.get(d1);
            if(e0 == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        }
        synchronized(this.l) {
            U0.f f0 = new U0.f(d0, e0);
            this.j.put(s, f0);
            List list0 = (List)this.k.remove(s);
            if(list0 == null) {
                return;
            }
            goto label_25;
        }
        return;
    label_25:
        for(Object object1: list0) {
            this.a(s, ((U0.f)this.j.get(s)), ((U0.d)object1).a, ((U0.d)object1).b, ((U0.d)object1).c);
        }
    }

    public final void a(String s, U0.f f0, ByteBuffer byteBuffer0, int v, long v1) {
        e e0 = f0 == null ? null : f0.b;
        String s1 = l1.a.a(("PlatformChannel ScheduleHandler on " + s));
        if(Build.VERSION.SDK_INT >= 29) {
            b0.a.a(v, b.a.l0(s1));
        }
        else {
            try {
                String s2 = b.a.l0(s1);
                if(b.a.d == null) {
                    b.a.d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                b.a.d.invoke(null, b.a.b, s2, v);
                goto label_12;
            }
            catch(Exception exception0) {
            }
            b.a.M("asyncTraceBegin", exception0);
        }
    label_12:
        c c0 = new c(this, s, v, f0, byteBuffer0, v1);
        if(e0 == null) {
            e0 = this.p;
        }
        e0.a(c0);
    }

    public final d b(c1.k k0) {
        this.r.getClass();
        i i0 = new i(((ExecutorService)this.r.j));
        d d0 = new d(18);
        this.q.put(d0, i0);
        return d0;
    }

    @Override  // c1.f
    public final void c(String s, c1.d d0) {
        this.C(s, d0, null);
    }

    @Override  // c1.f
    public final void r(ByteBuffer byteBuffer0, String s) {
        this.w(s, byteBuffer0, null);
    }

    @Override  // c1.f
    public final void w(String s, ByteBuffer byteBuffer0, c1.e e0) {
        l1.a.b(("DartMessenger#send on " + s));
        try {
            int v = this.o;
            this.o = v + 1;
            if(e0 != null) {
                this.n.put(v, e0);
            }
            FlutterJNI flutterJNI0 = this.i;
            if(byteBuffer0 == null) {
                flutterJNI0.dispatchEmptyPlatformMessage(s, v);
            }
            else {
                flutterJNI0.dispatchPlatformMessage(s, byteBuffer0, byteBuffer0.position(), v);
            }
        }
        catch(Throwable throwable0) {
            try {
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        }
        Trace.endSection();
    }
}

