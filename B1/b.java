package b1;

import Z.n;
import android.window.BackEvent;
import c1.k;
import c1.p;
import c1.w;
import java.util.Arrays;
import java.util.HashMap;

public final class b {
    public final p a;

    public b(U0.b b0, int v) {
        if(v != 1) {
            super();
            n n0 = new n(5);
            p p0 = new p(b0, "flutter/backgesture", w.a, null);
            this.a = p0;
            p0.b(n0);
            return;
        }
        super();
        n n1 = new n(7);
        p p1 = new p(b0, "flutter/navigation", k.a, null);
        this.a = p1;
        p1.b(n1);
    }

    public static HashMap a(BackEvent backEvent0) {
        HashMap hashMap0 = new HashMap(3);
        float f = backEvent0.getTouchX();
        float f1 = backEvent0.getTouchY();
        hashMap0.put("touchOffset", (Float.isNaN(f) || Float.isNaN(f1) ? null : Arrays.asList(new Float[]{f, f1})));
        hashMap0.put("progress", backEvent0.getProgress());
        hashMap0.put("swipeEdge", backEvent0.getSwipeEdge());
        return hashMap0;
    }
}

