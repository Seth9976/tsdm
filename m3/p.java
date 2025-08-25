package m3;

import J.N;
import android.os.Looper;
import android.os.MessageQueue.IdleHandler;
import android.os.SystemClock;
import java.util.ArrayList;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import p3.d;
import p3.f;

public final class p implements MessageQueue.IdleHandler {
    public long a;
    public static boolean b;
    public static p c;

    public static void a() {
        if(ThreadUtils.a().getLooper() == Looper.myLooper()) {
            if(N.MnfJQqTB()) {
                if(p.c == null) {
                    p.c = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
                if(!p.b) {
                    Looper.myQueue().addIdleHandler(p.c);
                    p.b = true;
                    return;
                }
            }
            else if(p.c != null && p.b) {
                Looper.myQueue().removeIdleHandler(p.c);
                p.b = false;
            }
            return;
        }
        o o0 = new o(0);
        ThreadUtils.a().post(o0);
    }

    @Override  // android.os.MessageQueue$IdleHandler
    public final boolean queueIdle() {
        long v = SystemClock.elapsedRealtime();
        if(this.a == 0L || v - this.a > 1000L) {
            this.a = v;
            if(TraceEvent.j && N.MnfJQqTB()) {
                if(TraceEvent.j) {
                    N.M9XfPu17("instantAndroidViewHierarchy", null);
                }
                ArrayList arrayList0 = new ArrayList();
                if(!arrayList0.isEmpty()) {
                    long v1 = (long)arrayList0.hashCode();
                    m m0 = new m(v1, arrayList0);
                    f f0 = (f)((d[])PostTask.e.i)[0];
                    if(f0.d == 0L) {
                        synchronized(f0.f) {
                            f0.c();
                            if(f0.d == 0L) {
                                f0.h.add(m0);
                                f0.d();
                            }
                            else {
                                N.MGnQU$47(f0.d, m0, 0L, "m3.m");
                            }
                        }
                    }
                    else {
                        N.MGnQU$47(f0.d, m0, 0L, "m3.m");
                    }
                    if(TraceEvent.j) {
                        N.Mw73xTww("instantAndroidViewHierarchy", null, v1);
                    }
                }
                else if(TraceEvent.j) {
                    N.Mw73xTww("instantAndroidViewHierarchy", null, 0L);
                    return true;
                }
            }
        }
        return true;
    }
}

