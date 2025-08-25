package k0;

import S0.m;
import S1.b;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import f0.d;
import j0.a;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import n1.u;
import z1.t;

public final class c implements a {
    public final WindowLayoutComponent a;
    public final b b;
    public final ReentrantLock c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public c(WindowLayoutComponent windowLayoutComponent0, b b0) {
        this.a = windowLayoutComponent0;
        this.b = b0;
        this.c = new ReentrantLock();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    @Override  // j0.a
    public final void a(m m0) {
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.e;
        try {
            Context context0 = (Context)linkedHashMap0.get(m0);
            if(context0 == null) {
                return;
            }
            LinkedHashMap linkedHashMap1 = this.d;
            f f0 = (f)linkedHashMap1.get(context0);
            if(f0 == null) {
                return;
            }
            ReentrantLock reentrantLock1 = f0.b;
            reentrantLock1.lock();
            LinkedHashSet linkedHashSet0 = f0.d;
            try {
                linkedHashSet0.remove(m0);
            }
            catch(Throwable throwable0) {
                reentrantLock1.unlock();
                throw throwable0;
            }
            reentrantLock1.unlock();
            linkedHashMap0.remove(m0);
            if(linkedHashSet0.isEmpty()) {
                linkedHashMap1.remove(context0);
                d d0 = (d)this.f.remove(f0);
                if(d0 != null) {
                    d0.a.invoke(d0.b, d0.c);
                }
            }
        }
        finally {
            reentrantLock0.unlock();
        }
    }

    @Override  // j0.a
    public final void b(Context context0, X.c c0, m m0) {
        m1.m m1;
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.d;
        try {
            f f0 = (f)linkedHashMap0.get(context0);
            LinkedHashMap linkedHashMap1 = this.e;
            if(f0 == null) {
                m1 = null;
            }
            else {
                f0.b(m0);
                linkedHashMap1.put(m0, context0);
                m1 = m1.m.a;
            }
            if(m1 == null) {
                f f1 = new f(context0);
                linkedHashMap0.put(context0, f1);
                linkedHashMap1.put(m0, context0);
                f1.b(m0);
                if(context0 instanceof Activity) {
                    E1.c c1 = t.a.b(WindowLayoutInfo.class);
                    k0.b b0 = new k0.b(1, f1, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);  // 初始化器: Lz1/g;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
                    d d0 = this.b.a(this.a, c1, ((Activity)context0), b0);
                    this.f.put(f1, d0);
                    return;
                }
                f1.a(new WindowLayoutInfo(u.i));
            }
        }
        finally {
            reentrantLock0.unlock();
        }
    }
}

