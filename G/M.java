package G;

import android.text.TextUtils;
import android.view.View;

public final class m extends o {
    public final int m;

    public m(int v, Class class0, int v1, int v2, int v3) {
        this.m = v3;
        super();
        this.i = v;
        this.l = class0;
        this.k = v1;
        this.j = v2;
    }

    @Override  // G.o
    public final Object d(View view0) {
        return this.m == 0 ? u.a(view0) : w.a(view0);
    }

    @Override  // G.o
    public final void e(View view0, CharSequence charSequence0) {
        if(this.m != 0) {
            w.b(view0, charSequence0);
            return;
        }
        u.d(view0, charSequence0);
    }

    @Override  // G.o
    public final boolean i(Object object0, CharSequence charSequence0) {
        return !TextUtils.equals(((CharSequence)object0), charSequence0);
    }
}

