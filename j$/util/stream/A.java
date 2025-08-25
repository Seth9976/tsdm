package j$.util.stream;

import j..util.Spliterator;
import j..util.function.Consumer.-CC;
import j..util.function.Function.-CC;
import j..util.h;
import java.util.ArrayList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;

public final class a implements BooleanSupplier, Consumer, DoubleFunction, Function, LongFunction, Supplier {
    public final int a;
    public Object b;

    public a(int v) {
        this.a = v;
        super();
    }

    public a(int v, Object object0) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override
    public void accept(Object object0) {
        if(this.a != 1) {
            ((ArrayList)this.b).add(object0);
            return;
        }
        ((o2)this.b).accept(object0);
    }

    @Override
    public Consumer andThen(Consumer consumer0) {
        return Consumer.-CC.$default$andThen(this, consumer0);
    }

    @Override
    public Function andThen(Function function0) {
        return Function.-CC.$default$andThen(this, function0);
    }

    @Override
    public Object apply(double f) {
        Object object0 = ((DoubleFunction)this.b).apply(f);
        if(object0 == null) {
            return null;
        }
        if(object0 instanceof E) {
            return D.k(((E)object0));
        }
        if(object0 instanceof DoubleStream) {
            return C.k(((DoubleStream)object0));
        }
        h.a("java.util.stream.DoubleStream", object0.getClass());
        throw null;
    }

    @Override
    public Object apply(long v) {
        Object object0 = ((LongFunction)this.b).apply(v);
        if(object0 == null) {
            return null;
        }
        if(object0 instanceof m0) {
            return l0.k(((m0)object0));
        }
        if(object0 instanceof LongStream) {
            return k0.k(((LongStream)object0));
        }
        h.a("java.util.stream.LongStream", object0.getClass());
        throw null;
    }

    @Override
    public Object apply(Object object0) {
        Object object1 = ((Function)this.b).apply(object0);
        if(object1 == null) {
            return null;
        }
        if(object1 instanceof Stream) {
            return Stream.Wrapper.convert(((Stream)object1));
        }
        if(object1 instanceof java.util.stream.Stream) {
            return Z2.k(((java.util.stream.Stream)object1));
        }
        if(object1 instanceof IntStream) {
            return IntStream.Wrapper.convert(((IntStream)object1));
        }
        if(object1 instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert(((java.util.stream.IntStream)object1));
        }
        if(object1 instanceof E) {
            return D.k(((E)object1));
        }
        if(object1 instanceof DoubleStream) {
            return C.k(((DoubleStream)object1));
        }
        if(object1 instanceof m0) {
            return l0.k(((m0)object1));
        }
        if(object1 instanceof LongStream) {
            return k0.k(((LongStream)object1));
        }
        h.a("java.util.stream.*Stream", object1.getClass());
        throw null;
    }

    @Override
    public Function compose(Function function0) {
        return Function.-CC.$default$compose(this, function0);
    }

    @Override
    public Object get() {
        return this.a == 0 ? ((b)this.b).M() : ((Spliterator)this.b);
    }

    @Override
    public boolean getAsBoolean() {
        switch(this.a) {
            case 2: {
                return ((n3)this.b).d.tryAdvance(((n3)this.b).e);
            }
            case 3: {
                return ((p3)this.b).d.tryAdvance(((p3)this.b).e);
            }
            case 4: {
                return ((r3)this.b).d.tryAdvance(((r3)this.b).e);
            }
            default: {
                return ((G3)this.b).d.tryAdvance(((G3)this.b).e);
            }
        }
    }
}

