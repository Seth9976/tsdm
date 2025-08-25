package j$.util.stream;

import j..util.O;
import j..util.Spliterator.Wrapper;
import j..util.a0;
import j..util.e;
import java.util.Iterator;
import java.util.LongSummaryStatistics;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.PrimitiveIterator.OfLong;
import java.util.Spliterator.OfLong;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public final class l0 implements LongStream {
    public final m0 a;

    private l0(m0 m00) {
        this.a = m00;
    }

    @Override
    public final boolean allMatch(LongPredicate longPredicate0) {
        return this.a.r();
    }

    @Override
    public final boolean anyMatch(LongPredicate longPredicate0) {
        return this.a.w();
    }

    @Override
    public final DoubleStream asDoubleStream() {
        return D.k(this.a.asDoubleStream());
    }

    @Override
    public final OptionalDouble average() {
        return e.n(this.a.average());
    }

    @Override
    public final Stream boxed() {
        return Stream.Wrapper.convert(this.a.boxed());
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final Object collect(Supplier supplier0, ObjLongConsumer objLongConsumer0, BiConsumer biConsumer0) {
        return this.a.collect(supplier0, objLongConsumer0, biConsumer0);
    }

    @Override
    public final long count() {
        return this.a.count();
    }

    @Override
    public final LongStream distinct() {
        return l0.k(this.a.distinct());
    }

    @Override
    public final LongStream dropWhile(LongPredicate longPredicate0) {
        return l0.k(this.a.c());
    }

    @Override
    public final boolean equals(Object object0) {
        m0 m00 = this.a;
        if(object0 instanceof l0) {
            object0 = ((l0)object0).a;
        }
        return m00.equals(object0);
    }

    @Override
    public final LongStream filter(LongPredicate longPredicate0) {
        return l0.k(this.a.b());
    }

    @Override
    public final OptionalLong findAny() {
        return e.p(this.a.findAny());
    }

    @Override
    public final OptionalLong findFirst() {
        return e.p(this.a.findFirst());
    }

    @Override
    public final LongStream flatMap(LongFunction longFunction0) {
        a a0 = new a(9);
        a0.b = longFunction0;
        return l0.k(this.a.d(a0));
    }

    @Override
    public final void forEach(LongConsumer longConsumer0) {
        this.a.forEach(longConsumer0);
    }

    @Override
    public final void forEachOrdered(LongConsumer longConsumer0) {
        this.a.forEachOrdered(longConsumer0);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final boolean isParallel() {
        return this.a.isParallel();
    }

    @Override
    public final Iterator iterator() {
        return this.a.iterator();
    }

    @Override
    public final PrimitiveIterator.OfLong iterator() {
        return O.a(this.a.iterator());
    }

    public static LongStream k(m0 m00) {
        if(m00 == null) {
            return null;
        }
        return m00 instanceof k0 ? ((k0)m00).a : new l0(m00);
    }

    @Override
    public final LongStream limit(long v) {
        return l0.k(this.a.limit(v));
    }

    @Override
    public final LongStream map(LongUnaryOperator longUnaryOperator0) {
        return l0.k(this.a.e());
    }

    @Override
    public final DoubleStream mapToDouble(LongToDoubleFunction longToDoubleFunction0) {
        return D.k(this.a.l());
    }

    @Override
    public final IntStream mapToInt(LongToIntFunction longToIntFunction0) {
        return IntStream.Wrapper.convert(this.a.x());
    }

    @Override
    public final Stream mapToObj(LongFunction longFunction0) {
        return Stream.Wrapper.convert(this.a.mapToObj(longFunction0));
    }

    @Override
    public final OptionalLong max() {
        return e.p(this.a.max());
    }

    @Override
    public final OptionalLong min() {
        return e.p(this.a.min());
    }

    @Override
    public final boolean noneMatch(LongPredicate longPredicate0) {
        return this.a.n();
    }

    @Override
    public final BaseStream onClose(Runnable runnable0) {
        return g.k(this.a.onClose(runnable0));
    }

    @Override
    public final BaseStream parallel() {
        return g.k(this.a.parallel());
    }

    @Override
    public final LongStream parallel() {
        return l0.k(this.a.parallel());
    }

    @Override
    public final LongStream peek(LongConsumer longConsumer0) {
        return l0.k(this.a.peek(longConsumer0));
    }

    @Override
    public final long reduce(long v, LongBinaryOperator longBinaryOperator0) {
        return this.a.reduce(v, longBinaryOperator0);
    }

    @Override
    public final OptionalLong reduce(LongBinaryOperator longBinaryOperator0) {
        return e.p(this.a.reduce(longBinaryOperator0));
    }

    @Override
    public final BaseStream sequential() {
        return g.k(this.a.sequential());
    }

    @Override
    public final LongStream sequential() {
        return l0.k(this.a.sequential());
    }

    @Override
    public final LongStream skip(long v) {
        return l0.k(this.a.skip(v));
    }

    @Override
    public final LongStream sorted() {
        return l0.k(this.a.sorted());
    }

    @Override
    public final Spliterator.OfLong spliterator() {
        return a0.a(this.a.spliterator());
    }

    @Override
    public final Spliterator spliterator() {
        return Spliterator.Wrapper.convert(this.a.spliterator());
    }

    @Override
    public final long sum() {
        return this.a.sum();
    }

    @Override
    public final LongSummaryStatistics summaryStatistics() {
        this.a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert to java.util.LongSummaryStatistics");
    }

    @Override
    public final LongStream takeWhile(LongPredicate longPredicate0) {
        return l0.k(this.a.a());
    }

    @Override
    public final long[] toArray() {
        return this.a.toArray();
    }

    @Override
    public final BaseStream unordered() {
        return g.k(this.a.unordered());
    }
}

