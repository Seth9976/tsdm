package p0;

import F0.l;
import S0.d;
import Y0.b;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import c1.m;
import c1.n;
import c1.o;
import c1.p;
import kotlin.Metadata;
import m1.f;
import n1.y;
import o.M0;
import z1.i;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lp0/a;", "LY0/b;", "LZ0/a;", "Lc1/n;", "<init>", "()V", "system_theme_release"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
public final class a implements b, Z0.a, n {
    public p i;
    public d j;

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        i.e(b0, "binding");
        this.j = (d)((M0)b0).j;
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        i.e(a0, "flutterPluginBinding");
        p p0 = new p(a0.b, "system_theme");
        this.i = p0;
        p0.b(this);
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        i.e(a0, "binding");
        p p0 = this.i;
        if(p0 != null) {
            p0.b(null);
            return;
        }
        i.h("channel");
        throw null;
    }

    @Override  // c1.n
    public final void onMethodCall(m m0, o o0) {
        i.e(m0, "call");
        if(i.a(m0.a, "SystemTheme.accentColor")) {
            d d0 = this.j;
            if(d0 != null) {
                TypedValue typedValue0 = new TypedValue();
                new ContextThemeWrapper(d0, 0x1030128).getTheme().resolveAttribute(0x1010435, typedValue0, true);
                String s = String.format("#%06X", ((int)(typedValue0.data & 0xFFFFFF)));
                s = N2.m.d0(s, "#") ? N2.m.a0(s, "#", "") : String.format("#%06X", ((int)(typedValue0.data & 0xFFFFFF)));
                String s1 = s.substring(0, 2);
                i.d(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                b.a.e(16);
                int v = Integer.parseInt(s1, 16);
                String s2 = s.substring(2, 4);
                i.d(s2, "this as java.lang.String…ing(startIndex, endIndex)");
                b.a.e(16);
                int v1 = Integer.parseInt(s2, 16);
                String s3 = s.substring(4, 6);
                i.d(s3, "this as java.lang.String…ing(startIndex, endIndex)");
                b.a.e(16);
                new int[]{v, v1, Integer.parseInt(s3, 16)};
                int v2 = Integer.parseInt(s3, 16);
                ((l)o0).b(y.m(new f[]{new f("accent", y.m(new f[]{new f("R", v), new f("G", v1), new f("B", v2), new f("A", 1)}))}));
                return;
            }
            i.h("activity");
            throw null;
        }
        ((l)o0).c();
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        i.e(b0, "binding");
        this.j = (d)((M0)b0).j;
    }
}

