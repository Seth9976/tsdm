package j$.util.stream;

import j..util.B;
import j..util.C;
import j..util.L;
import j..util.Objects;
import j..util.Spliterator;
import j..util.Y;
import j..util.t0;
import j..util.y;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

abstract class b0 extends b implements IntStream {
    @Override  // j$.util.stream.b
    final J0 F(b b0, Spliterator spliterator0, boolean z, IntFunction intFunction0) {
        return x0.G(b0, spliterator0, z);
    }

    @Override  // j$.util.stream.b
    final boolean H(Spliterator spliterator0, o2 o20) {
        boolean z;
        IntConsumer intConsumer0;
        Y y0 = b0.Z(spliterator0);
        if(o20 instanceof IntConsumer) {
            intConsumer0 = (IntConsumer)o20;
            goto label_7;
        }
        if(!L3.a) {
            Objects.requireNonNull(o20);
            intConsumer0 = new U(o20);
            do {
            label_7:
                z = o20.n();
            }
            while(!z && y0.tryAdvance(intConsumer0));
            return z;
        }
        L3.a(b.class, "using IntStream.adapt(Sink<Integer> s)");
        throw null;
    }

    @Override  // j$.util.stream.b
    final d3 I() {
        return d3.INT_VALUE;
    }

    @Override  // j$.util.stream.b
    final B0 N(long v, IntFunction intFunction0) {
        return x0.S(v);
    }

    @Override  // j$.util.stream.b
    final Spliterator U(b b0, Supplier supplier0, boolean z) {
        return new p3(b0, supplier0, z);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Ljava/util/function/Supplier;Z)V
    }

    private static Y Z(Spliterator spliterator0) {
        if(spliterator0 instanceof Y) {
            return (Y)spliterator0;
        }
        if(!L3.a) {
            throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
        }
        L3.a(b.class, "using IntStream.adapt(Spliterator<Integer> s)");
        throw null;
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream a() {
        Objects.requireNonNull(null);
        return new Q3(this, k4.a, 0);  // 初始化器: Lj$/util/stream/a0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.IntStream
    public final E asDoubleStream() {
        return new u(this, 0, 3);
    }

    @Override  // j$.util.stream.IntStream
    public final m0 asLongStream() {
        return new w(this, 0, 1);
    }

    @Override  // j$.util.stream.IntStream
    public final B average() {
        long[] arr_v = (long[])this.collect(new r(14), new r(15), new r(16));
        long v = arr_v[0];
        return v <= 0L ? B.a() : B.d(((double)arr_v[1]) / ((double)v));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream b() {
        Objects.requireNonNull(null);
        return new v(this, c3.t, 2);
    }

    @Override  // j$.util.stream.IntStream
    public final Stream boxed() {
        return new t(this, 0, new r(8), 1);
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream c() {
        Objects.requireNonNull(null);
        return new S3(this, k4.b, 0);  // 初始化器: Lj$/util/stream/a0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.IntStream
    public final Object collect(Supplier supplier0, ObjIntConsumer objIntConsumer0, BiConsumer biConsumer0) {
        Objects.requireNonNull(biConsumer0);
        q q0 = new q(biConsumer0, 1);
        Objects.requireNonNull(supplier0);
        Objects.requireNonNull(objIntConsumer0);
        Objects.requireNonNull(q0);
        return this.D(new D1(d3.INT_VALUE, q0, objIntConsumer0, supplier0, 4));
    }

    @Override  // j$.util.stream.IntStream
    public final long count() {
        return (long)(((Long)this.D(new F1(3))));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((g2)this.boxed()).distinct().mapToInt(new r(7));
    }

    @Override  // j$.util.stream.IntStream
    public final E f() {
        Objects.requireNonNull(null);
        return new u(this, c3.p | c3.n, 4);
    }

    @Override  // j$.util.stream.IntStream
    public final C findAny() {
        return (C)this.D(H.d);
    }

    @Override  // j$.util.stream.IntStream
    public final C findFirst() {
        return (C)this.D(H.c);
    }

    @Override  // j$.util.stream.IntStream
    public void forEach(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        this.D(new N(intConsumer0, false));
    }

    @Override  // j$.util.stream.IntStream
    public void forEachOrdered(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        this.D(new N(intConsumer0, true));
    }

    @Override  // j$.util.stream.IntStream
    public final boolean g() {
        return ((Boolean)this.D(x0.Z(u0.NONE))).booleanValue();
    }

    @Override  // j$.util.stream.IntStream
    public final L iterator() {
        return t0.g(this.spliterator());
    }

    @Override  // j$.util.stream.h
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream limit(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return x0.Y(this, 0L, v);
    }

    @Override  // j$.util.stream.IntStream
    public final m0 m() {
        Objects.requireNonNull(null);
        return new w(this, c3.p | c3.n, 2);
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream map(IntUnaryOperator intUnaryOperator0) {
        Objects.requireNonNull(intUnaryOperator0);
        return new W(this, c3.p | c3.n, intUnaryOperator0, 1);
    }

    @Override  // j$.util.stream.IntStream
    public final Stream mapToObj(IntFunction intFunction0) {
        Objects.requireNonNull(intFunction0);
        return new t(this, c3.p | c3.n, intFunction0, 1);
    }

    @Override  // j$.util.stream.IntStream
    public final C max() {
        return this.reduce(new r(13));
    }

    @Override  // j$.util.stream.IntStream
    public final C min() {
        return this.reduce(new r(9));
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer0) {
        Objects.requireNonNull(intConsumer0);
        return new W(this, intConsumer0);
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream q(P0 p00) {
        Objects.requireNonNull(p00);
        return new W(this, c3.p | c3.n | c3.t, p00, 2);
    }

    @Override  // j$.util.stream.IntStream
    public final int reduce(int v, IntBinaryOperator intBinaryOperator0) {
        Objects.requireNonNull(intBinaryOperator0);
        return (int)(((Integer)this.D(new O1(d3.INT_VALUE, intBinaryOperator0, v))));
    }

    @Override  // j$.util.stream.IntStream
    public final C reduce(IntBinaryOperator intBinaryOperator0) {
        Objects.requireNonNull(intBinaryOperator0);
        return (C)this.D(new B1(d3.INT_VALUE, intBinaryOperator0, 3));
    }

    @Override  // j$.util.stream.IntStream
    public final boolean s() {
        return ((Boolean)this.D(x0.Z(u0.ANY))).booleanValue();
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream skip(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return v1 == 0 ? this : x0.Y(this, v, -1L);
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream sorted() {
        return new H2(this, c3.q | c3.o, 0);  // 初始化器: Lj$/util/stream/a0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.IntStream
    public final Y spliterator() {
        return b0.Z(super.spliterator());
    }

    @Override  // j$.util.stream.IntStream
    public final int sum() {
        return this.reduce(0, new r(12));
    }

    @Override  // j$.util.stream.IntStream
    public final y summaryStatistics() {
        return (y)this.collect(new p(17), new r(10), new r(11));
    }

    @Override  // j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[])x0.P(((F0)this.E(new r(6)))).d();
    }

    @Override  // j$.util.stream.IntStream
    public final boolean v() {
        return ((Boolean)this.D(x0.Z(u0.ALL))).booleanValue();
    }
}

