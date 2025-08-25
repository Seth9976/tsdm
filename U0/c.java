package U0;

import android.os.Build.VERSION;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import l1.a;

public final class c implements Runnable {
    public final j i;
    public final String j;
    public final int k;
    public final f l;
    public final ByteBuffer m;
    public final long n;

    public c(j j0, String s, int v, f f0, ByteBuffer byteBuffer0, long v1) {
        this.i = j0;
        this.j = s;
        this.k = v;
        this.l = f0;
        this.m = byteBuffer0;
        this.n = v1;
    }

    @Override
    public final void run() {
        long v = this.n;
        FlutterJNI flutterJNI0 = this.i.i;
        String s = this.j;
        String s1 = a.a(("PlatformChannel ScheduleHandler on " + s));
        int v1 = this.k;
        if(Build.VERSION.SDK_INT >= 29) {
            b0.a.b(v1, b.a.l0(s1));
        }
        else {
            try {
                String s2 = b.a.l0(s1);
                if(b.a.e == null) {
                    b.a.e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                }
                b.a.e.invoke(null, b.a.b, s2, v1);
                goto label_15;
            }
            catch(Exception exception0) {
            }
            b.a.M("asyncTraceEnd", exception0);
        }
    label_15:
        try {
            a.b(("DartMessenger#handleMessageFromDart on " + s));
            f f0 = this.l;
            ByteBuffer byteBuffer0 = this.m;
            if(f0 == null) {
                goto label_33;
            }
            else {
                try {
                    try {
                        g g0 = new g(flutterJNI0, v1);
                        f0.a.m(byteBuffer0, g0);
                    }
                    catch(Exception exception1) {
                        Log.e("DartMessenger", "Uncaught exception in binary message listener", exception1);
                        flutterJNI0.invokePlatformMessageEmptyResponseCallback(v1);
                    }
                    catch(Error error0) {
                        Thread thread0 = Thread.currentThread();
                        if(thread0.getUncaughtExceptionHandler() == null) {
                            throw error0;
                        }
                        thread0.getUncaughtExceptionHandler().uncaughtException(thread0, error0);
                    }
                    goto label_34;
                label_33:
                    flutterJNI0.invokePlatformMessageEmptyResponseCallback(v1);
                label_34:
                    if(byteBuffer0 != null && byteBuffer0.isDirect()) {
                        byteBuffer0.limit(0);
                    }
                    goto label_44;
                }
                catch(Throwable throwable0) {
                    goto label_38;
                }
            }
            goto label_34;
            try {
            label_38:
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        label_44:
            Trace.endSection();
        }
        finally {
            flutterJNI0.cleanupMessageData(v);
        }
    }
}

