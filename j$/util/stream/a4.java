package j$.util.stream;

import j..util.Spliterator;
import j..util.V;
import java.util.function.IntFunction;

final class a4 extends A implements b4 {
    @Override  // j$.util.stream.b
    final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        return (J0)new d4(this, b0, spliterator0, intFunction0).invoke();
    }

    @Override  // j$.util.stream.b
    final Spliterator P(b b0, Spliterator spliterator0) {
        return c3.ORDERED.t(b0.K()) ? this.O(b0, spliterator0, new b2(11)).spliterator() : new f4(((V)b0.X(spliterator0)), 0);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        return new Z3(this, o20, false);
    }

    @Override  // j$.util.stream.b4
    public final c4 k(B0 b00, boolean z) {
        return new Z3(this, b00, z);
    }
}

