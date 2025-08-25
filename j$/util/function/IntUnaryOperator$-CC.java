package j$.util.function;

import j..util.Objects;
import java.util.function.IntUnaryOperator;

public final class IntUnaryOperator.-CC {
    public static IntUnaryOperator $default$andThen(IntUnaryOperator intUnaryOperator0, IntUnaryOperator intUnaryOperator1) {
        Objects.requireNonNull(intUnaryOperator1);
        return new e(intUnaryOperator0, intUnaryOperator1, 0);
    }

    public static IntUnaryOperator $default$compose(IntUnaryOperator intUnaryOperator0, IntUnaryOperator intUnaryOperator1) {
        Objects.requireNonNull(intUnaryOperator1);
        return new e(intUnaryOperator0, intUnaryOperator1, 1);
    }
}

