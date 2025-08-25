package k0;

import F.a;
import S0.m;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import i0.j;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import z1.i;

public final class f implements a, Consumer {
    public final Context a;
    public final ReentrantLock b;
    public j c;
    public final LinkedHashSet d;

    public f(Context context0) {
        this.a = context0;
        this.b = new ReentrantLock();
        this.d = new LinkedHashSet();
    }

    public final void a(WindowLayoutInfo windowLayoutInfo0) {
        i.e(windowLayoutInfo0, "value");
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        try {
            this.c = e.b(this.a, windowLayoutInfo0);
            for(Object object0: this.d) {
                ((a)object0).accept(this.c);
            }
        }
        finally {
            reentrantLock0.unlock();
        }
    }

    @Override  // F.a, androidx.window.extensions.core.util.function.Consumer
    public final void accept(Object object0) {
        this.a(((WindowLayoutInfo)object0));
    }

    public final void b(m m0) {
        ReentrantLock reentrantLock0 = this.b;
        reentrantLock0.lock();
        try {
            j j0 = this.c;
            if(j0 != null) {
                m0.accept(j0);
            }
            this.d.add(m0);
        }
        finally {
            reentrantLock0.unlock();
        }
    }
}

