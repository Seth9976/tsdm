package b2;

import C2.B;
import C2.I;
import C2.O;
import C2.b0;
import C2.q;
import C2.x;
import D2.d;
import N2.m;
import b.a;
import java.util.ArrayList;
import java.util.List;
import n1.l;
import n1.o;
import n2.g;
import v2.n;
import z1.i;

public final class f extends q {
    public f(B b0, B b1) {
        i.e(b0, "lowerBound");
        i.e(b1, "upperBound");
        super(b0, b1);
        d.a.b(b0, b1);
    }

    @Override  // C2.x
    public final x K0(D2.f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.j, "type");
        i.e(this.k, "type");
        return new f(this.j, this.k);  // 初始化器: LC2/q;-><init>(LC2/B;LC2/B;)V
    }

    @Override  // C2.b0
    public final b0 M0(boolean z) {
        return new f(this.j.P0(z), this.k.P0(z));
    }

    @Override  // C2.b0
    public final b0 N0(D2.f f0) {
        i.e(f0, "kotlinTypeRefiner");
        i.e(this.j, "type");
        i.e(this.k, "type");
        return new f(this.j, this.k);  // 初始化器: LC2/q;-><init>(LC2/B;LC2/B;)V
    }

    @Override  // C2.b0
    public final b0 O0(I i0) {
        i.e(i0, "newAttributes");
        return new f(this.j.Q0(i0), this.k.Q0(i0));
    }

    @Override  // C2.q
    public final B P0() {
        return this.j;
    }

    @Override  // C2.q
    public final String Q0(g g0, g g1) {
        i.e(g0, "renderer");
        B b0 = this.j;
        String s = g0.Y(b0);
        B b1 = this.k;
        String s1 = g0.Y(b1);
        if(g1.a.n()) {
            return "raw (" + s + ".." + s1 + ')';
        }
        if(b1.v0().isEmpty()) {
            return g0.F(s, s1, a.u(this));
        }
        ArrayList arrayList0 = f.R0(g0, b0);
        ArrayList arrayList1 = f.R0(g0, b1);
        String s2 = l.K(arrayList0, ", ", null, null, e.j, 30);
        ArrayList arrayList2 = l.d0(arrayList0, arrayList1);
        if(!arrayList2.isEmpty()) {
            for(Object object0: arrayList2) {
                String s3 = m.Y(((String)((m1.f)object0).j), "out ");
                if(!i.a(((String)((m1.f)object0).i), s3) && !((String)((m1.f)object0).j).equals("*")) {
                    goto label_21;
                }
            }
        }
        s1 = f.S0(s1, s2);
    label_21:
        String s4 = f.S0(s, s2);
        return i.a(s4, s1) ? s4 : g0.F(s4, s1, a.u(this));
    }

    public static final ArrayList R0(g g0, x x0) {
        List list0 = x0.v0();
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            g0.getClass();
            i.e(((O)object0), "typeProjection");
            StringBuilder stringBuilder0 = new StringBuilder();
            l.J(n1.m.j(((O)object0)), stringBuilder0, ", ", null, null, new n2.e(g0, 0), 60);
            String s = stringBuilder0.toString();
            i.d(s, "StringBuilder().apply(builderAction).toString()");
            arrayList0.add(s);
        }
        return arrayList0;
    }

    public static final String S0(String s, String s1) {
        String s2;
        if(!m.O(s, '<')) {
            return s;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        i.e(s, "<this>");
        i.e(s, "missingDelimiterValue");
        int v = m.T(s, '<', 0, 6);
        if(v == -1) {
            s2 = s;
        }
        else {
            s2 = s.substring(0, v);
            i.d(s2, "substring(...)");
        }
        stringBuilder0.append(s2);
        stringBuilder0.append('<');
        stringBuilder0.append(s1);
        stringBuilder0.append('>');
        stringBuilder0.append(m.g0(s, '>', s));
        return stringBuilder0.toString();
    }

    @Override  // C2.q
    public final n s0() {
        N1.g g0 = this.I0().i();
        N1.e e0 = g0 instanceof N1.e ? ((N1.e)g0) : null;
        if(e0 == null) {
            throw new IllegalStateException(("Incorrect classifier: " + this.I0().i()).toString());
        }
        n n0 = e0.X(new b2.d());
        i.d(n0, "classDescriptor.getMemberScope(RawSubstitution())");
        return n0;
    }
}

