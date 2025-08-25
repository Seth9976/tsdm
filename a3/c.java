package a3;

import j..util.function.IntUnaryOperator.-CC;
import java.util.function.IntUnaryOperator;

public final class c implements IntUnaryOperator {
    public final d a;

    public c(d d0) {
        this.a = d0;
    }

    @Override
    public final IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator0) {
        return IntUnaryOperator.-CC.$default$andThen(this, intUnaryOperator0);
    }

    @Override
    public final int applyAsInt(int v) {
        this.a.getClass();
        return v;
    }

    @Override
    public final IntUnaryOperator compose(IntUnaryOperator intUnaryOperator0) {
        return IntUnaryOperator.-CC.$default$compose(this, intUnaryOperator0);
    }
}

