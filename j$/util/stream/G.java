package j$.util.stream;

import j..util.Spliterator.Wrapper;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.BaseStream;

public final class g implements BaseStream {
    public final h a;

    private g(h h0) {
        this.a = h0;
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final boolean equals(Object object0) {
        h h0 = this.a;
        if(object0 instanceof g) {
            object0 = ((g)object0).a;
        }
        return h0.equals(object0);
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

    public static BaseStream k(h h0) {
        if(h0 == null) {
            return null;
        }
        if(h0 instanceof f) {
            return ((f)h0).a;
        }
        if(h0 instanceof E) {
            return D.k(((E)h0));
        }
        if(h0 instanceof IntStream) {
            return IntStream.Wrapper.convert(((IntStream)h0));
        }
        if(h0 instanceof m0) {
            return l0.k(((m0)h0));
        }
        return h0 instanceof Stream ? Stream.Wrapper.convert(((Stream)h0)) : new g(h0);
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
    public final BaseStream sequential() {
        return g.k(this.a.sequential());
    }

    @Override
    public final Spliterator spliterator() {
        return Spliterator.Wrapper.convert(this.a.spliterator());
    }

    @Override
    public final BaseStream unordered() {
        return g.k(this.a.unordered());
    }
}

