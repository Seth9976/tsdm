package j$.util.stream;

import j..util.B;
import j..util.C;
import j..util.L;
import j..util.Y;
import j..util.y;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

public interface IntStream extends h {
    IntStream a();

    E asDoubleStream();

    m0 asLongStream();

    B average();

    IntStream b();

    Stream boxed();

    IntStream c();

    Object collect(Supplier arg1, ObjIntConsumer arg2, BiConsumer arg3);

    long count();

    IntStream distinct();

    E f();

    C findAny();

    C findFirst();

    void forEach(IntConsumer arg1);

    void forEachOrdered(IntConsumer arg1);

    boolean g();

    L iterator();

    IntStream limit(long arg1);

    m0 m();

    IntStream map(IntUnaryOperator arg1);

    Stream mapToObj(IntFunction arg1);

    C max();

    C min();

    IntStream parallel();

    IntStream peek(IntConsumer arg1);

    IntStream q(P0 arg1);

    int reduce(int arg1, IntBinaryOperator arg2);

    C reduce(IntBinaryOperator arg1);

    boolean s();

    IntStream sequential();

    IntStream skip(long arg1);

    IntStream sorted();

    Y spliterator();

    int sum();

    y summaryStatistics();

    int[] toArray();

    boolean v();
}

