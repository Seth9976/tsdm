package j$.util;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.function.Consumer;

final class l implements z, Iterator {
    public final int a;
    private final Iterator b;

    public l(m m0) {
        this.a = 0;
        super();
        this.b = m0.a.iterator();
    }

    public l(s s0) {
        this.a = 1;
        super();
        this.b = s0.a.iterator();
    }

    @Override  // j$.util.z
    public final void forEachRemaining(Consumer consumer0) {
        if(this.a != 0) {
            p p0 = new p(consumer0);
            e.q(this.b, p0);
            return;
        }
        e.q(this.b, consumer0);
    }

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public final Object next() {
        if(this.a != 0) {
            Object object0 = this.b.next();
            return new q(((Map.Entry)object0));
        }
        return this.b.next();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

