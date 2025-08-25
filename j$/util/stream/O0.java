package j$.util.stream;

import j..util.concurrent.ConcurrentHashMap;
import j..util.function.Consumer.-CC;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class o0 implements Consumer, Supplier {
    public final int a;
    public final Object b;
    public final Object c;

    public o0(int v, Object object0, Object object1) {
        this.a = v;
        this.b = object0;
        this.c = object1;
        super();
    }

    @Override
    public void accept(Object object0) {
        switch(this.a) {
            case 1: {
                ((l3)this.b).b(((Consumer)this.c), object0);
                return;
            }
            case 2: {
                if(object0 == null) {
                    ((AtomicBoolean)this.b).set(true);
                    return;
                }
                ((ConcurrentHashMap)this.c).putIfAbsent(object0, Boolean.TRUE);
                return;
            }
            default: {
                ((BiConsumer)this.b).accept(this.c, object0);
            }
        }
    }

    @Override
    public Consumer andThen(Consumer consumer0) {
        switch(this.a) {
            case 1: {
                return Consumer.-CC.$default$andThen(this, consumer0);
            }
            case 2: {
                return Consumer.-CC.$default$andThen(this, consumer0);
            }
            default: {
                return Consumer.-CC.$default$andThen(this, consumer0);
            }
        }
    }

    @Override
    public Object get() {
        return new p0(((u0)this.b), ((Predicate)this.c));
    }
}

