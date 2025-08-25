package j$.util.stream;

import j..util.function.Consumer.-CC;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public final class b2 implements Consumer, IntFunction {
    public final int a;

    public b2(int v) {
        this.a = v;
        super();
    }

    @Override
    public void accept(Object object0) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0(Object object0) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1(Object object0) {
    }

    @Override
    public Consumer andThen(Consumer consumer0) {
        return Consumer.-CC.$default$andThen(this, consumer0);
    }

    @Override
    public Object apply(int v) {
        switch(this.a) {
            case 0: {
                return new Object[v];
            }
            case 1: {
                return new Integer[v];
            }
            case 2: {
                return new Long[v];
            }
            case 3: {
                return new Double[v];
            }
            case 6: {
                return new Integer[v];
            }
            case 7: {
                return new Integer[v];
            }
            case 8: {
                return new Long[v];
            }
            case 9: {
                return new Long[v];
            }
            case 10: {
                return new Double[v];
            }
            default: {
                return new Double[v];
            }
        }
    }
}

