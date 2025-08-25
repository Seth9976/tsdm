package j$.util.stream;

import j..util.Spliterator;
import j..util.t0;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;

class M0 implements J0 {
    final Object[] a;
    int b;

    M0(long v, IntFunction intFunction0) {
        if(v >= 0x7FFFFFF7L) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.a = (Object[])intFunction0.apply(((int)v));
        this.b = 0;
    }

    M0(Object[] arr_object) {
        this.a = arr_object;
        this.b = arr_object.length;
    }

    @Override  // j$.util.stream.J0
    public final J0 b(int v) {
        throw new IndexOutOfBoundsException();
    }

    @Override  // j$.util.stream.J0
    public final long count() {
        return (long)this.b;
    }

    @Override  // j$.util.stream.J0
    public final void forEach(Consumer consumer0) {
        for(int v = 0; v < this.b; ++v) {
            consumer0.accept(this.a[v]);
        }
    }

    @Override  // j$.util.stream.J0
    public final J0 h(long v, long v1, IntFunction intFunction0) {
        return x0.w(this, v, v1, intFunction0);
    }

    @Override  // j$.util.stream.J0
    public final void i(Object[] arr_object, int v) {
        System.arraycopy(this.a, 0, arr_object, v, this.b);
    }

    @Override  // j$.util.stream.J0
    public final Object[] o(IntFunction intFunction0) {
        Object[] arr_object = this.a;
        if(arr_object.length != this.b) {
            throw new IllegalStateException();
        }
        return arr_object;
    }

    @Override  // j$.util.stream.J0
    public final int q() {
        return 0;
    }

    @Override  // j$.util.stream.J0
    public final Spliterator spliterator() {
        return t0.m(this.a, 0, this.b);
    }

    @Override
    public String toString() {
        return String.format("ArrayNode[%d][%s]", ((int)(this.a.length - this.b)), Arrays.toString(this.a));
    }
}

