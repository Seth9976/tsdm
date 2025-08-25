package a;

import G.N;
import G.i;
import android.content.Context;
import z.b;

public final class a implements i {
    public final d a;
    public final c b;

    public a(d d0, c c0) {
        this.a = d0;
        this.b = c0;
    }

    public final N a(N n0) {
        z1.i.e(this.b, "$subView");
        b b0 = n0.a.f(8);
        Context context0 = this.b.getContext();
        z1.i.d(context0, "subView.context");
        float f = context0.getResources().getDisplayMetrics().density;
        this.a.d.l(((float)(f == 0.0f ? 0.0f : ((float)b0.d) / f)));
        return n0;
    }
}

