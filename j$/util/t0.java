package j$.util;

import java.util.Iterator;

public abstract class t0 {
    private static final Spliterator a;
    private static final Y b;
    private static final b0 c;
    private static final V d;

    static {
        t0.a = new p0();  // 初始化器: Ljava/lang/Object;-><init>()V
        t0.b = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
        t0.c = new o0();  // 初始化器: Ljava/lang/Object;-><init>()V
        t0.d = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private static void a(int v, int v1, int v2) {
        if(v1 > v2) {
            throw new ArrayIndexOutOfBoundsException("origin(" + v1 + ") > fence(" + v2 + ")");
        }
        if(v1 < 0) {
            throw new ArrayIndexOutOfBoundsException(v1);
        }
        if(v2 > v) {
            throw new ArrayIndexOutOfBoundsException(v2);
        }
    }

    public static V b() {
        return t0.d;
    }

    public static Y c() {
        return t0.b;
    }

    public static b0 d() {
        return t0.c;
    }

    public static Spliterator e() {
        return t0.a;
    }

    public static H f(V v0) {
        Objects.requireNonNull(v0);
        return new j0(v0);
    }

    public static L g(Y y0) {
        Objects.requireNonNull(y0);
        return new h0(y0);
    }

    public static P h(b0 b00) {
        Objects.requireNonNull(b00);
        return new i0(b00);
    }

    public static Iterator i(Spliterator spliterator0) {
        Objects.requireNonNull(spliterator0);
        return new g0(spliterator0);
    }

    public static V j(double[] arr_f, int v, int v1) {
        t0.a(((double[])Objects.requireNonNull(arr_f)).length, v, v1);
        return new l0(arr_f, v, v1, 1040);
    }

    public static Y k(int[] arr_v, int v, int v1) {
        t0.a(((int[])Objects.requireNonNull(arr_v)).length, v, v1);
        return new q0(arr_v, v, v1, 1040);
    }

    public static b0 l(long[] arr_v, int v, int v1) {
        t0.a(((long[])Objects.requireNonNull(arr_v)).length, v, v1);
        return new s0(arr_v, v, v1, 1040);
    }

    public static Spliterator m(Object[] arr_object, int v, int v1) {
        t0.a(((Object[])Objects.requireNonNull(arr_object)).length, v, v1);
        return new k0(arr_object, v, v1, 1040);
    }

    public static Spliterator n(Iterator iterator0) {
        return new r0(((Iterator)Objects.requireNonNull(iterator0)));
    }
}

