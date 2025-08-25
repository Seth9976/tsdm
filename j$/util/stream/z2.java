package j$.util.stream;

import j..util.Optional;
import j..util.Spliterator;
import j..util.e;
import j..util.f0;
import java.util.Comparator;
import java.util.Iterator;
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

public final class Z2 implements Stream {
    public final java.util.stream.Stream a;

    private Z2(java.util.stream.Stream stream0) {
        this.a = stream0;
    }

    @Override  // j$.util.stream.Stream
    public final boolean allMatch(Predicate predicate0) {
        return this.a.allMatch(predicate0);
    }

    @Override  // j$.util.stream.Stream
    public final boolean anyMatch(Predicate predicate0) {
        return this.a.anyMatch(predicate0);
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override  // j$.util.stream.Stream
    public final Object collect(Supplier supplier0, BiConsumer biConsumer0, BiConsumer biConsumer1) {
        return this.a.collect(supplier0, biConsumer0, biConsumer1);
    }

    @Override  // j$.util.stream.Stream
    public final long count() {
        return this.a.count();
    }

    @Override  // j$.util.stream.Stream
    public final Stream d(a a0) {
        a a1 = x0.R(a0);
        return Z2.k(this.a.flatMap(a1));
    }

    @Override  // j$.util.stream.Stream
    public final Stream distinct() {
        return Z2.k(this.a.distinct());
    }

    @Override  // j$.util.stream.Stream
    public final Stream dropWhile(Predicate predicate0) {
        return Z2.k(this.a.dropWhile(predicate0));
    }

    @Override
    public final boolean equals(Object object0) {
        java.util.stream.Stream stream0 = this.a;
        if(object0 instanceof Z2) {
            object0 = ((Z2)object0).a;
        }
        return stream0.equals(object0);
    }

    @Override  // j$.util.stream.Stream
    public final Stream filter(Predicate predicate0) {
        return Z2.k(this.a.filter(predicate0));
    }

    @Override  // j$.util.stream.Stream
    public final Optional findAny() {
        return e.i(this.a.findAny());
    }

    @Override  // j$.util.stream.Stream
    public final Optional findFirst() {
        return e.i(this.a.findFirst());
    }

    @Override  // j$.util.stream.Stream
    public final void forEach(Consumer consumer0) {
        this.a.forEach(consumer0);
    }

    @Override  // j$.util.stream.Stream
    public final void forEachOrdered(Consumer consumer0) {
        this.a.forEachOrdered(consumer0);
    }

    @Override  // j$.util.stream.Stream
    public final Object h(j j0) {
        return j0 == null ? this.a.collect(null) : this.a.collect(j0.a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // j$.util.stream.h
    public final boolean isParallel() {
        return this.a.isParallel();
    }

    @Override  // j$.util.stream.h
    public final Iterator iterator() {
        return this.a.iterator();
    }

    public static Stream k(java.util.stream.Stream stream0) {
        if(stream0 == null) {
            return null;
        }
        return stream0 instanceof Stream.Wrapper ? ((Stream.Wrapper)stream0).a : new Z2(stream0);
    }

    @Override  // j$.util.stream.Stream
    public final Stream limit(long v) {
        return Z2.k(this.a.limit(v));
    }

    @Override  // j$.util.stream.Stream
    public final Stream map(Function function0) {
        return Z2.k(this.a.map(function0));
    }

    @Override  // j$.util.stream.Stream
    public final E mapToDouble(ToDoubleFunction toDoubleFunction0) {
        return C.k(this.a.mapToDouble(toDoubleFunction0));
    }

    @Override  // j$.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction0) {
        return IntStream.VivifiedWrapper.convert(this.a.mapToInt(toIntFunction0));
    }

    @Override  // j$.util.stream.Stream
    public final m0 mapToLong(ToLongFunction toLongFunction0) {
        return k0.k(this.a.mapToLong(toLongFunction0));
    }

    @Override  // j$.util.stream.Stream
    public final Optional max(Comparator comparator0) {
        return e.i(this.a.max(comparator0));
    }

    @Override  // j$.util.stream.Stream
    public final Optional min(Comparator comparator0) {
        return e.i(this.a.min(comparator0));
    }

    @Override  // j$.util.stream.Stream
    public final boolean noneMatch(Predicate predicate0) {
        return this.a.noneMatch(predicate0);
    }

    @Override  // j$.util.stream.Stream
    public final m0 o(a a0) {
        a a1 = x0.R(a0);
        return k0.k(this.a.flatMapToLong(a1));
    }

    @Override  // j$.util.stream.h
    public final h onClose(Runnable runnable0) {
        return f.k(this.a.onClose(runnable0));
    }

    @Override  // j$.util.stream.h
    public final h parallel() {
        return f.k(this.a.parallel());
    }

    @Override  // j$.util.stream.Stream
    public final Stream peek(Consumer consumer0) {
        return Z2.k(this.a.peek(consumer0));
    }

    @Override  // j$.util.stream.Stream
    public final Optional reduce(BinaryOperator binaryOperator0) {
        return e.i(this.a.reduce(binaryOperator0));
    }

    @Override  // j$.util.stream.Stream
    public final Object reduce(Object object0, BiFunction biFunction0, BinaryOperator binaryOperator0) {
        return this.a.reduce(object0, biFunction0, binaryOperator0);
    }

    @Override  // j$.util.stream.Stream
    public final Object reduce(Object object0, BinaryOperator binaryOperator0) {
        return this.a.reduce(object0, binaryOperator0);
    }

    @Override  // j$.util.stream.h
    public final h sequential() {
        return f.k(this.a.sequential());
    }

    @Override  // j$.util.stream.Stream
    public final Stream skip(long v) {
        return Z2.k(this.a.skip(v));
    }

    @Override  // j$.util.stream.Stream
    public final Stream sorted() {
        return Z2.k(this.a.sorted());
    }

    @Override  // j$.util.stream.Stream
    public final Stream sorted(Comparator comparator0) {
        return Z2.k(this.a.sorted(comparator0));
    }

    @Override  // j$.util.stream.h
    public final Spliterator spliterator() {
        return f0.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.Stream
    public final IntStream t(a a0) {
        a a1 = x0.R(a0);
        return IntStream.VivifiedWrapper.convert(this.a.flatMapToInt(a1));
    }

    @Override  // j$.util.stream.Stream
    public final Stream takeWhile(Predicate predicate0) {
        return Z2.k(this.a.takeWhile(predicate0));
    }

    @Override  // j$.util.stream.Stream
    public final Object[] toArray() {
        return this.a.toArray();
    }

    @Override  // j$.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction0) {
        return this.a.toArray(intFunction0);
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return f.k(this.a.unordered());
    }

    @Override  // j$.util.stream.Stream
    public final E z(a a0) {
        a a1 = x0.R(a0);
        return C.k(this.a.flatMapToDouble(a1));
    }
}

