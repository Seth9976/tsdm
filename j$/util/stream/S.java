package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;

final class s extends h2 {
    public final int b;
    final b c;

    public s(b b0, o2 o20, int v) {
        this.b = v;
        this.c = b0;
        super(o20);
    }

    @Override  // j$.util.stream.l2
    public final void accept(double f) {
        switch(this.b) {
            case 0: {
                Object object0 = ((DoubleFunction)((t)this.c).n).apply(f);
                this.a.accept(object0);
                return;
            }
            case 1: {
                ((u)this.c).getClass();
                throw new NullPointerException();
            }
            case 2: {
                ((v)this.c).getClass();
                throw new NullPointerException();
            }
            case 3: {
                ((w)this.c).getClass();
                throw new NullPointerException();
            }
            case 4: {
                ((u)this.c).getClass();
                throw new NullPointerException();
            }
            default: {
                ((DoubleConsumer)((y)this.c).n).accept(f);
                this.a.accept(f);
            }
        }
    }

    @Override  // j$.util.stream.h2
    public void l(long v) {
        if(this.b != 4) {
            super.l(v);
            return;
        }
        this.a.l(-1L);
    }
}

