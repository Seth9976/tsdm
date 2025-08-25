package j$.util.stream;

import java.util.HashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

final class m extends k2 {
    public final int b;
    Object c;

    public m(b b0, o2 o20, int v) {
        this.b = v;
        this.c = b0;
        super(o20);
    }

    public m(o2 o20) {
        this.b = 0;
        super(o20);
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                if(!((HashSet)this.c).contains(object0)) {
                    ((HashSet)this.c).add(object0);
                    this.a.accept(object0);
                }
                return;
            }
            case 1: {
                ((Consumer)((t)this.c).n).accept(object0);
                this.a.accept(object0);
                return;
            }
            case 2: {
                if(((Predicate)((t)this.c).n).test(object0)) {
                    this.a.accept(object0);
                }
                return;
            }
            case 3: {
                Object object1 = ((Function)((t)this.c).n).apply(object0);
                this.a.accept(object1);
                return;
            }
            case 4: {
                int v = ((ToIntFunction)((W)this.c).n).applyAsInt(object0);
                this.a.accept(v);
                return;
            }
            case 5: {
                long v1 = ((ToLongFunction)((g0)this.c).n).applyAsLong(object0);
                this.a.accept(v1);
                return;
            }
            default: {
                double f = ((ToDoubleFunction)((y)this.c).n).applyAsDouble(object0);
                this.a.accept(f);
            }
        }
    }

    @Override  // j$.util.stream.k2
    public void k() {
        if(this.b != 0) {
            super.k();
            return;
        }
        this.c = null;
        this.a.k();
    }

    @Override  // j$.util.stream.k2
    public void l(long v) {
        switch(this.b) {
            case 0: {
                this.c = new HashSet();
                this.a.l(-1L);
                return;
            }
            case 2: {
                this.a.l(-1L);
                return;
            }
            default: {
                super.l(v);
            }
        }
    }
}

