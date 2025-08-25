package org.chromium.base;

import J.N;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.p;
import org.chromium.base.annotations.CalledByNative;

public class TraceEvent implements AutoCloseable {
    public final String i;
    public static volatile boolean j;
    public static final AtomicBoolean k;

    static {
        new AtomicBoolean();
        TraceEvent.k = new AtomicBoolean();
    }

    public TraceEvent(String s) {
        this.i = s;
        if(TraceEvent.j) {
            N.M9XfPu17(s, null);
        }
    }

    public static TraceEvent a(String s) {
        return TraceEvent.j ? new TraceEvent(s) : null;
    }

    @Override
    public final void close() {
        String s = this.i;
        if(TraceEvent.j) {
            N.Mw73xTww(s, null, 0L);
        }
    }

    @CalledByNative
    public static void dumpViewHierarchy(long v, Object object0) {
    }

    @CalledByNative
    public static void setEnabled(boolean z) {
        if(TraceEvent.j != z) {
            TraceEvent.j = z;
            ThreadUtils.a().getLooper().setMessageLogging(null);
        }
        if(TraceEvent.k.get()) {
            p.a();
        }
    }

    @CalledByNative
    public static void setEventNameFilteringEnabled(boolean z) {
    }
}

