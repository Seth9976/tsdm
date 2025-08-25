package j$.util;

import j..util.function.Consumer.-CC;
import java.util.Map.Entry;
import java.util.function.Consumer;

public final class p implements Consumer {
    public final Consumer a;

    public p(Consumer consumer0) {
        this.a = consumer0;
    }

    @Override
    public final void accept(Object object0) {
        q q0 = new q(((Map.Entry)object0));
        this.a.accept(q0);
    }

    @Override
    public final Consumer andThen(Consumer consumer0) {
        return Consumer.-CC.$default$andThen(this, consumer0);
    }
}

