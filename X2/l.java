package X2;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import z1.i;

public final class l implements Comparable {
    public final b i;
    public static final String j;

    static {
        String s = File.separator;
        i.d(s, "separator");
        l.j = s;
    }

    public l(b b0) {
        i.e(b0, "bytes");
        super();
        this.i = b0;
    }

    public final ArrayList a() {
        ArrayList arrayList0 = new ArrayList();
        int v = Y2.b.a(this);
        b b0 = this.i;
        if(v == -1) {
            v = 0;
        }
        else if(v < b0.b() && b0.g(v) == 92) {
            ++v;
        }
        int v1 = b0.b();
        int v2 = v;
        while(v < v1) {
            switch(b0.g(v)) {
                case 0x2F: 
                case 92: {
                    arrayList0.add(b0.l(v2, v));
                    v2 = v + 1;
                }
            }
            ++v;
        }
        if(v2 < b0.b()) {
            arrayList0.add(b0.l(v2, b0.b()));
        }
        return arrayList0;
    }

    public final String b() {
        b b0 = this.i;
        int v = b.i(b0, Y2.b.a);
        if(v == -1) {
            v = b.i(b0, Y2.b.b);
        }
        if(v != -1) {
            return b.m(b0, v + 1, 0, 2).n();
        }
        if(this.g() != null && b0.b() == 2) {
            b0 = b.l;
        }
        return b0.n();
    }

    public final l c() {
        b b0 = Y2.b.d;
        b b1 = this.i;
        if(!i.a(b1, b0)) {
            b b2 = Y2.b.a;
            if(!i.a(b1, b2)) {
                b b3 = Y2.b.b;
                if(!i.a(b1, b3)) {
                    b1.getClass();
                    i.e(Y2.b.e, "suffix");
                    if(!b1.k(b1.b() - Y2.b.e.i.length, Y2.b.e, Y2.b.e.i.length) || b1.b() != 2 && !b1.k(b1.b() - 3, b2, 1) && !b1.k(b1.b() - 3, b3, 1)) {
                        int v = b.i(b1, b2);
                        if(v == -1) {
                            v = b.i(b1, b3);
                        }
                        if(v == 2 && this.g() != null) {
                            return b1.b() == 3 ? null : new l(b.m(b1, 0, 3, 1));
                        }
                        if(v != 1) {
                            goto label_18;
                        }
                        i.e(b3, "prefix");
                        if(!b1.k(0, b3, b3.i.length)) {
                        label_18:
                            if(v == -1 && this.g() != null) {
                                return b1.b() == 2 ? null : new l(b.m(b1, 0, 2, 1));
                            }
                            if(v == -1) {
                                return new l(b0);
                            }
                            return v == 0 ? new l(b.m(b1, 0, 1, 1)) : new l(b.m(b1, 0, v, 1));
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final int compareTo(Object object0) {
        i.e(((l)object0), "other");
        return this.i.a(((l)object0).i);
    }

    public final l d(String s) {
        i.e(s, "child");
        a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a0.p(s);
        return Y2.b.b(this, Y2.b.d(a0, false), false);
    }

    public final File e() {
        return new File(this.i.n());
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof l && i.a(((l)object0).i, this.i);
    }

    public final Path f() {
        Path path0 = Paths.get(this.i.n(), new String[0]);
        i.d(path0, "get(toString())");
        return path0;
    }

    public final Character g() {
        b b0 = this.i;
        if(b.e(b0, Y2.b.a) == -1 && b0.b() >= 2 && b0.g(1) == 58) {
            int v = (char)b0.g(0);
            return (97 > v || v >= 0x7B) && (65 > v || v >= 91) ? null : Character.valueOf(((char)v));
        }
        return null;
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final String toString() {
        return this.i.n();
    }
}

