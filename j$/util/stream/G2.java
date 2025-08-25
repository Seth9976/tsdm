package j$.util.stream;

import j..util.Objects;
import j..util.Optional;
import j..util.Spliterator;
import j..util.h;
import j..util.t0;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collector.Characteristics;

abstract class g2 extends b implements Stream {
    @Override  // j$.util.stream.b
    final J0 F(b b0, Spliterator spliterator0, boolean z, IntFunction intFunction0) {
        return x0.E(b0, spliterator0, z, intFunction0);
    }

    @Override  // j$.util.stream.b
    final boolean H(Spliterator spliterator0, o2 o20) {
        boolean z;
        do {
            z = o20.n();
        }
        while(!z && spliterator0.tryAdvance(o20));
        return z;
    }

    @Override  // j$.util.stream.b
    final d3 I() {
        return d3.REFERENCE;
    }

    @Override  // j$.util.stream.b
    final B0 N(long v, IntFunction intFunction0) {
        return x0.D(v, intFunction0);
    }

    @Override  // j$.util.stream.b
    final Spliterator U(b b0, Supplier supplier0, boolean z) {
        return new G3(b0, supplier0, z);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Ljava/util/function/Supplier;Z)V
    }

    @Override  // j$.util.stream.Stream
    public final boolean allMatch(Predicate predicate0) {
        return ((Boolean)this.D(x0.c0(u0.ALL, predicate0))).booleanValue();
    }

    @Override  // j$.util.stream.Stream
    public final boolean anyMatch(Predicate predicate0) {
        return ((Boolean)this.D(x0.c0(u0.ANY, predicate0))).booleanValue();
    }

    @Override  // j$.util.stream.Stream
    public final Object collect(Supplier supplier0, BiConsumer biConsumer0, BiConsumer biConsumer1) {
        Objects.requireNonNull(supplier0);
        Objects.requireNonNull(biConsumer0);
        Objects.requireNonNull(biConsumer1);
        return this.D(new D1(d3.REFERENCE, biConsumer1, biConsumer0, supplier0, 3));
    }

    @Override  // j$.util.stream.Stream
    public final long count() {
        return (long)(((Long)this.D(new F1(2))));
    }

    @Override  // j$.util.stream.Stream
    public final Stream d(a a0) {
        Objects.requireNonNull(a0);
        return new t(this, c3.p | c3.n | c3.t, a0, 6);
    }

    @Override  // j$.util.stream.Stream
    public final Stream distinct() {
        return new n(this, c3.m | c3.t, 0);  // 初始化器: Lj$/util/stream/f2;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.Stream
    public final Stream dropWhile(Predicate predicate0) {
        Objects.requireNonNull(predicate0);
        return new O3(this, k4.b, predicate0);
    }

    @Override  // j$.util.stream.Stream
    public final Stream filter(Predicate predicate0) {
        Objects.requireNonNull(predicate0);
        return new t(this, c3.t, predicate0, 4);
    }

    @Override  // j$.util.stream.Stream
    public final Optional findAny() {
        return (Optional)this.D(J.d);
    }

    @Override  // j$.util.stream.Stream
    public final Optional findFirst() {
        return (Optional)this.D(J.c);
    }

    @Override  // j$.util.stream.Stream
    public void forEach(Consumer consumer0) {
        Objects.requireNonNull(consumer0);
        this.D(new P(consumer0, false));
    }

    @Override  // j$.util.stream.Stream
    public void forEachOrdered(Consumer consumer0) {
        Objects.requireNonNull(consumer0);
        this.D(new P(consumer0, true));
    }

    @Override  // j$.util.stream.Stream
    public final Object h(j j0) {
        i i5;
        Collector.Characteristics collector$Characteristics5;
        Collector.Characteristics collector$Characteristics4;
        i i4;
        Object object6;
        i i3;
        Collector.Characteristics collector$Characteristics3;
        Collector.Characteristics collector$Characteristics2;
        i i2;
        i i1;
        Collector.Characteristics collector$Characteristics1;
        Collector.Characteristics collector$Characteristics0;
        i i0;
        if(this.isParallel()) {
            Set set0 = j0.a.characteristics();
            if(set0 != null && !set0.isEmpty()) {
                HashSet hashSet0 = new HashSet();
                Object object0 = set0.iterator().next();
                if(object0 instanceof i) {
                    for(Object object1: set0) {
                        try {
                            i0 = (i)object1;
                        }
                        catch(ClassCastException classCastException0) {
                            h.a("java.util.stream.Collector.Characteristics", classCastException0);
                            throw null;
                        }
                        if(i0 == null) {
                            collector$Characteristics0 = null;
                        }
                        else if(i0 == i.CONCURRENT) {
                            collector$Characteristics0 = Collector.Characteristics.CONCURRENT;
                        }
                        else {
                            collector$Characteristics0 = i0 == i.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH;
                        }
                        hashSet0.add(collector$Characteristics0);
                    }
                    set0 = hashSet0;
                }
                else {
                    if(object0 instanceof Collector.Characteristics) {
                        for(Object object2: set0) {
                            try {
                                collector$Characteristics1 = (Collector.Characteristics)object2;
                            }
                            catch(ClassCastException classCastException1) {
                                h.a("java.util.stream.Collector.Characteristics", classCastException1);
                                throw null;
                            }
                            if(collector$Characteristics1 == null) {
                                i1 = null;
                            }
                            else if(collector$Characteristics1 == Collector.Characteristics.CONCURRENT) {
                                i1 = i.CONCURRENT;
                            }
                            else {
                                i1 = collector$Characteristics1 == Collector.Characteristics.UNORDERED ? i.UNORDERED : i.IDENTITY_FINISH;
                            }
                            hashSet0.add(i1);
                        }
                        set0 = hashSet0;
                        goto label_47;
                    }
                    h.a("java.util.stream.Collector.Characteristics", object0.getClass());
                    throw null;
                }
            }
        label_47:
            if(!set0.contains(i.CONCURRENT)) {
                goto label_102;
            }
            else if(this.L()) {
                Set set1 = j0.a.characteristics();
                if(set1 != null && !set1.isEmpty()) {
                    HashSet hashSet1 = new HashSet();
                    Object object3 = set1.iterator().next();
                    if(object3 instanceof i) {
                        for(Object object4: set1) {
                            try {
                                i2 = (i)object4;
                            }
                            catch(ClassCastException classCastException2) {
                                h.a("java.util.stream.Collector.Characteristics", classCastException2);
                                throw null;
                            }
                            if(i2 == null) {
                                collector$Characteristics2 = null;
                            }
                            else if(i2 == i.CONCURRENT) {
                                collector$Characteristics2 = Collector.Characteristics.CONCURRENT;
                            }
                            else {
                                collector$Characteristics2 = i2 == i.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH;
                            }
                            hashSet1.add(collector$Characteristics2);
                        }
                        set1 = hashSet1;
                    }
                    else {
                        if(object3 instanceof Collector.Characteristics) {
                            for(Object object5: set1) {
                                try {
                                    collector$Characteristics3 = (Collector.Characteristics)object5;
                                }
                                catch(ClassCastException classCastException3) {
                                    h.a("java.util.stream.Collector.Characteristics", classCastException3);
                                    throw null;
                                }
                                if(collector$Characteristics3 == null) {
                                    i3 = null;
                                }
                                else if(collector$Characteristics3 == Collector.Characteristics.CONCURRENT) {
                                    i3 = i.CONCURRENT;
                                }
                                else {
                                    i3 = collector$Characteristics3 == Collector.Characteristics.UNORDERED ? i.UNORDERED : i.IDENTITY_FINISH;
                                }
                                hashSet1.add(i3);
                            }
                            set1 = hashSet1;
                            goto label_95;
                        }
                        h.a("java.util.stream.Collector.Characteristics", object3.getClass());
                        throw null;
                    }
                }
            label_95:
                if(set1.contains(i.UNORDERED)) {
                    object6 = j0.a.supplier().get();
                    this.forEach(new o0(3, j0.a.accumulator(), object6));
                }
                else {
                    goto label_102;
                }
            }
            else {
                object6 = j0.a.supplier().get();
                this.forEach(new o0(3, j0.a.accumulator(), object6));
            }
        }
        else {
        label_102:
            Supplier supplier0 = ((j)Objects.requireNonNull(j0)).a.supplier();
            BiConsumer biConsumer0 = j0.a.accumulator();
            BinaryOperator binaryOperator0 = j0.a.combiner();
            object6 = this.D(new K1(d3.REFERENCE, binaryOperator0, biConsumer0, supplier0, j0));
        }
        Set set2 = j0.a.characteristics();
        if(set2 != null && !set2.isEmpty()) {
            HashSet hashSet2 = new HashSet();
            Object object7 = set2.iterator().next();
            if(object7 instanceof i) {
                for(Object object8: set2) {
                    try {
                        i4 = (i)object8;
                    }
                    catch(ClassCastException classCastException4) {
                        h.a("java.util.stream.Collector.Characteristics", classCastException4);
                        throw null;
                    }
                    if(i4 == null) {
                        collector$Characteristics4 = null;
                    }
                    else if(i4 == i.CONCURRENT) {
                        collector$Characteristics4 = Collector.Characteristics.CONCURRENT;
                    }
                    else {
                        collector$Characteristics4 = i4 == i.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH;
                    }
                    hashSet2.add(collector$Characteristics4);
                }
                return hashSet2.contains(i.IDENTITY_FINISH) ? object6 : j0.a.finisher().apply(object6);
            }
            if(object7 instanceof Collector.Characteristics) {
                for(Object object9: set2) {
                    try {
                        collector$Characteristics5 = (Collector.Characteristics)object9;
                    }
                    catch(ClassCastException classCastException5) {
                        h.a("java.util.stream.Collector.Characteristics", classCastException5);
                        throw null;
                    }
                    if(collector$Characteristics5 == null) {
                        i5 = null;
                    }
                    else if(collector$Characteristics5 == Collector.Characteristics.CONCURRENT) {
                        i5 = i.CONCURRENT;
                    }
                    else {
                        i5 = collector$Characteristics5 == Collector.Characteristics.UNORDERED ? i.UNORDERED : i.IDENTITY_FINISH;
                    }
                    hashSet2.add(i5);
                }
                return hashSet2.contains(i.IDENTITY_FINISH) ? object6 : j0.a.finisher().apply(object6);
            }
            h.a("java.util.stream.Collector.Characteristics", object7.getClass());
            throw null;
        }
        return set2.contains(i.IDENTITY_FINISH) ? object6 : j0.a.finisher().apply(object6);
    }

    @Override  // j$.util.stream.h
    public final Iterator iterator() {
        return t0.i(this.spliterator());
    }

    @Override  // j$.util.stream.Stream
    public final Stream limit(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return x0.d0(this, 0L, v);
    }

    @Override  // j$.util.stream.Stream
    public final Stream map(Function function0) {
        Objects.requireNonNull(function0);
        return new t(this, c3.p | c3.n, function0, 5);
    }

    @Override  // j$.util.stream.Stream
    public final E mapToDouble(ToDoubleFunction toDoubleFunction0) {
        Objects.requireNonNull(toDoubleFunction0);
        return new y(this, c3.p | c3.n, toDoubleFunction0, 2);
    }

    @Override  // j$.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction0) {
        Objects.requireNonNull(toIntFunction0);
        return new W(this, c3.p | c3.n, toIntFunction0, 3);
    }

    @Override  // j$.util.stream.Stream
    public final m0 mapToLong(ToLongFunction toLongFunction0) {
        Objects.requireNonNull(toLongFunction0);
        return new g0(this, c3.p | c3.n, toLongFunction0, 3);
    }

    @Override  // j$.util.stream.Stream
    public final Optional max(Comparator comparator0) {
        Objects.requireNonNull(comparator0);
        return this.reduce(new j..util.function.a(0, comparator0));
    }

    @Override  // j$.util.stream.Stream
    public final Optional min(Comparator comparator0) {
        Objects.requireNonNull(comparator0);
        return this.reduce(new j..util.function.a(1, comparator0));
    }

    @Override  // j$.util.stream.Stream
    public final boolean noneMatch(Predicate predicate0) {
        return ((Boolean)this.D(x0.c0(u0.NONE, predicate0))).booleanValue();
    }

    @Override  // j$.util.stream.Stream
    public final m0 o(a a0) {
        Objects.requireNonNull(a0);
        return new g0(this, c3.p | c3.n | c3.t, a0, 2);
    }

    @Override  // j$.util.stream.Stream
    public final Stream peek(Consumer consumer0) {
        Objects.requireNonNull(consumer0);
        return new t(this, consumer0);
    }

    @Override  // j$.util.stream.Stream
    public final Optional reduce(BinaryOperator binaryOperator0) {
        Objects.requireNonNull(binaryOperator0);
        return (Optional)this.D(new B1(d3.REFERENCE, binaryOperator0, 2));
    }

    @Override  // j$.util.stream.Stream
    public final Object reduce(Object object0, BiFunction biFunction0, BinaryOperator binaryOperator0) {
        Objects.requireNonNull(biFunction0);
        Objects.requireNonNull(binaryOperator0);
        return this.D(new D1(d3.REFERENCE, binaryOperator0, biFunction0, object0, 2));
    }

    @Override  // j$.util.stream.Stream
    public final Object reduce(Object object0, BinaryOperator binaryOperator0) {
        Objects.requireNonNull(binaryOperator0);
        Objects.requireNonNull(binaryOperator0);
        return this.D(new D1(d3.REFERENCE, binaryOperator0, binaryOperator0, object0, 2));
    }

    @Override  // j$.util.stream.Stream
    public final Stream skip(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return v1 == 0 ? this : x0.d0(this, v, -1L);
    }

    @Override  // j$.util.stream.Stream
    public final Stream sorted() {
        return new J2(this);
    }

    @Override  // j$.util.stream.Stream
    public final Stream sorted(Comparator comparator0) {
        return new J2(this, comparator0);
    }

    @Override  // j$.util.stream.Stream
    public final IntStream t(a a0) {
        Objects.requireNonNull(a0);
        return new W(this, c3.p | c3.n | c3.t, a0, 4);
    }

    @Override  // j$.util.stream.Stream
    public final Stream takeWhile(Predicate predicate0) {
        Objects.requireNonNull(predicate0);
        return new M3(this, k4.a, predicate0);
    }

    @Override  // j$.util.stream.Stream
    public final Object[] toArray() {
        return this.toArray(new b2(0));
    }

    @Override  // j$.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction0) {
        return x0.N(this.E(intFunction0), intFunction0).o(intFunction0);
    }

    @Override  // j$.util.stream.Stream
    public final E z(a a0) {
        Objects.requireNonNull(a0);
        return new y(this, c3.p | c3.n | c3.t, a0, 3);
    }
}

