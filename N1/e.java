package n1;

import A1.a;
import java.util.AbstractList;
import java.util.List;

public abstract class e extends AbstractList implements a, List {
    public abstract int d();

    public abstract Object k(int arg1);

    @Override
    public final Object remove(int v) {
        return this.k(v);
    }

    @Override
    public final int size() {
        return this.d();
    }
}

