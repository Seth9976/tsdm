package H1;

import C2.x;
import N1.L;
import N1.c;
import N1.t;
import Q1.o;
import Q1.w;
import java.util.List;
import l2.f;
import n1.l;
import n2.g;
import z1.i;

public abstract class v0 {
    public static final g a;

    static {
        v0.a = g.c;
    }

    public static void a(c c0, StringBuilder stringBuilder0) {
        w w0 = y0.g(c0);
        w w1 = c0.g0();
        if(w0 != null) {
            stringBuilder0.append(v0.d(w0.d()));
            stringBuilder0.append(".");
        }
        boolean z = w0 != null && w1 != null;
        if(z) {
            stringBuilder0.append("(");
        }
        if(w1 != null) {
            stringBuilder0.append(v0.d(w1.d()));
            stringBuilder0.append(".");
        }
        if(z) {
            stringBuilder0.append(")");
        }
    }

    public static String b(t t0) {
        i.e(t0, "descriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("fun ");
        v0.a(t0, stringBuilder0);
        f f0 = ((o)t0).getName();
        i.d(f0, "descriptor.name");
        stringBuilder0.append(v0.a.O(f0, true));
        List list0 = t0.y0();
        i.d(list0, "descriptor.valueParameters");
        l.J(list0, stringBuilder0, ", ", "(", ")", b.q, 0x30);
        stringBuilder0.append(": ");
        x x0 = t0.o();
        i.b(x0);
        stringBuilder0.append(v0.d(x0));
        String s = stringBuilder0.toString();
        i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public static String c(L l0) {
        i.e(l0, "descriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append((l0.Y() ? "var " : "val "));
        v0.a(l0, stringBuilder0);
        f f0 = l0.getName();
        i.d(f0, "descriptor.name");
        stringBuilder0.append(v0.a.O(f0, true));
        stringBuilder0.append(": ");
        x x0 = l0.d();
        i.d(x0, "descriptor.type");
        stringBuilder0.append(v0.d(x0));
        String s = stringBuilder0.toString();
        i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public static String d(x x0) {
        i.e(x0, "type");
        return v0.a.Y(x0);
    }
}

