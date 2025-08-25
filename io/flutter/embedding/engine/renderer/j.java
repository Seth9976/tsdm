package io.flutter.embedding.engine.renderer;

import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

public final class j {
    public final FlutterJNI a;
    public Surface b;
    public boolean c;
    public final Handler d;
    public final HashSet e;
    public final ArrayList f;
    public final a g;

    public j(FlutterJNI flutterJNI0) {
        new AtomicLong(0L);
        this.c = false;
        this.d = new Handler();
        this.e = new HashSet();
        this.f = new ArrayList();
        a a0 = new a(this);
        this.g = a0;
        this.a = flutterJNI0;
        flutterJNI0.addIsDisplayingFlutterUiListener(a0);
        b b0 = new b(this);
        () -> this.n.n.a(b0);
    }

    public final void a(int v) {
        Iterator iterator0 = this.e.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            o o0 = (o)((WeakReference)object0).get();
            if(o0 == null) {
                iterator0.remove();
            }
            else {
                o0.onTrimMemory(v);
            }
        }
    }

    public final void b() {
        if(this.b != null) {
            this.a.onSurfaceDestroyed();
            if(this.c) {
                this.g.a();
            }
            this.c = false;
            this.b = null;
        }
    }
}

