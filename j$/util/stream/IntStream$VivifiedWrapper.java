package j$.util.stream;

import j..util.B;
import j..util.J;
import j..util.L;
import j..util.Spliterator;
import j..util.W;
import j..util.Y;
import j..util.e;
import j..util.f0;
import j..util.y;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

public final class IntStream.VivifiedWrapper implements IntStream {
    public final java.util.stream.IntStream a;

    private IntStream.VivifiedWrapper(java.util.stream.IntStream intStream0) {
        this.a = intStream0;
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream a() {
        return IntStream.VivifiedWrapper.convert(this.a.takeWhile(null));
    }

    @Override  // j$.util.stream.IntStream
    public final E asDoubleStream() {
        return C.k(this.a.asDoubleStream());
    }

    @Override  // j$.util.stream.IntStream
    public final m0 asLongStream() {
        return k0.k(this.a.asLongStream());
    }

    @Override  // j$.util.stream.IntStream
    public final B average() {
        return e.j(this.a.average());
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream b() {
        return IntStream.VivifiedWrapper.convert(this.a.filter(null));
    }

    @Override  // j$.util.stream.IntStream
    public final Stream boxed() {
        return Z2.k(this.a.boxed());
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream c() {
        return IntStream.VivifiedWrapper.convert(this.a.dropWhile(null));
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override  // j$.util.stream.IntStream
    public final Object collect(Supplier supplier0, ObjIntConsumer objIntConsumer0, BiConsumer biConsumer0) {
        return this.a.collect(supplier0, objIntConsumer0, biConsumer0);
    }

    public static IntStream convert(java.util.stream.IntStream intStream0) {
        if(intStream0 == null) {
            return null;
        }
        return intStream0 instanceof IntStream.Wrapper ? ((IntStream.Wrapper)intStream0).a : new IntStream.VivifiedWrapper(intStream0);
    }

    @Override  // j$.util.stream.IntStream
    public final long count() {
        return this.a.count();
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream distinct() {
        return IntStream.VivifiedWrapper.convert(this.a.distinct());
    }

    @Override
    public final boolean equals(Object object0) {
        java.util.stream.IntStream intStream0 = this.a;
        if(object0 instanceof IntStream.VivifiedWrapper) {
            object0 = ((IntStream.VivifiedWrapper)object0).a;
        }
        return intStream0.equals(object0);
    }

    @Override  // j$.util.stream.IntStream
    public final E f() {
        return C.k(this.a.mapToDouble(null));
    }

    @Override  // j$.util.stream.IntStream
    public final j..util.C findAny() {
        return e.k(this.a.findAny());
    }

    @Override  // j$.util.stream.IntStream
    public final j..util.C findFirst() {
        return e.k(this.a.findFirst());
    }

    @Override  // j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer0) {
        this.a.forEach(intConsumer0);
    }

    @Override  // j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer0) {
        this.a.forEachOrdered(intConsumer0);
    }

    @Override  // j$.util.stream.IntStream
    public final boolean g() {
        return this.a.noneMatch(null);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // j$.util.stream.h
    public final boolean isParallel() {
        return this.a.isParallel();
    }

    @Override  // j$.util.stream.IntStream
    public final L iterator() {
        return J.a(this.a.iterator());
    }

    @Override  // j$.util.stream.h
    public final Iterator iterator() {
        return this.a.iterator();
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream limit(long v) {
        return IntStream.VivifiedWrapper.convert(this.a.limit(v));
    }

    @Override  // j$.util.stream.IntStream
    public final m0 m() {
        return k0.k(this.a.mapToLong(null));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream map(IntUnaryOperator intUnaryOperator0) {
        return IntStream.VivifiedWrapper.convert(this.a.map(intUnaryOperator0));
    }

    @Override  // j$.util.stream.IntStream
    public final Stream mapToObj(IntFunction intFunction0) {
        return Z2.k(this.a.mapToObj(intFunction0));
    }

    @Override  // j$.util.stream.IntStream
    public final j..util.C max() {
        return e.k(this.a.max());
    }

    @Override  // j$.util.stream.IntStream
    public final j..util.C min() {
        return e.k(this.a.min());
    }

    @Override  // j$.util.stream.h
    public final h onClose(Runnable runnable0) {
        return f.k(this.a.onClose(runnable0));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream parallel() {
        return IntStream.VivifiedWrapper.convert(this.a.parallel());
    }

    @Override  // j$.util.stream.h
    public final h parallel() {
        return f.k(this.a.parallel());
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer0) {
        return IntStream.VivifiedWrapper.convert(this.a.peek(intConsumer0));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream q(P0 p00) {
        P0 p01 = new P0();  // 初始化器: Ljava/lang/Object;-><init>()V
        p01.a = p00;
        return IntStream.VivifiedWrapper.convert(this.a.flatMap(p01));
    }

    @Override  // j$.util.stream.IntStream
    public final int reduce(int v, IntBinaryOperator intBinaryOperator0) {
        return this.a.reduce(v, intBinaryOperator0);
    }

    @Override  // j$.util.stream.IntStream
    public final j..util.C reduce(IntBinaryOperator intBinaryOperator0) {
        return e.k(this.a.reduce(intBinaryOperator0));
    }

    @Override  // j$.util.stream.IntStream
    public final boolean s() {
        return this.a.anyMatch(null);
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream sequential() {
        return IntStream.VivifiedWrapper.convert(this.a.sequential());
    }

    @Override  // j$.util.stream.h
    public final h sequential() {
        return f.k(this.a.sequential());
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream skip(long v) {
        return IntStream.VivifiedWrapper.convert(this.a.skip(v));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream sorted() {
        return IntStream.VivifiedWrapper.convert(this.a.sorted());
    }

    @Override  // j$.util.stream.h
    public final Spliterator spliterator() {
        return f0.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.IntStream
    public final Y spliterator() {
        return W.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.IntStream
    public final int sum() {
        return this.a.sum();
    }

    @Override  // j$.util.stream.IntStream
    public final y summaryStatistics() {
        this.a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.IntSummaryStatistics");
    }

    @Override  // j$.util.stream.IntStream
    public final int[] toArray() {
        return this.a.toArray();
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return f.k(this.a.unordered());
    }

    @Override  // j$.util.stream.IntStream
    public final boolean v() {
        return this.a.allMatch(null);
    }
}

