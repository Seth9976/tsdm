package M;

import android.support.v4.media.session.a;
import java.io.Serializable;
import java.util.Iterator;
import s1.b;

public final class e extends b {
    public Serializable l;
    public Iterator m;
    public Object n;
    public int o;

    @Override  // s1.b
    public final Object n(Object object0) {
        this.n = object0;
        this.o |= 0x80000000;
        return a.a(null, null, this);
    }
}

