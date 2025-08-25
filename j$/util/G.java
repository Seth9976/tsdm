package j$.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

enum g implements f, Comparator {
    INSTANCE;

    @Override
    public final int compare(Object object0, Object object1) {
        return ((Comparable)object0).compareTo(((Comparable)object1));
    }

    @Override
    public final Comparator reversed() {
        return Collections.reverseOrder();
    }

    @Override
    public final Comparator thenComparing(Comparator comparator0) {
        Objects.requireNonNull(comparator0);
        return new d(this, comparator0, 0);
    }

    @Override
    public final Comparator thenComparing(Function function0) {
        Objects.requireNonNull(function0);
        return e.s(this, new c(2, function0));
    }

    @Override
    public final Comparator thenComparing(Function function0, Comparator comparator0) {
        Objects.requireNonNull(function0);
        Objects.requireNonNull(comparator0);
        return e.s(this, new d(comparator0, function0, 1));
    }

    @Override
    public final Comparator thenComparingDouble(ToDoubleFunction toDoubleFunction0) {
        Objects.requireNonNull(toDoubleFunction0);
        return e.s(this, new c(1, toDoubleFunction0));
    }

    @Override
    public final Comparator thenComparingInt(ToIntFunction toIntFunction0) {
        Objects.requireNonNull(toIntFunction0);
        return e.s(this, new c(0, toIntFunction0));
    }

    @Override
    public final Comparator thenComparingLong(ToLongFunction toLongFunction0) {
        Objects.requireNonNull(toLongFunction0);
        return e.s(this, new c(3, toLongFunction0));
    }
}

