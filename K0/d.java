package k0;

import S0.m;
import X.c;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import j0.a;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

public final class d implements a {
    public final WindowLayoutComponent a;
    public final ReentrantLock b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;

    public d(WindowLayoutComponent windowLayoutComponent0) {
        this.a = windowLayoutComponent0;
        this.b = new ReentrantLock();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @Override  // j0.a
    public final void a(m m0) {
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.d;
        try {
            Context context0 = (Context)linkedHashMap0.get(m0);
            if(context0 == null) {
                return;
            }
            LinkedHashMap linkedHashMap1 = this.c;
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
                this.a.removeWindowLayoutInfoListener(f0);
            }
        }
        finally {
            reentrantLock0.unlock();
        }
    }

    @Override  // j0.a
    public final void b(Context context0, c c0, m m0) {
        m1.m m1;
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.c;
        try {
            f f0 = (f)linkedHashMap0.get(context0);
            LinkedHashMap linkedHashMap1 = this.d;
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
                this.a.addWindowLayoutInfoListener(context0, f1);
            }
        }
        finally {
            reentrantLock0.unlock();
        }
    }
}

