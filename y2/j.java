package y2;

import C2.B;
import C2.x;
import N1.c;
import N1.e;
import g2.A;
import g2.Q;
import java.util.ArrayList;
import z1.i;

public final class j implements l, m {
    public static final j b;
    public static final j c;
    public static final j d;

    static {
        j.b = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.c = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.d = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // y2.m
    public x a(Q q0, String s, B b0, B b1) {
        i.e(q0, "proto");
        i.e(s, "flexibleId");
        i.e(b0, "lowerBound");
        i.e(b1, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override  // y2.l
    public void b(e e0, ArrayList arrayList0) {
        if(e0 != null) {
            return;
        }
        j.d(0);
        throw null;
    }

    @Override  // y2.l
    public void c(c c0) {
        if(c0 != null) {
            return;
        }
        j.d(2);
        throw null;
    }

    public static void d(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "unresolvedSuperClasses" : "descriptor";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
        arr_object[2] = v == 2 ? "reportCannotInferVisibility" : "reportIncompleteHierarchy";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public static int e(A a0) {
        switch((a0 == null ? -1 : w.a[a0.ordinal()])) {
            case 2: {
                return 3;
            }
            case 3: {
                return 4;
            }
            case 4: {
                return 2;
            }
            default: {
                return 1;
            }
        }
    }
}

