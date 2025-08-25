package j$.util.stream;

import j..util.H;
import j..util.Objects;
import j..util.Spliterator;
import j..util.V;
import j..util.t0;
import j..util.x;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

abstract class B extends b implements E {
    @Override  // j$.util.stream.b
    final J0 F(b b0, Spliterator spliterator0, boolean z, IntFunction intFunction0) {
        return x0.F(b0, spliterator0, z);
    }

    @Override  // j$.util.stream.b
    final boolean H(Spliterator spliterator0, o2 o20) {
        boolean z;
        DoubleConsumer doubleConsumer0;
        V v0 = B.Z(spliterator0);
        if(o20 instanceof DoubleConsumer) {
            doubleConsumer0 = (DoubleConsumer)o20;
            goto label_7;
        }
        if(!L3.a) {
            Objects.requireNonNull(o20);
            doubleConsumer0 = new o(o20);
            do {
            label_7:
                z = o20.n();
            }
            while(!z && v0.tryAdvance(doubleConsumer0));
            return z;
        }
        L3.a(b.class, "using DoubleStream.adapt(Sink<Double> s)");
        throw null;
    }

    @Override  // j$.util.stream.b
    final d3 I() {
        return d3.DOUBLE_VALUE;
    }

    @Override  // j$.util.stream.b
    final B0 N(long v, IntFunction intFunction0) {
        return x0.J(v);
    }

    @Override  // j$.util.stream.b
    final Spliterator U(b b0, Supplier supplier0, boolean z) {
        return new n3(b0, supplier0, z);  // 初始化器: Lj$/util/stream/e3;-><init>(Lj$/util/stream/b;Ljava/util/function/Supplier;Z)V
    }

    private static V Z(Spliterator spliterator0) {
        if(spliterator0 instanceof V) {
            return (V)spliterator0;
        }
        if(!L3.a) {
            throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
        }
        L3.a(b.class, "using DoubleStream.adapt(Spliterator<Double> s)");
        throw null;
    }

    @Override  // j$.util.stream.E
    public final E a() {
        Objects.requireNonNull(null);
        return new Y3(this, k4.a, 0);  // 初始化器: Lj$/util/stream/A;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.E
    public final j..util.B average() {
        double[] arr_f = (double[])this.collect(new p(23), new p(1), new p(2));
        if(arr_f[2] > 0.0) {
            double f = arr_f[0] + arr_f[1];
            double f1 = arr_f[arr_f.length - 1];
            if(Double.isNaN(f) && Double.isInfinite(f1)) {
                f = f1;
            }
            return j..util.B.d(f / arr_f[2]);
        }
        return j..util.B.a();
    }

    @Override  // j$.util.stream.E
    public final E b() {
        Objects.requireNonNull(null);
        return new u(this, c3.t, 2);
    }

    @Override  // j$.util.stream.E
    public final Stream boxed() {
        return new t(this, 0, new p(26), 0);
    }

    @Override  // j$.util.stream.E
    public final E c() {
        Objects.requireNonNull(null);
        return new a4(this, k4.b, 0);  // 初始化器: Lj$/util/stream/A;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.E
    public final Object collect(Supplier supplier0, ObjDoubleConsumer objDoubleConsumer0, BiConsumer biConsumer0) {
        Objects.requireNonNull(biConsumer0);
        q q0 = new q(biConsumer0, 0);
        Objects.requireNonNull(supplier0);
        Objects.requireNonNull(objDoubleConsumer0);
        Objects.requireNonNull(q0);
        return this.D(new D1(d3.DOUBLE_VALUE, q0, objDoubleConsumer0, supplier0, 1));
    }

    @Override  // j$.util.stream.E
    public final long count() {
        return (long)(((Long)this.D(new F1(1))));
    }

    @Override  // j$.util.stream.E
    public final E d(a a0) {
        Objects.requireNonNull(a0);
        return new y(this, c3.p | c3.n | c3.t, a0, 0);
    }

    @Override  // j$.util.stream.E
    public final E distinct() {
        return ((g2)this.boxed()).distinct().mapToDouble(new p(27));
    }

    @Override  // j$.util.stream.E
    public final E e() {
        Objects.requireNonNull(null);
        return new u(this, c3.p | c3.n, 0);
    }

    @Override  // j$.util.stream.E
    public final j..util.B findAny() {
        return (j..util.B)this.D(G.d);
    }

    @Override  // j$.util.stream.E
    public final j..util.B findFirst() {
        return (j..util.B)this.D(G.c);
    }

    @Override  // j$.util.stream.E
    public void forEach(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
        this.D(new M(doubleConsumer0, false));
    }

    @Override  // j$.util.stream.E
    public void forEachOrdered(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
        this.D(new M(doubleConsumer0, true));
    }

    @Override  // j$.util.stream.E
    public final boolean i() {
        return ((Boolean)this.D(x0.X(u0.ALL))).booleanValue();
    }

    @Override  // j$.util.stream.E
    public final H iterator() {
        return t0.f(this.spliterator());
    }

    @Override  // j$.util.stream.h
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // j$.util.stream.E
    public final m0 j() {
        Objects.requireNonNull(null);
        return new w(this, c3.p | c3.n, 0);
    }

    @Override  // j$.util.stream.E
    public final E limit(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return x0.W(this, 0L, v);
    }

    @Override  // j$.util.stream.E
    public final Stream mapToObj(DoubleFunction doubleFunction0) {
        Objects.requireNonNull(doubleFunction0);
        return new t(this, c3.p | c3.n, doubleFunction0, 0);
    }

    @Override  // j$.util.stream.E
    public final j..util.B max() {
        return this.reduce(new p(29));
    }

    @Override  // j$.util.stream.E
    public final j..util.B min() {
        return this.reduce(new p(22));
    }

    @Override  // j$.util.stream.E
    public final boolean p() {
        return ((Boolean)this.D(x0.X(u0.ANY))).booleanValue();
    }

    @Override  // j$.util.stream.E
    public final E peek(DoubleConsumer doubleConsumer0) {
        Objects.requireNonNull(doubleConsumer0);
        return new y(this, doubleConsumer0);
    }

    @Override  // j$.util.stream.E
    public final double reduce(double f, DoubleBinaryOperator doubleBinaryOperator0) {
        Objects.requireNonNull(doubleBinaryOperator0);
        return (double)(((Double)this.D(new H1(d3.DOUBLE_VALUE, doubleBinaryOperator0, f))));
    }

    @Override  // j$.util.stream.E
    public final j..util.B reduce(DoubleBinaryOperator doubleBinaryOperator0) {
        Objects.requireNonNull(doubleBinaryOperator0);
        return (j..util.B)this.D(new B1(d3.DOUBLE_VALUE, doubleBinaryOperator0, 1));
    }

    @Override  // j$.util.stream.E
    public final E skip(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException(Long.toString(v));
        }
        return v1 == 0 ? this : x0.W(this, v, -1L);
    }

    @Override  // j$.util.stream.E
    public final E sorted() {
        return new G2(this, c3.q | c3.o, 0);  // 初始化器: Lj$/util/stream/A;-><init>(Lj$/util/stream/b;II)V
    }

    @Override  // j$.util.stream.E
    public final V spliterator() {
        return B.Z(super.spliterator());
    }

    @Override  // j$.util.stream.E
    public final double sum() {
        double[] arr_f = (double[])this.collect(new r(0), new p(3), new p(0));
        double f = arr_f[0] + arr_f[1];
        double f1 = arr_f[arr_f.length - 1];
        return !Double.isNaN(f) || !Double.isInfinite(f1) ? f : f1;
    }

    @Override  // j$.util.stream.E
    public final x summaryStatistics() {
        return (x)this.collect(new p(16), new p(24), new p(25));
    }

    @Override  // j$.util.stream.E
    public final double[] toArray() {
        return (double[])x0.O(((D0)this.E(new p(28)))).d();
    }

    @Override  // j$.util.stream.E
    public final IntStream u() {
        Objects.requireNonNull(null);
        return new v(this, c3.p | c3.n, 0);
    }

    @Override  // j$.util.stream.E
    public final boolean y() {
        return ((Boolean)this.D(x0.X(u0.NONE))).booleanValue();
    }
}

