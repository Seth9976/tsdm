package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.A;
import j..util.x;
import j..util.y;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;

public final class p implements BiConsumer, BinaryOperator, DoubleBinaryOperator, DoubleFunction, IntFunction, LongFunction, ObjDoubleConsumer, Supplier, ToDoubleFunction {
    public final int a;

    public p(int v) {
        this.a = v;
        super();
    }

    @Override
    public void accept(Object object0, double f) {
        switch(this.a) {
            case 1: {
                ++((double[])object0)[2];
                k.a(((double[])object0), f);
                ((double[])object0)[3] += f;
                return;
            }
            case 3: {
                k.a(((double[])object0), f);
                ((double[])object0)[2] += f;
                return;
            }
            default: {
                ((x)object0).accept(f);
            }
        }
    }

    @Override
    public void accept(Object object0, Object object1) {
        switch(this.a) {
            case 0: {
                k.a(((double[])object0), ((double[])object1)[0]);
                k.a(((double[])object0), ((double[])object1)[1]);
                ((double[])object0)[2] += ((double[])object1)[2];
                return;
            }
            case 2: {
                k.a(((double[])object0), ((double[])object1)[0]);
                k.a(((double[])object0), ((double[])object1)[1]);
                ((double[])object0)[2] += ((double[])object1)[2];
                ((double[])object0)[3] += ((double[])object1)[3];
                return;
            }
            case 20: {
                ((LinkedHashSet)object0).add(object1);
                return;
            }
            case 21: {
                ((LinkedHashSet)object0).addAll(((LinkedHashSet)object1));
                return;
            }
            default: {
                ((x)object0).b(((x)object1));
            }
        }
    }

    @Override
    public BiConsumer andThen(BiConsumer biConsumer0) {
        switch(this.a) {
            case 0: {
                return a.a(this, biConsumer0);
            }
            case 2: {
                return a.a(this, biConsumer0);
            }
            case 20: {
                return a.a(this, biConsumer0);
            }
            case 21: {
                return a.a(this, biConsumer0);
            }
            default: {
                return a.a(this, biConsumer0);
            }
        }
    }

    @Override
    public BiFunction andThen(Function function0) {
        switch(this.a) {
            case 9: {
                return a.b(this, function0);
            }
            case 11: {
                return a.b(this, function0);
            }
            case 13: {
                return a.b(this, function0);
            }
            default: {
                return a.b(this, function0);
            }
        }
    }

    @Override
    public Object apply(double f) {
        return f;
    }

    @Override
    public Object apply(int v) {
        return this.a != 15 ? new Double[v] : new Object[v];
    }

    @Override
    public Object apply(long v) {
        switch(this.a) {
            case 8: {
                return x0.J(v);
            }
            case 10: {
                return x0.S(v);
            }
            default: {
                return x0.U(v);
            }
        }
    }

    @Override
    public Object apply(Object object0, Object object1) {
        switch(this.a) {
            case 9: {
                return new R0(((D0)object0), ((D0)object1));  // 初始化器: Lj$/util/stream/L0;-><init>(Lj$/util/stream/J0;Lj$/util/stream/J0;)V
            }
            case 11: {
                return new S0(((F0)object0), ((F0)object1));  // 初始化器: Lj$/util/stream/L0;-><init>(Lj$/util/stream/J0;Lj$/util/stream/J0;)V
            }
            case 13: {
                return new T0(((H0)object0), ((H0)object1));  // 初始化器: Lj$/util/stream/L0;-><init>(Lj$/util/stream/J0;Lj$/util/stream/J0;)V
            }
            default: {
                return new V0(((J0)object0), ((J0)object1));  // 初始化器: Lj$/util/stream/L0;-><init>(Lj$/util/stream/J0;Lj$/util/stream/J0;)V
            }
        }
    }

    @Override
    public double applyAsDouble(double f, double f1) {
        return this.a == 22 ? Math.min(f, f1) : Math.max(f, f1);
    }

    @Override
    public double applyAsDouble(Object object0) {
        return (double)(((Double)object0));
    }

    @Override
    public Object get() {
        switch(this.a) {
            case 4: {
                return new G();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 5: {
                return new H();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 6: {
                return new I();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 7: {
                return new J();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            case 16: {
                return new x();
            }
            case 17: {
                return new y();
            }
            case 18: {
                return new A();
            }
            case 19: {
                return new LinkedHashSet();
            }
            default: {
                return new double[4];
            }
        }
    }
}

