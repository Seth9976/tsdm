package F0;

import A2.m;
import E1.C;
import G0.e;
import R.s;
import W0.c;
import android.graphics.Typeface;
import android.os.Process;
import android.os.Trace;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.t;
import androidx.lifecycle.y;
import b.a;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import n.j;
import o.E0;
import org.apache.tika.parser.external.ExternalParser;
import org.chromium.base.TraceEvent;
import p3.f;
import z1.i;

public final class k implements Runnable {
    public final int i;
    public final Object j;

    public k(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    private final void a() {
        f f0 = (f)this.j;
        try(TraceEvent traceEvent0 = TraceEvent.a(f0.b)) {
            synchronized(f0.f) {
                LinkedList linkedList0 = f0.h;
                if(linkedList0 != null) {
                    Runnable runnable0 = (Runnable)linkedList0.poll();
                    switch(f0.a) {
                        case 0: 
                        case 1: {
                            Process.setThreadPriority(10);
                            break;
                        }
                        case 2: 
                        case 3: {
                            Process.setThreadPriority(0);
                            break;
                        }
                        case 4: 
                        case 5: {
                            Process.setThreadPriority(-1);
                            break;
                        }
                    }
                    runnable0.run();
                    return;
                }
            }
        }
        if(traceEvent0 != null) {
        }
    }

    @Override
    public final void run() {
        m m1;
        Typeface typeface0;
        switch(this.i) {
            case 0: {
                ((l)((l)this.j).b).c();
                return;
            }
            case 1: {
                while(true) {
                    ArrayList arrayList0 = ((e)this.j).f;
                    if(arrayList0.isEmpty() || ((e)this.j).l != null) {
                        break;
                    }
                    ((H0.e)arrayList0.get(0)).a.run();
                    arrayList0.remove(0);
                }
                return;
            }
            case 2: {
                s s0 = (s)this.j;
                synchronized(s0.d) {
                    if(s0.h == null) {
                        return;
                    }
                }
                try {
                    D.m m0 = s0.d();
                    int v = m0.e;
                    if(v != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + v + ")");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        s0.c.getClass();
                        Trace.beginSection("TypefaceCompat.createFromFontInfo");
                        try {
                            typeface0 = z.e.a.g(s0.a, new D.m[]{m0}, 0);
                        }
                        catch(Throwable throwable1) {
                            Trace.endSection();
                            throw throwable1;
                        }
                        Trace.endSection();
                        MappedByteBuffer mappedByteBuffer0 = n1.m.k(s0.a, m0.a);
                        if(mappedByteBuffer0 != null && typeface0 != null) {
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                m1 = new m(typeface0, C.V(mappedByteBuffer0));
                            }
                            finally {
                                Trace.endSection();
                            }
                            synchronized(s0.d) {
                                a a0 = s0.h;
                                if(a0 != null) {
                                    a0.V(m1);
                                }
                            }
                            s0.b();
                            return;
                        }
                    }
                    finally {
                        Trace.endSection();
                    }
                    throw new RuntimeException("Unable to open file.");
                }
                catch(Throwable throwable0) {
                    synchronized(s0.d) {
                        a a1 = s0.h;
                        if(a1 != null) {
                            a1.U(throwable0);
                        }
                    }
                    s0.b();
                    return;
                }
            }
            case 3: {
                ((c)this.j).j.e.prefetchDefaultFontManager();
                return;
            }
            case 4: {
                y y0 = (y)this.j;
                i.e(y0, "this$0");
                t t0 = y0.n;
                if(y0.j == 0) {
                    y0.k = true;
                    t0.e(androidx.lifecycle.k.ON_PAUSE);
                }
                if(y0.i == 0 && y0.k) {
                    t0.e(androidx.lifecycle.k.ON_STOP);
                    y0.l = true;
                }
                return;
            }
            case 5: {
                ((io.flutter.plugin.platform.i)this.j).f(false);
                return;
            }
            case 6: {
                E0 e00 = ((Toolbar)this.j).R;
                j j0 = e00 == null ? null : e00.j;
                if(j0 != null) {
                    j0.collapseActionView();
                }
                return;
            }
            case 7: {
                ExternalParser.lambda$ignoreStream$0(((InputStream)this.j));
                return;
            }
            case 8: {
                Process.setThreadPriority(10);
                ((Runnable)this.j).run();
                return;
            }
            case 9: {
                this.a();
                return;
            }
            default: {
                ((m2.f)this.j).getClass();
            }
        }
    }
}

