package n;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import java.util.ArrayList;
import o.o0;

public final class c implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int i;
    public final k j;

    public c(k k0, int v) {
        this.i = v;
        this.j = k0;
        super();
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if(this.i != 0) {
            r r0 = (r)this.j;
            if(r0.h()) {
                o0 o00 = r0.p;
                if(!o00.C) {
                    if(r0.u != null && r0.u.isShown()) {
                        o00.c();
                        return;
                    }
                    r0.dismiss();
                }
            }
            return;
        }
        f f0 = (f)this.j;
        if(f0.h()) {
            ArrayList arrayList0 = f0.p;
            if(arrayList0.size() > 0 && !((e)arrayList0.get(0)).a.C) {
                if(f0.w != null && f0.w.isShown()) {
                    for(Object object0: arrayList0) {
                        ((e)object0).a.c();
                    }
                    return;
                }
                f0.dismiss();
            }
        }
    }
}

