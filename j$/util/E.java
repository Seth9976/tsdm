package j$.util;

import java.util.Comparator;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

public abstract class e {
    public static void a(V v0, Consumer consumer0) {
        if(consumer0 instanceof DoubleConsumer) {
            v0.forEachRemaining(((DoubleConsumer)consumer0));
            return;
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            v0.forEachRemaining(new E(consumer0));
            return;
        }
        v0.a(v0.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
        throw null;
    }

    public static void b(Y y0, Consumer consumer0) {
        if(consumer0 instanceof IntConsumer) {
            y0.forEachRemaining(((IntConsumer)consumer0));
            return;
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            y0.forEachRemaining(new I(consumer0));
            return;
        }
        v0.a(y0.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
        throw null;
    }

    public static void c(b0 b00, Consumer consumer0) {
        if(consumer0 instanceof LongConsumer) {
            b00.forEachRemaining(((LongConsumer)consumer0));
            return;
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            b00.forEachRemaining(new M(consumer0));
            return;
        }
        v0.a(b00.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
        throw null;
    }

    public int characteristics() {
        return 0x4040;
    }

    public static long d(Spliterator spliterator0) {
        return (spliterator0.characteristics() & 0x40) == 0 ? -1L : spliterator0.estimateSize();
    }

    public static boolean e(Spliterator spliterator0, int v) {
        return (spliterator0.characteristics() & v) == v;
    }

    public long estimateSize() {
        return 0L;
    }

    public static boolean f(V v0, Consumer consumer0) {
        if(consumer0 instanceof DoubleConsumer) {
            return v0.tryAdvance(((DoubleConsumer)consumer0));
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            return v0.tryAdvance(new E(consumer0));
        }
        v0.a(v0.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
        throw null;
    }

    public void forEachRemaining(Object object0) {
        Objects.requireNonNull(object0);
    }

    public static boolean g(Y y0, Consumer consumer0) {
        if(consumer0 instanceof IntConsumer) {
            return y0.tryAdvance(((IntConsumer)consumer0));
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            return y0.tryAdvance(new I(consumer0));
        }
        v0.a(y0.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
        throw null;
    }

    public static boolean h(b0 b00, Consumer consumer0) {
        if(consumer0 instanceof LongConsumer) {
            return b00.tryAdvance(((LongConsumer)consumer0));
        }
        if(!v0.a) {
            Objects.requireNonNull(consumer0);
            return b00.tryAdvance(new M(consumer0));
        }
        v0.a(b00.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
        throw null;
    }

    public static Optional i(java.util.Optional optional0) {
        if(optional0 == null) {
            return null;
        }
        return optional0.isPresent() ? Optional.b(optional0.get()) : Optional.a();
    }

    public static B j(OptionalDouble optionalDouble0) {
        if(optionalDouble0 == null) {
            return null;
        }
        return optionalDouble0.isPresent() ? B.d(optionalDouble0.getAsDouble()) : B.a();
    }

    public static C k(OptionalInt optionalInt0) {
        if(optionalInt0 == null) {
            return null;
        }
        return optionalInt0.isPresent() ? C.d(optionalInt0.getAsInt()) : C.a();
    }

    public static D l(OptionalLong optionalLong0) {
        if(optionalLong0 == null) {
            return null;
        }
        return optionalLong0.isPresent() ? D.d(optionalLong0.getAsLong()) : D.a();
    }

    public static java.util.Optional m(Optional optional0) {
        if(optional0 == null) {
            return null;
        }
        return optional0.isPresent() ? java.util.Optional.of(optional0.get()) : java.util.Optional.empty();
    }

    public static OptionalDouble n(B b0) {
        if(b0 == null) {
            return null;
        }
        return b0.c() ? OptionalDouble.of(b0.b()) : OptionalDouble.empty();
    }

    public static OptionalInt o(C c0) {
        if(c0 == null) {
            return null;
        }
        return c0.c() ? OptionalInt.of(c0.b()) : OptionalInt.empty();
    }

    public static OptionalLong p(D d0) {
        if(d0 == null) {
            return null;
        }
        return d0.c() ? OptionalLong.of(d0.b()) : OptionalLong.empty();
    }

    public static void q(Iterator iterator0, Consumer consumer0) {
        if(iterator0 instanceof z) {
            ((z)iterator0).forEachRemaining(consumer0);
            return;
        }
        Objects.requireNonNull(consumer0);
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            consumer0.accept(object0);
        }
    }

    public static Comparator r() {
        return g.INSTANCE;
    }

    public static d s(Comparator comparator0, Comparator comparator1) {
        Objects.requireNonNull(comparator1);
        return new d(((g)(((f)comparator0))), comparator1, 0);
    }

    public boolean tryAdvance(Object object0) {
        Objects.requireNonNull(object0);
        return false;
    }

    public Spliterator trySplit() {
        return null;
    }
}

