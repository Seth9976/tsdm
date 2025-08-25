package j$.util.stream;

import j..util.Collection.-EL;
import j..util.List.-EL;
import j..util.Objects;
import java.util.ArrayList;

final class K2 extends C2 {
    private ArrayList d;

    @Override
    public final void accept(Object object0) {
        this.d.add(object0);
    }

    @Override  // j$.util.stream.k2
    public final void k() {
        List.-EL.sort(this.d, this.b);
        o2 o20 = this.a;
        o20.l(((long)this.d.size()));
        if(this.c) {
            for(Object object0: this.d) {
                if(o20.n()) {
                    break;
                }
                o20.accept(object0);
            }
        }
        else {
            ArrayList arrayList0 = this.d;
            Objects.requireNonNull(o20);
            Collection.-EL.a(arrayList0, new a(1, o20));
        }
        o20.k();
        this.d = null;
    }

    @Override  // j$.util.stream.k2
    public final void l(long v) {
        if(v >= 0x7FFFFFF7L) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.d = Long.compare(v, 0L) < 0 ? new ArrayList() : new ArrayList(((int)v));
    }
}

