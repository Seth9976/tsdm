package o;

import android.content.Context;
import android.view.View;
import b1.e;
import n.i;
import n.k;
import n.m;
import n.s;

public final class g extends m {
    public final int l;
    public final j m;

    public g(j j0, Context context0, i i0, View view0) {
        this.l = 1;
        this.m = j0;
        super(0x7F030020, context0, view0, i0, true);  // attr:actionOverflowMenuStyle
        this.f = 0x800005;
        e e0 = j0.D;
        this.h = e0;
        k k0 = this.i;
        if(k0 != null) {
            k0.f(e0);
        }
    }

    public g(j j0, Context context0, s s0, View view0) {
        this.l = 0;
        this.m = j0;
        super(0x7F030020, context0, view0, s0, false);  // attr:actionOverflowMenuStyle
        if((s0.w.x & 0x20) != 0x20) {
            o.i i0 = j0.p;
            if(i0 == null) {
                i0 = j0.o;
            }
            this.e = i0;
        }
        e e0 = j0.D;
        this.h = e0;
        k k0 = this.i;
        if(k0 != null) {
            k0.f(e0);
        }
    }

    @Override  // n.m
    public final void c() {
        if(this.l != 0) {
            j j0 = this.m;
            i i0 = j0.k;
            if(i0 != null) {
                i0.c(true);
            }
            j0.z = null;
            super.c();
            return;
        }
        this.m.A = null;
        this.m.getClass();
        super.c();
    }
}

