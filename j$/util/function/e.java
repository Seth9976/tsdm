package j$.util.function;

import java.util.function.IntUnaryOperator;

public final class e implements IntUnaryOperator {
    public final int a;
    public final IntUnaryOperator b;
    public final IntUnaryOperator c;

    public e(IntUnaryOperator intUnaryOperator0, IntUnaryOperator intUnaryOperator1, int v) {
        this.a = v;
        this.b = intUnaryOperator0;
        this.c = intUnaryOperator1;
        super();
    }

    @Override
    public final IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator0) {
        return IntUnaryOperator.-CC.$default$andThen(this, intUnaryOperator0);
    }

    @Override
    public final int applyAsInt(int v) {
        if(this.a != 0) {
            int v1 = this.c.applyAsInt(v);
            return this.b.applyAsInt(v1);
        }
        int v2 = this.b.applyAsInt(v);
        return this.c.applyAsInt(v2);
    }

    @Override
    public final IntUnaryOperator compose(IntUnaryOperator intUnaryOperator0) {
        return IntUnaryOperator.-CC.$default$compose(this, intUnaryOperator0);
    }
}

