package b1;

import F0.l;
import U0.b;
import c1.p;
import c1.w;
import java.util.HashMap;

public final class k {
    public final boolean a;
    public byte[] b;
    public final p c;
    public l d;
    public boolean e;
    public boolean f;

    public k(b b0, boolean z) {
        p p0 = new p(b0, "flutter/restoration", w.a, null);
        super();
        this.e = false;
        this.f = false;
        e e0 = new e(this, 9);
        this.c = p0;
        this.a = z;
        p0.b(e0);
    }

    public static HashMap a(byte[] arr_b) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("enabled", Boolean.TRUE);
        hashMap0.put("data", arr_b);
        return hashMap0;
    }
}

