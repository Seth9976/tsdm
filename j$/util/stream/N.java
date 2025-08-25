package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;

final class n extends f2 {
    @Override  // j$.util.stream.b
    final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        if(c3.DISTINCT.t(b0.K())) {
            return b0.C(spliterator0, false, intFunction0);
        }
        if(c3.ORDERED.t(b0.K())) {
            return n.Y(b0, spliterator0);
        }
        AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap0 = new ConcurrentHashMap();
        o0 o00 = new o0(2, atomicBoolean0, concurrentHashMap0);
        Objects.requireNonNull(o00);
        new P(o00, false).e(b0, spliterator0);
        Set set0 = concurrentHashMap0.keySet();
        if(atomicBoolean0.get()) {
            HashSet hashSet0 = new HashSet(set0);
            hashSet0.add(null);
            set0 = hashSet0;
        }
        return new N0(set0);
    }

    @Override  // j$.util.stream.b
    final Spliterator P(b b0, Spliterator spliterator0) {
        if(c3.DISTINCT.t(b0.K())) {
            return b0.X(spliterator0);
        }
        return c3.ORDERED.t(b0.K()) ? n.Y(b0, spliterator0).spliterator() : new l3(b0.X(spliterator0));
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        Objects.requireNonNull(o20);
        if(c3.DISTINCT.t(v)) {
            return o20;
        }
        return c3.SORTED.t(v) ? new l(o20) : new m(o20);
    }

    static N0 Y(b b0, Spliterator spliterator0) {
        p p0 = new p(19);
        p p1 = new p(20);
        p p2 = new p(21);
        Objects.requireNonNull(p0);
        Objects.requireNonNull(p1);
        Objects.requireNonNull(p2);
        return new N0(((Collection)new D1(d3.REFERENCE, p2, p1, p0, 3).c(b0, spliterator0)));
    }
}

