package j$.util.stream;

import j..util.A;
import j..util.B;
import j..util.D;
import j..util.Objects;
import j..util.P;
import j..util.Spliterator;
import j..util.b0;
import j..util.t0;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

abstract class j0 extends b implements m0 {
    @Override  // j$.util.stream.b
    final J0 F(b b0, Spliterator spliterator0, boolean z, IntFunction intFunction0) {
        return x0.H(b0, spliterator0, z);
    }

    @Override  // j$.util.stream.b
    final boolean H(Spliterator spliterator0, o2 o20) {
        boolean z;
        LongConsumer longConsumer0;
        b0 b00 = j0.Z(spliterator0);
        if(o20 instanceof LongConsumer) {
            longConsumer0 = (LongConsumer)o20;
            goto label_7;
        }
        if(!L3.a) {
            Objects.requireNonNull(o20);
            longConsumer0 = new c0(o20);
            do {
            label_7:
                z = o20.n();
            }
            while(!z && b00.tryAdvance(longConsumer0));
            return z;
        }
        L3.a(b.class, "using LongStream.adapt(Sink<Long> s)");
        throw null;
    }

    @Override  // j$.util.stream.b
    final d3 I() {
        return d3.LONG_VALUE;
    }

    @Override  // j$.util.stream.b
    final B0 N(long v, IntFunction intFunction0) {
        return x0.U(v);
    }

    @Override  // j$.util.stream.b
    final Spliterator U(b b0, Supplier supplier0, boolean z) {
        return new r3(b0, supplier0, z);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Ljava/util/function/Supplier;Z)V
    }

    private static b0 Z(Spliterator spliterator0) {
        if(spliterator0 instanceof b0) {
            return (b0)spliterator0;
        }
        if(!L3.a) {
            throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
        }
        L3.a(b.class, "using LongStream.adapt(Spliterator<Long> s)");
        throw null;
    }

    @Override  // j$.util.stream.m0
    public final m0 a() {
        Objects.requireNonNull(null);
        return new U3(this, k4.a, 0);  // 初始化器: Lj$/util/stream/i0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.m0
    public final E asDoubleStream() {
        return new u(this, c3.n, 5);
    }

    @Override  // j$.util.stream.m0
    public final B average() {
        long[] arr_v = (long[])this.collect(new r(23), new r(24), new r(25));
        long v = arr_v[0];
        return v <= 0L ? B.a() : B.d(((double)arr_v[1]) / ((double)v));
    }

    @Override  // j$.util.stream.m0
    public final m0 b() {
        Objects.requireNonNull(null);
        return new w(this, c3.t, 5);
    }

    @Override  // j$.util.stream.m0
    public final Stream boxed() {
        return new t(this, 0, new r(22), 2);
    }

    @Override  // j$.util.stream.m0
    public final m0 c() {
        Objects.requireNonNull(null);
        return new W3(this, k4.b, 0);  // 初始化器: Lj$/util/stream/i0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.m0
    public final Object collect(Supplier supplier0, ObjLongConsumer objLongConsumer0, BiConsumer biConsumer0) {
        Objects.requireNonNull(biConsumer0);
        q q0 = new q(biConsumer0, 2);
        Objects.requireNonNull(supplier0);
        Objects.requireNonNull(objLongConsumer0);
        Objects.requireNonNull(q0);
        return this.D(new D1(d3.LONG_VALUE, q0, objLongConsumer0, supplier0, 0));
    }

    @Override  // j$.util.stream.m0
    public final long count() {
        return (long)(((Long)this.D(new F1(0))));
    }

    @Override  // j$.util.stream.m0
    public final m0 d(a a0) {
        Objects.requireNonNull(a0);
        return new g0(this, c3.p | c3.n | c3.t, a0, 0);
    }

    @Override  // j$.util.stream.m0
    public final m0 distinct() {
        return ((g2)this.boxed()).distinct().mapToLong(new r(19));
    }

    @Override  // j$.util.stream.m0
    public final m0 e() {
        Objects.requireNonNull(null);
        return new w(this, c3.p | c3.n, 3);
    }

    @Override  // j$.util.stream.m0
    public final D findAny() {
        return (D)this.D(I.d);
    }

    @Override  // j$.util.stream.m0
    public final D findFirst() {
        return (D)this.D(I.c);
    }

    @Override  // j$.util.stream.m0
    public void forEach(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
        this.D(new O(longConsumer0, false));
    }

    @Override  // j$.util.stream.m0
    public void forEachOrdered(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
        this.D(new O(longConsumer0, true));
    }

    @Override  // j$.util.stream.m0
    public final P iterator() {
        return t0.h(this.spliterator());
    }

    @Override  // j$.util.stream.h
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // j$.util.stream.m0
    public final E l() {
        Objects.requireNonNull(null);
        return new u(this, c3.p | c3.n, 6);
    }

    @Override  // j$.util.stream.m0
    public final m0 limit(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return x0.a0(this, 0L, v);
    }

    @Override  // j$.util.stream.m0
    public final Stream mapToObj(LongFunction longFunction0) {
        Objects.requireNonNull(longFunction0);
        return new t(this, c3.p | c3.n, longFunction0, 2);
    }

    @Override  // j$.util.stream.m0
    public final D max() {
        return this.reduce(new r(26));
    }

    @Override  // j$.util.stream.m0
    public final D min() {
        return this.reduce(new r(18));
    }

    @Override  // j$.util.stream.m0
    public final boolean n() {
        return ((Boolean)this.D(x0.b0(u0.NONE))).booleanValue();
    }

    @Override  // j$.util.stream.m0
    public final m0 peek(LongConsumer longConsumer0) {
        Objects.requireNonNull(longConsumer0);
        return new g0(this, longConsumer0);
    }

    @Override  // j$.util.stream.m0
    public final boolean r() {
        return ((Boolean)this.D(x0.b0(u0.ALL))).booleanValue();
    }

    @Override  // j$.util.stream.m0
    public final long reduce(long v, LongBinaryOperator longBinaryOperator0) {
        Objects.requireNonNull(longBinaryOperator0);
        return (long)(((Long)this.D(new z1(d3.LONG_VALUE, longBinaryOperator0, v))));
    }

    @Override  // j$.util.stream.m0
    public final D reduce(LongBinaryOperator longBinaryOperator0) {
        Objects.requireNonNull(longBinaryOperator0);
        return (D)this.D(new B1(d3.LONG_VALUE, longBinaryOperator0, 0));
    }

    @Override  // j$.util.stream.m0
    public final m0 skip(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return v1 == 0 ? this : x0.a0(this, v, -1L);
    }

    @Override  // j$.util.stream.m0
    public final m0 sorted() {
        return new I2(this, c3.q | c3.o, 0);  // 初始化器: Lj$/util/stream/i0;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.m0
    public final b0 spliterator() {
        return j0.Z(super.spliterator());
    }

    @Override  // j$.util.stream.m0
    public final long sum() {
        return this.reduce(0L, new r(27));
    }

    @Override  // j$.util.stream.m0
    public final A summaryStatistics() {
        return (A)this.collect(new p(18), new r(17), new r(20));
    }

    @Override  // j$.util.stream.m0
    public final long[] toArray() {
        return (long[])x0.Q(((H0)this.E(new r(21)))).d();
    }

    @Override  // j$.util.stream.m0
    public final boolean w() {
        return ((Boolean)this.D(x0.b0(u0.ANY))).booleanValue();
    }

    @Override  // j$.util.stream.m0
    public final IntStream x() {
        Objects.requireNonNull(null);
        return new v(this, c3.p | c3.n, 3);
    }
}

