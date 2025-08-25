package j$.util.stream;

import j..util.Spliterator;
import j..util.f0;
import java.util.Iterator;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public final class f implements h {
    public final BaseStream a;

    private f(BaseStream baseStream0) {
        this.a = baseStream0;
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final boolean equals(Object object0) {
        BaseStream baseStream0 = this.a;
        if(object0 instanceof f) {
            object0 = ((f)object0).a;
        }
        return baseStream0.equals(object0);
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

    public static h k(BaseStream baseStream0) {
        if(baseStream0 == null) {
            return null;
        }
        if(baseStream0 instanceof g) {
            return ((g)baseStream0).a;
        }
        if(baseStream0 instanceof DoubleStream) {
            return C.k(((DoubleStream)baseStream0));
        }
        if(baseStream0 instanceof IntStream) {
            return IntStream.VivifiedWrapper.convert(((IntStream)baseStream0));
        }
        if(baseStream0 instanceof LongStream) {
            return k0.k(((LongStream)baseStream0));
        }
        return baseStream0 instanceof Stream ? Z2.k(((Stream)baseStream0)) : new f(baseStream0);
    }

    @Override  // j$.util.stream.h
    public final h onClose(Runnable runnable0) {
        return f.k(this.a.onClose(runnable0));
    }

    @Override  // j$.util.stream.h
    public final h parallel() {
        return f.k(this.a.parallel());
    }

    @Override  // j$.util.stream.h
    public final h sequential() {
        return f.k(this.a.sequential());
    }

    @Override  // j$.util.stream.h
    public final Spliterator spliterator() {
        return f0.a(this.a.spliterator());
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        return f.k(this.a.unordered());
    }
}

