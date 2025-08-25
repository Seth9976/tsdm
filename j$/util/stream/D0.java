package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;

final class d0 extends j2 {
    public final int b;
    final b c;

    public d0(b b0, o2 o20, int v) {
        this.b = v;
        this.c = b0;
        super(o20);
    }

    @Override  // j$.util.stream.n2
    public final void accept(long v) {
        switch(this.b) {
            case 0: {
                Object object0 = ((LongFunction)((t)this.c).n).apply(v);
                this.a.accept(object0);
                return;
            }
            case 1: {
                ((w)this.c).getClass();
                throw new NullPointerException();
            }
            case 2: {
                ((v)this.c).getClass();
                throw new NullPointerException();
            }
            case 3: {
                ((u)this.c).getClass();
                throw new NullPointerException();
            }
            case 4: {
                ((w)this.c).getClass();
                throw new NullPointerException();
            }
            default: {
                ((LongConsumer)((g0)this.c).n).accept(v);
                this.a.accept(v);
            }
        }
    }

    @Override  // j$.util.stream.j2
    public void l(long v) {
        if(this.b != 4) {
            super.l(v);
            return;
        }
        this.a.l(-1L);
    }
}

