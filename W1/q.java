package W1;

import L0.a;
import l2.c;
import m1.f;
import n1.y;

public abstract class q {
    public static final c a;
    public static final c[] b;
    public static final a c;
    public static final r d;

    static {
        c c0 = new c("org.jspecify.nullness");
        c c1 = new c("org.jspecify.annotations");
        q.a = c1;
        c c2 = new c("io.reactivex.rxjava3.annotations");
        c c3 = new c("org.checkerframework.checker.nullness.compatqual");
        q.b = new c[]{new c("io.reactivex.rxjava3.annotations.Nullable"), new c("io.reactivex.rxjava3.annotations.NonNull")};
        f f0 = new f(new c("org.jetbrains.annotations"), r.d);
        f f1 = new f(new c("androidx.annotation"), r.d);
        f f2 = new f(new c("android.support.annotation"), r.d);
        f f3 = new f(new c("android.annotation"), r.d);
        f f4 = new f(new c("com.android.annotations"), r.d);
        f f5 = new f(new c("org.eclipse.jdt.annotation"), r.d);
        f f6 = new f(new c("org.checkerframework.checker.nullness.qual"), r.d);
        f f7 = new f(c3, r.d);
        f f8 = new f(new c("javax.annotation"), r.d);
        f f9 = new f(new c("edu.umd.cs.findbugs.annotations"), r.d);
        f f10 = new f(new c("io.reactivex.annotations"), r.d);
        f f11 = new f(new c("androidx.annotation.RecentlyNullable"), new r(B.j, 4));
        f f12 = new f(new c("androidx.annotation.RecentlyNonNull"), new r(B.j, 4));
        f f13 = new f(new c("lombok"), r.d);
        m1.c c4 = new m1.c(1, 9, 0);
        f f14 = new f(c0, new r(B.j, c4, B.k));
        m1.c c5 = new m1.c(1, 9, 0);
        f f15 = new f(c1, new r(B.j, c5, B.k));
        m1.c c6 = new m1.c(1, 8, 0);
        q.c = new a(y.p(new f[]{f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, new f(c2, new r(B.j, c6, B.k))}));
        q.d = new r(B.j, 4);
    }
}

