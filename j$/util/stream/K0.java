package j$.util.stream;

import j..util.A;
import j..util.B;
import j..util.D;
import j..util.N;
import j..util.P;
import j..util.Spliterator;
import j..util.Z;
import j..util.b0;
import j..util.e;
import j..util.f0;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;

public final class k0 implements m0 {
    public final LongStream a;

    private k0(LongStream longStream0) {
        this.a = longStream0;
    }

    @Override  // j$.util.stream.m0
    public final m0 a() {
        return k0.k(this.a.takeWhile(null));
    }

    @Override  // j$.util.stream.m0
    public final E asDoubleStream() {
        return C.k(this.a.asDoubleStream());
    }

    @Override  // j$.util.stream.m0
    public final B average() {
        return e.j(this.a.average());
    }

    @Override  // j$.util.stream.m0
    public final m0 b() {
        return k0.k(this.a.filter(null));
    }

    @Override  // j$.util.stream.m0
    public final Stream boxed() {
        return Z2.k(this.a.boxed());
    }

    @Override  // j$.util.stream.m0
    public final m0 c() {
        return k0.k(this.a.dropWhile(null));
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override  // j$.util.stream.m0
    public final Object collect(Supplier supplier0, ObjLongConsumer objLongConsumer0, BiConsumer biConsumer0) {
        return this.a.collect(supplier0, objLongConsumer0, biConsumer0);
    }

    @Override  // j$.util.stream.m0
    public final long count() {
        return this.a.count();
    }

    @Override  // j$.util.stream.m0
    public final m0 d(a a0) {
        a a1 = new a(9);
        a1.b = a0;
        return k0.k(this.a.flatMap(a1));
    }

    @Override  // j$.util.stream.m0
    public final m0 distinct() {
        return k0.k(this.a.distinct());
    }

    @Override  // j$.util.stream.m0
    public final m0 e() {
        return k0.k(this.a.map(null));
    }

    @Override
    public final boolean equals(Object object0) {
        LongStream longStream0 = this.a;
        if(object0 instanceof k0) {
            object0 = ((k0)object0).a;
        }
        return longStream0.equals(object0);
    }

    @Override  // j$.util.stream.m0
    public final D findAny() {
        return e.l(this.a.findAny());
    }

    @Override  // j$.util.stream.m0
    public final D findFirst() {
        return e.l(this.a.findFirst());
    }

    @Override  // j$.util.stream.m0
    public final void forEach(LongConsumer longConsumer0) {
        this.a.forEach(longConsumer0);
    }

    @Override  // j$.util.stream.m0
    public final void forEachOrdered(LongConsumer longConsumer0) {
        this.a.forEachOrdered(longConsumer0);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // j$.util.stream.h
    public final boolean isParallel() {
        return this.a.isParallel();
    }

    @Override  // j$.util.stream.m0
    public final P iterator() {
        return N.a(this.a.iterator());
    }

    @Override  // j$.util.stream.h
    public final Iterator iterator() {
        return this.a.iterator();
    }

    public static m0 k(LongStream longStream0) {
        if(longStream0 == null) {
            return null;
        }
        return longStream0 instanceof l0 ? ((l0)longStream0).a : new k0(longStream0);
    }

    @Override  // j$.util.stream.m0
    public final E l() {
        return C.k(this.a.mapToDouble(null));
    }

    @Override  // j$.util.stream.m0
    public final m0 limit(long v) {
        return k0.k(this.a.limit(v));
    }

    @Override  // j$.util.stream.m0
    public final Stream mapToObj(LongFunction longFunction0) {
        return Z2.k(this.a.mapToObj(longFunction0));
    }

    @Override  // j$.util.stream.m0
    public final D max() {
        return e.l(this.a.max());
    }

    @Override  // j$.util.stream.m0
    public final D min() {
        return e.l(this.a.min());
    }

    @Override  // j$.util.stream.m0
    public final boolean n() {
        return this.a.noneMatch(null);
    }

    @Override  // j$.util.stream.h
    public final h onClose(Runnable runnable0) {
        return f.k(this.a.onClose(runnable0));
    }

    @Override  // j$.util.stream.h
    public final h parallel() {
        return f.k(this.a.parallel());
    }

    @Override  // j$.util.stream.m0
    public final m0 parallel() {
        return k0.k(this.a.parallel());
    }

    @Override  // j$.util.stream.m0
    public final m0 peek(LongConsumer longConsumer0) {
        return k0.k(this.a.peek(longConsumer0));
    }

    @Override  // j$.util.stream.m0
    public final boolean r() {
        return this.a.allMatch(null);
    }

    @Override  // j$.util.stream.m0
    public final long reduce(long v, LongBinaryOperator longBinaryOperator0) {
        return this.a.reduce(v, longBinaryOperator0);
    }

    @Override  // j$.util.stream.m0
    public final D reduce(LongBinaryOperator longBinaryOperator0) {
        return e.l(this.a.reduce(longBinaryOperator0));
    }

    @Override  // j$.util.stream.h
    public final h sequential() {
        return f.k(this.a.sequential());
    }

    @Override  // j$.util.stream.m0
    public final m0 sequential() {
        return k0.k(this.a.sequential());
    }

    @Override  // j$.util.stream.m0
    public final m0 skip(long v) {
        return k0.k(this.a.skip(v));
    }

    @Override  // j$.util.stream.m0
    public final m0 sorted() {
        return k0.k(this.a.sorted());
    }

    @Override  // j$.util.stream.h
    public final Spliterator spliterator() {
        return f0.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.m0
    public final b0 spliterator() {
        return Z.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.m0
    public final long sum() {
        return this.a.sum();
    }

    @Override  // j$.util.stream.m0
    public final A summaryStatistics() {
        this.a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }

    @Override  // j$.util.stream.m0
    public final long[] toArray() {
        return this.a.toArray();
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return f.k(this.a.unordered());
    }

    @Override  // j$.util.stream.m0
    public final boolean w() {
        return this.a.anyMatch(null);
    }

    @Override  // j$.util.stream.m0
    public final IntStream x() {
        return IntStream.VivifiedWrapper.convert(this.a.mapToInt(null));
    }
}

