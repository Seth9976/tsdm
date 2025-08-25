package j$.util.stream;

import j..com.android.tools.r8.a;
import j..util.A;
import j..util.B;
import j..util.C;
import j..util.D;
import j..util.Optional;
import j..util.function.Consumer.-CC;
import j..util.function.Predicate.-CC;
import j..util.y;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

public final class r implements BiConsumer, Consumer, IntBinaryOperator, IntFunction, LongBinaryOperator, LongFunction, ObjIntConsumer, ObjLongConsumer, Predicate, Supplier, ToIntFunction, ToLongFunction {
    public final int a;

    public r(int v) {
        this.a = v;
        super();
    }

    @Override
    public void accept(Object object0) {
    }

    @Override
    public void accept(Object object0, int v) {
        if(this.a != 10) {
            ++((long[])object0)[0];
            ((long[])object0)[1] += (long)v;
            return;
        }
        ((y)object0).accept(v);
    }

    @Override
    public void accept(Object object0, long v) {
        if(this.a != 17) {
            ++((long[])object0)[0];
            ((long[])object0)[1] += v;
            return;
        }
        ((A)object0).accept(v);
    }

    @Override
    public void accept(Object object0, Object object1) {
        switch(this.a) {
            case 11: {
                ((y)object0).b(((y)object1));
                return;
            }
            case 16: {
                ((long[])object0)[0] += ((long[])object1)[0];
                ((long[])object0)[1] += ((long[])object1)[1];
                return;
            }
            case 20: {
                ((A)object0).b(((A)object1));
                return;
            }
            default: {
                ((long[])object0)[0] += ((long[])object1)[0];
                ((long[])object0)[1] += ((long[])object1)[1];
            }
        }
    }

    @Override
    public Predicate and(Predicate predicate0) {
        switch(this.a) {
            case 1: {
                return Predicate.-CC.$default$and(this, predicate0);
            }
            case 2: {
                return Predicate.-CC.$default$and(this, predicate0);
            }
            case 3: {
                return Predicate.-CC.$default$and(this, predicate0);
            }
            default: {
                return Predicate.-CC.$default$and(this, predicate0);
            }
        }
    }

    @Override
    public BiConsumer andThen(BiConsumer biConsumer0) {
        switch(this.a) {
            case 11: {
                return a.a(this, biConsumer0);
            }
            case 16: {
                return a.a(this, biConsumer0);
            }
            case 20: {
                return a.a(this, biConsumer0);
            }
            default: {
                return a.a(this, biConsumer0);
            }
        }
    }

    @Override
    public Consumer andThen(Consumer consumer0) {
        return Consumer.-CC.$default$andThen(this, consumer0);
    }

    @Override
    public Object apply(int v) {
        switch(this.a) {
            case 5: {
                return new Object[v];
            }
            case 6: {
                return new Integer[v];
            }
            case 8: {
                return v;
            }
            case 21: {
                return new Long[v];
            }
            default: {
                return new Object[v];
            }
        }
    }

    @Override
    public Object apply(long v) {
        return v;
    }

    @Override
    public int applyAsInt(int v, int v1) {
        switch(this.a) {
            case 9: {
                return Math.min(v, v1);
            }
            case 12: {
                return v + v1;
            }
            default: {
                return Math.max(v, v1);
            }
        }
    }

    @Override
    public int applyAsInt(Object object0) {
        return (int)(((Integer)object0));
    }

    @Override
    public long applyAsLong(long v, long v1) {
        switch(this.a) {
            case 18: {
                return Math.min(v, v1);
            }
            case 26: {
                return Math.max(v, v1);
            }
            default: {
                return v + v1;
            }
        }
    }

    @Override
    public long applyAsLong(Object object0) {
        return (long)(((Long)object0));
    }

    @Override
    public Object get() {
        switch(this.a) {
            case 0: {
                return new double[3];
            }
            case 14: {
                return new long[2];
            }
            default: {
                return new long[2];
            }
        }
    }

    @Override
    public Predicate negate() {
        switch(this.a) {
            case 1: {
                return Predicate.-CC.$default$negate(this);
            }
            case 2: {
                return Predicate.-CC.$default$negate(this);
            }
            case 3: {
                return Predicate.-CC.$default$negate(this);
            }
            default: {
                return Predicate.-CC.$default$negate(this);
            }
        }
    }

    @Override
    public Predicate or(Predicate predicate0) {
        switch(this.a) {
            case 1: {
                return Predicate.-CC.$default$or(this, predicate0);
            }
            case 2: {
                return Predicate.-CC.$default$or(this, predicate0);
            }
            case 3: {
                return Predicate.-CC.$default$or(this, predicate0);
            }
            default: {
                return Predicate.-CC.$default$or(this, predicate0);
            }
        }
    }

    @Override
    public boolean test(Object object0) {
        switch(this.a) {
            case 1: {
                return ((B)object0).c();
            }
            case 2: {
                return ((C)object0).c();
            }
            case 3: {
                return ((D)object0).c();
            }
            default: {
                return ((Optional)object0).isPresent();
            }
        }
    }
}

