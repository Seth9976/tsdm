package n2;

import A2.l;
import C2.B;
import C2.L;
import C2.O;
import C2.Z;
import C2.b0;
import C2.x;
import C2.z;
import I1.u;
import N1.C;
import N1.E;
import N1.I;
import N1.Q;
import N1.U;
import N2.m;
import O1.c;
import Q1.M;
import Q1.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import m1.j;
import n1.n;
import n1.w;
import q2.a;
import q2.f;
import q2.p;
import q2.q;
import q2.r;
import s2.d;

public final class g implements i {
    public final k a;
    public final j b;
    public static final g c;
    public static final g d;
    public static final g e;

    static {
        k k0 = new k();
        k0.e();
        k0.a = true;
        new g(k0);
        k k1 = new k();
        k1.e();
        k1.l(w.i);
        k1.a = true;
        new g(k1);
        k k2 = new k();
        k2.e();
        k2.l(w.i);
        k2.k();
        k2.a = true;
        new g(k2);
        k k3 = new k();
        k3.l(w.i);
        k3.j(b.c);
        k3.m(o.j);
        k3.a = true;
        new g(k3);
        k k4 = new k();
        k4.e();
        k4.l(w.i);
        k4.j(b.c);
        k4.h();
        k4.m(o.k);
        k4.a();
        k4.c();
        k4.k();
        k4.d();
        k4.a = true;
        new g(k4);
        k k5 = new k();
        k5.l(h.j);
        k5.a = true;
        g.c = new g(k5);
        k k6 = new k();
        k6.l(h.k);
        k6.a = true;
        new g(k6);
        k k7 = new k();
        k7.j(b.c);
        k7.m(o.j);
        k7.a = true;
        g.d = new g(k7);
        k k8 = new k();
        k8.b();
        k8.j(b.b);
        k8.l(h.k);
        k8.a = true;
        g.e = new g(k8);
        k k9 = new k();
        k9.i();
        k9.l(h.k);
        k9.a = true;
        new g(k9);
    }

    public g(k k0) {
        this.a = k0;
        this.b = new j(new l(this, 25));
    }

    public final void A(N1.h h0, StringBuilder stringBuilder0) {
        List list0 = h0.r();
        z1.i.d(list0, "classifier.declaredTypeParameters");
        List list1 = h0.H().k();
        z1.i.d(list1, "classifier.typeConstructor.parameters");
        if(this.u() && h0.A() && list1.size() > list0.size()) {
            stringBuilder0.append(" /*captured type parameters: ");
            this.c0(stringBuilder0, list1.subList(list0.size(), list1.size()));
            stringBuilder0.append("*/");
        }
    }

    public final String B(q2.g g0) {
        if(g0 instanceof q2.b) {
            e e0 = new e(this, 1);
            return n1.l.K(((Iterable)((q2.b)g0).a), ", ", "{", "}", e0, 24);
        }
        if(g0 instanceof a) {
            return m.Y(this.x(((c)((a)g0).a), null), "@");
        }
        if(g0 instanceof r) {
            q q0 = (q)((r)g0).a;
            if(q0 instanceof q2.o) {
                return ((q2.o)q0).a + "::class";
            }
            if(!(q0 instanceof p)) {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
            String s = ((p)q0).a.a.b().b();
            f f0 = ((p)q0).a;
            for(int v = 0; v < f0.b; ++v) {
                s = "kotlin.Array<" + s + '>';
            }
            return s + "::class";
        }
        return g0.toString();
    }

    public final void C(StringBuilder stringBuilder0, List list0) {
        if(!list0.isEmpty()) {
            stringBuilder0.append("context(");
            int v = 0;
            for(Object object0: list0) {
                this.y(stringBuilder0, ((Q1.w)object0), O1.e.o);
                x x0 = ((Q1.w)object0).d();
                z1.i.d(x0, "contextReceiver.type");
                stringBuilder0.append(this.G(x0));
                if(v == n.p(list0)) {
                    stringBuilder0.append(") ");
                }
                else {
                    stringBuilder0.append(", ");
                }
                ++v;
            }
        }
    }

    public final void D(StringBuilder stringBuilder0, B b0) {
        g.z(this, stringBuilder0, b0);
        if(C2.c.i(b0)) {
            k k0 = this.a;
            if(!(b0 instanceof E2.f) || !((E2.f)b0).l.j || !((Boolean)k0.T.a(k.W[45], k0)).booleanValue()) {
                if(!(b0 instanceof E2.f) || ((Boolean)k0.V.a(k.W[0x2F], k0)).booleanValue()) {
                    stringBuilder0.append(b0.I0().toString());
                }
                else {
                    stringBuilder0.append(((E2.f)b0).p);
                }
                stringBuilder0.append(this.Z(b0.v0()));
            }
            else {
                if(b0 instanceof E2.f) {
                    E2.f f0 = (E2.f)b0;
                }
                L l0 = b0.I0();
                z1.i.c(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                stringBuilder0.append(this.E(((E2.g)l0).b[0]));
            }
        }
        else {
            L l1 = b0.I0();
            N1.g g0 = b0.I0().i();
            u u0 = N1.w.a(b0, (g0 instanceof N1.h ? ((N1.h)g0) : null), 0);
            if(u0 == null) {
                stringBuilder0.append(this.a0(l1));
                stringBuilder0.append(this.Z(b0.v0()));
            }
            else {
                this.U(stringBuilder0, u0);
            }
        }
        if(b0.J0()) {
            stringBuilder0.append("?");
        }
        if(b0 instanceof C2.m) {
            stringBuilder0.append(" & Any");
        }
    }

    public final String E(String s) {
        switch(this.s().ordinal()) {
            case 0: {
                return s;
            }
            case 1: {
                return "<font color=red><b>" + s + "</b></font>";
            }
            default: {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    public final String F(String s, String s1, K1.i i0) {
        z1.i.e(s, "lowerRendered");
        z1.i.e(s1, "upperRendered");
        if(n1.j.w(s, s1)) {
            return m.d0(s1, "(") ? "(" + s + ")!" : s + "!";
        }
        String s2 = m.h0(this.p().a(i0.i(K1.n.B), this), "Collection");
        String s3 = n1.j.v(s, s2 + "Mutable", s1, s2, s2 + "(Mutable)");
        if(s3 != null) {
            return s3;
        }
        String s4 = n1.j.v(s, s2 + "MutableMap.MutableEntry", s1, s2 + "Map.Entry", s2 + "(Mutable)Map.(Mutable)Entry");
        if(s4 != null) {
            return s4;
        }
        String s5 = m.h0(this.p().a(i0.j("Array"), this), "Array");
        String s6 = n1.j.v(s, s5 + this.o("Array<"), s1, s5 + this.o("Array<out "), s5 + this.o("Array<(out) "));
        return s6 == null ? "(" + s + ".." + s1 + ')' : s6;
    }

    public final String G(x x0) {
        String s = this.Y(x0);
        return (!g.j0(x0) || Z.e(x0)) && !(x0 instanceof C2.m) ? s : "(" + s + ')';
    }

    public final void H(U u0, StringBuilder stringBuilder0) {
        if(((Boolean)this.a.u.a(k.W[19], this.a)).booleanValue()) {
            q2.g g0 = u0.j0();
            if(g0 != null) {
                stringBuilder0.append(" = ");
                stringBuilder0.append(this.o(this.B(g0)));
            }
        }
    }

    public final String I(String s) {
        switch(this.s().ordinal()) {
            case 0: {
                return s;
            }
            case 1: {
                return ((Boolean)this.a.U.a(k.W[46], this.a)).booleanValue() ? s : "<b>" + s + "</b>";
            }
            default: {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    public final void J(N1.c c0, StringBuilder stringBuilder0) {
        String s;
        if(this.q().contains(h.q) && this.u() && c0.n0() != 1) {
            stringBuilder0.append("/*");
            switch(c0.n0()) {
                case 1: {
                    s = "DECLARATION";
                    break;
                }
                case 2: {
                    s = "FAKE_OVERRIDE";
                    break;
                }
                case 3: {
                    s = "DELEGATION";
                    break;
                }
                case 4: {
                    s = "SYNTHESIZED";
                    break;
                }
                default: {
                    throw null;
                }
            }
            stringBuilder0.append(android.support.v4.media.session.a.T(s));
            stringBuilder0.append("*/ ");
        }
    }

    public final void K(N1.x x0, StringBuilder stringBuilder0) {
        this.N(stringBuilder0, x0.E(), "external");
        boolean z = false;
        this.N(stringBuilder0, this.q().contains(h.t) && x0.z(), "expect");
        if(this.q().contains(h.u) && x0.m0()) {
            z = true;
        }
        this.N(stringBuilder0, z, "actual");
    }

    public final void L(int v, StringBuilder stringBuilder0, int v1) {
        String s;
        if(!((Boolean)this.a.p.a(k.W[14], this.a)).booleanValue() && v == v1) {
            return;
        }
        boolean z = this.q().contains(h.m);
        switch(v) {
            case 1: {
                s = "FINAL";
                break;
            }
            case 2: {
                s = "SEALED";
                break;
            }
            case 3: {
                s = "OPEN";
                break;
            }
            case 4: {
                s = "ABSTRACT";
                break;
            }
            default: {
                throw null;
            }
        }
        this.N(stringBuilder0, z, android.support.v4.media.session.a.T(s));
    }

    public final void M(N1.c c0, StringBuilder stringBuilder0) {
        if(o2.e.s(c0) && c0.j() == 1 || ((n2.n)this.a.A.a(k.W[25], this.a)) == n2.n.i && c0.j() == 3 && !c0.p().isEmpty()) {
            return;
        }
        int v = c0.j();
        d2.b.k(v, "callable.modality");
        this.L(v, stringBuilder0, g.v(c0));
    }

    public final void N(StringBuilder stringBuilder0, boolean z, String s) {
        if(z) {
            stringBuilder0.append(this.I(s));
            stringBuilder0.append(" ");
        }
    }

    public final String O(l2.f f0, boolean z) {
        String s = this.o(n1.j.t(f0));
        return !((Boolean)this.a.U.a(k.W[46], this.a)).booleanValue() || this.s() != s.j || !z ? s : "<b>" + s + "</b>";
    }

    public final void P(N1.j j0, StringBuilder stringBuilder0, boolean z) {
        l2.f f0 = j0.getName();
        z1.i.d(f0, "descriptor.name");
        stringBuilder0.append(this.O(f0, z));
    }

    public final void Q(StringBuilder stringBuilder0, x x0) {
        b0 b00 = x0.L0();
        C2.a a0 = b00 instanceof C2.a ? ((C2.a)b00) : null;
        if(a0 != null) {
            k k0 = this.a;
            E1.s[] arr_s = k.W;
            boolean z = ((Boolean)k0.Q.a(arr_s[41], k0)).booleanValue();
            B b0 = a0.j;
            if(z) {
                this.R(stringBuilder0, b0);
                return;
            }
            this.R(stringBuilder0, a0.k);
            if(((Boolean)k0.P.a(arr_s[40], k0)).booleanValue()) {
                s s0 = this.s();
                n2.q q0 = s.j;
                if(s0 == q0) {
                    stringBuilder0.append("<font color=\"808080\"><i>");
                }
                stringBuilder0.append(" /* = ");
                this.R(stringBuilder0, b0);
                stringBuilder0.append(" */");
                if(this.s() == q0) {
                    stringBuilder0.append("</i></font>");
                }
            }
            return;
        }
        this.R(stringBuilder0, x0);
    }

    public final void R(StringBuilder stringBuilder0, x x0) {
        String s1;
        l2.f f0;
        k k0 = this.a;
        if(x0 instanceof z && k0.n()) {
            B2.j j0 = ((z)x0).l;
            if(j0.k == B2.l.i || j0.k == B2.l.j) {
                stringBuilder0.append("<Not computed yet>");
                return;
            }
        }
        b0 b00 = x0.L0();
        if(b00 instanceof C2.q) {
            stringBuilder0.append(((C2.q)b00).Q0(this, this));
            return;
        }
        if(b00 instanceof B) {
            if(((B)b00).equals(Z.b) || ((B)b00).I0() == Z.a.j) {
                stringBuilder0.append("???");
            }
            else {
                L l0 = ((B)b00).I0();
                if(l0 instanceof E2.g && ((E2.g)l0).a == E2.h.r) {
                    if(((Boolean)k0.t.a(k.W[18], k0)).booleanValue()) {
                        L l1 = ((B)b00).I0();
                        z1.i.c(l1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                        stringBuilder0.append(this.E(((E2.g)l1).b[0]));
                        return;
                    }
                    stringBuilder0.append("???");
                    return;
                }
                if(C2.c.i(((B)b00))) {
                    this.D(stringBuilder0, ((B)b00));
                    return;
                }
                if(!g.j0(((B)b00))) {
                    this.D(stringBuilder0, ((B)b00));
                    return;
                }
                int v = stringBuilder0.length();
                g.z(((g)this.b.getValue()), stringBuilder0, ((B)b00));
                boolean z = stringBuilder0.length() != v;
                x x1 = b.a.F(((B)b00));
                List list0 = b.a.w(((B)b00));
                if(!list0.isEmpty()) {
                    stringBuilder0.append("context(");
                    for(Object object0: list0.subList(0, n.p(list0))) {
                        this.Q(stringBuilder0, ((x)object0));
                        stringBuilder0.append(", ");
                    }
                    this.Q(stringBuilder0, ((x)n1.l.M(list0)));
                    stringBuilder0.append(") ");
                }
                boolean z1 = b.a.Q(((B)b00));
                boolean z2 = ((B)b00).J0();
                boolean z3 = z2 || z && x1 != null;
                if(z3) {
                    if(z1) {
                        stringBuilder0.insert(v, '(');
                    }
                    else {
                        if(z) {
                            if(stringBuilder0.length() == 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            stringBuilder0.charAt(m.Q(stringBuilder0));
                            if(stringBuilder0.charAt(m.Q(stringBuilder0) - 1) != 41) {
                                stringBuilder0.insert(m.Q(stringBuilder0), "()");
                            }
                        }
                        stringBuilder0.append("(");
                    }
                }
                this.N(stringBuilder0, z1, "suspend");
                if(x1 != null) {
                    boolean z4 = g.j0(x1) && !x1.J0() || b.a.Q(x1) || !x1.s().isEmpty() || x1 instanceof C2.m;
                    if(z4) {
                        stringBuilder0.append("(");
                    }
                    this.Q(stringBuilder0, x1);
                    if(z4) {
                        stringBuilder0.append(")");
                    }
                    stringBuilder0.append(".");
                }
                stringBuilder0.append("(");
                if(!b.a.P(((B)b00)) || ((B)b00).s().c(K1.n.p) == null || ((B)b00).v0().size() > 1) {
                    int v1 = 0;
                    for(Object object1: b.a.K(((B)b00))) {
                        O o0 = (O)object1;
                        if(v1 > 0) {
                            stringBuilder0.append(", ");
                        }
                        if(((Boolean)k0.S.a(k.W[43], k0)).booleanValue()) {
                            x x2 = o0.b();
                            z1.i.d(x2, "typeProjection.type");
                            f0 = b.a.q(x2);
                        }
                        else {
                            f0 = null;
                        }
                        if(f0 != null) {
                            stringBuilder0.append(this.O(f0, false));
                            stringBuilder0.append(": ");
                        }
                        z1.i.e(o0, "typeProjection");
                        StringBuilder stringBuilder1 = new StringBuilder();
                        n1.l.J(n1.m.j(o0), stringBuilder1, ", ", null, null, new e(this, 0), 60);
                        String s = stringBuilder1.toString();
                        z1.i.d(s, "StringBuilder().apply(builderAction).toString()");
                        stringBuilder0.append(s);
                        ++v1;
                    }
                }
                else {
                    stringBuilder0.append("???");
                }
                stringBuilder0.append(") ");
                switch(this.s().ordinal()) {
                    case 0: {
                        s1 = this.o("->");
                        break;
                    }
                    case 1: {
                        s1 = "&rarr;";
                        break;
                    }
                    default: {
                        throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
                stringBuilder0.append(s1);
                stringBuilder0.append(" ");
                b.a.P(((B)b00));
                x x3 = ((O)n1.l.M(((B)b00).v0())).b();
                z1.i.d(x3, "arguments.last().type");
                this.Q(stringBuilder0, x3);
                if(z3) {
                    stringBuilder0.append(")");
                }
                if(z2) {
                    stringBuilder0.append("?");
                }
            }
        }
    }

    public final void S(N1.c c0, StringBuilder stringBuilder0) {
        if(this.q().contains(h.n) && !c0.p().isEmpty() && ((n2.n)this.a.A.a(k.W[25], this.a)) != n2.n.j) {
            this.N(stringBuilder0, true, "override");
            if(this.u()) {
                stringBuilder0.append("/*");
                stringBuilder0.append(c0.p().size());
                stringBuilder0.append("*/ ");
            }
        }
    }

    public final void T(l2.c c0, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(this.I(s));
        l2.e e0 = c0.i();
        z1.i.d(e0, "fqName.toUnsafe()");
        String s1 = this.o(n1.j.u(e0.e()));
        if(s1.length() > 0) {
            stringBuilder0.append(" ");
            stringBuilder0.append(s1);
        }
    }

    public final void U(StringBuilder stringBuilder0, u u0) {
        u u1 = (u)u0.l;
        N1.h h0 = (N1.h)u0.j;
        if(u1 == null) {
            L l0 = h0.H();
            z1.i.d(l0, "possiblyInnerType.classi…escriptor.typeConstructor");
            stringBuilder0.append(this.a0(l0));
        }
        else {
            this.U(stringBuilder0, u1);
            stringBuilder0.append('.');
            l2.f f0 = h0.getName();
            z1.i.d(f0, "possiblyInnerType.classifierDescriptor.name");
            stringBuilder0.append(this.O(f0, false));
        }
        stringBuilder0.append(this.Z(((List)u0.k)));
    }

    public final void V(N1.c c0, StringBuilder stringBuilder0) {
        Q1.w w0 = c0.g0();
        if(w0 != null) {
            this.y(stringBuilder0, w0, O1.e.o);
            x x0 = w0.d();
            z1.i.d(x0, "receiver.type");
            stringBuilder0.append(this.G(x0));
            stringBuilder0.append(".");
        }
    }

    public final void W(N1.c c0, StringBuilder stringBuilder0) {
        if(((Boolean)this.a.E.a(k.W[29], this.a)).booleanValue()) {
            Q1.w w0 = c0.g0();
            if(w0 != null) {
                stringBuilder0.append(" on ");
                x x0 = w0.d();
                z1.i.d(x0, "receiver.type");
                stringBuilder0.append(this.Y(x0));
            }
        }
    }

    public static void X(StringBuilder stringBuilder0) {
        int v = stringBuilder0.length();
        if(v != 0 && stringBuilder0.charAt(v - 1) == 0x20) {
            return;
        }
        stringBuilder0.append(' ');
    }

    public final String Y(x x0) {
        z1.i.e(x0, "type");
        StringBuilder stringBuilder0 = new StringBuilder();
        this.Q(stringBuilder0, ((x)((y1.b)this.a.x.a(k.W[22], this.a)).l(x0)));
        String s = stringBuilder0.toString();
        z1.i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final String Z(List list0) {
        z1.i.e(list0, "typeArguments");
        if(list0.isEmpty()) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.o("<"));
        n1.l.J(list0, stringBuilder0, ", ", null, null, new e(this, 0), 60);
        stringBuilder0.append(this.o(">"));
        String s = stringBuilder0.toString();
        z1.i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    @Override  // n2.i
    public final void a() {
        this.a.a();
    }

    public final String a0(L l0) {
        z1.i.e(l0, "typeConstructor");
        N1.g g0 = l0.i();
        if(((g0 instanceof Q ? true : g0 instanceof N1.e) ? true : g0 instanceof A2.z)) {
            z1.i.e(g0, "klass");
            return E2.i.f(g0) ? g0.H().toString() : this.p().a(g0, this);
        }
        if(g0 != null) {
            throw new IllegalStateException(("Unexpected classifier: " + g0.getClass()).toString());
        }
        return l0 instanceof C2.w ? ((C2.w)l0).c(n2.f.l) : l0.toString();
    }

    @Override  // n2.i
    public final void b() {
        this.a.b();
    }

    public final void b0(Q q0, StringBuilder stringBuilder0, boolean z) {
        String s;
        if(z) {
            stringBuilder0.append(this.o("<"));
        }
        if(this.u()) {
            stringBuilder0.append("/*");
            stringBuilder0.append(q0.A0());
            stringBuilder0.append("*/ ");
        }
        this.N(stringBuilder0, q0.q0(), "reified");
        switch(q0.B()) {
            case 1: {
                s = "";
                break;
            }
            case 2: {
                s = "in";
                break;
            }
            case 3: {
                s = "out";
                break;
            }
            default: {
                throw null;
            }
        }
        boolean z1 = true;
        this.N(stringBuilder0, s.length() > 0, s);
        this.y(stringBuilder0, q0, null);
        this.P(q0, stringBuilder0, z);
        int v = q0.getUpperBounds().size();
        if(v > 1 && !z || v == 1) {
            Object object0 = q0.getUpperBounds().iterator().next();
            if(((x)object0) == null) {
                K1.i.a(0x8D);
                throw null;
            }
            else if(!K1.i.x(((x)object0)) || !((x)object0).J0()) {
                stringBuilder0.append(" : ");
                stringBuilder0.append(this.Y(((x)object0)));
            }
        }
        else if(z) {
            for(Object object1: q0.getUpperBounds()) {
                x x0 = (x)object1;
                if(x0 != null) {
                    if(K1.i.x(x0) && x0.J0()) {
                        continue;
                    }
                    if(z1) {
                        stringBuilder0.append(" : ");
                    }
                    else {
                        stringBuilder0.append(" & ");
                    }
                    stringBuilder0.append(this.Y(x0));
                    z1 = false;
                    continue;
                }
                K1.i.a(0x8D);
                throw null;
            }
        }
        if(z) {
            stringBuilder0.append(this.o(">"));
        }
    }

    @Override  // n2.i
    public final void c() {
        this.a.c();
    }

    public final void c0(StringBuilder stringBuilder0, List list0) {
        Iterator iterator0 = list0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.b0(((Q)object0), stringBuilder0, false);
            if(iterator0.hasNext()) {
                stringBuilder0.append(", ");
            }
        }
    }

    @Override  // n2.i
    public final void d() {
        this.a.d();
    }

    public final void d0(StringBuilder stringBuilder0, List list0, boolean z) {
        if(!((Boolean)this.a.v.a(k.W[20], this.a)).booleanValue() && !list0.isEmpty()) {
            stringBuilder0.append(this.o("<"));
            this.c0(stringBuilder0, list0);
            stringBuilder0.append(this.o(">"));
            if(z) {
                stringBuilder0.append(" ");
            }
        }
    }

    @Override  // n2.i
    public final void e() {
        this.a.e();
    }

    public final void e0(U u0, StringBuilder stringBuilder0, boolean z) {
        if(!z && u0 instanceof Q1.U) {
            return;
        }
        stringBuilder0.append(this.I((u0.Y() ? "var" : "val")));
        stringBuilder0.append(" ");
    }

    @Override  // n2.i
    public final Set f() {
        return this.a.f();
    }

    public final void f0(Q1.U u0, boolean z, StringBuilder stringBuilder0, boolean z1) {
        boolean z2;
        if(z1) {
            stringBuilder0.append(this.I("value-parameter"));
            stringBuilder0.append(" ");
        }
        if(this.u()) {
            stringBuilder0.append("/*");
            stringBuilder0.append(u0.n);
            stringBuilder0.append("*/ ");
        }
        Q1.k k0 = null;
        this.y(stringBuilder0, u0, null);
        this.N(stringBuilder0, u0.p, "crossinline");
        this.N(stringBuilder0, u0.q, "noinline");
        k k1 = this.a;
        E1.s[] arr_s = k.W;
        if(((Boolean)k1.r.a(arr_s[16], k1)).booleanValue()) {
            N1.b b0 = u0.U0();
            if(b0 instanceof Q1.k) {
                k0 = (Q1.k)b0;
            }
            z2 = k0 == null || !k0.L ? false : true;
        }
        else {
            z2 = false;
        }
        if(z2) {
            this.N(stringBuilder0, ((Boolean)k1.s.a(arr_s[17], k1)).booleanValue(), "actual");
        }
        x x0 = u0.d();
        z1.i.d(x0, "variable.type");
        x x1 = u0.r;
        this.N(stringBuilder0, x1 != null, "vararg");
        if(z2 || z1 && !this.r()) {
            this.e0(u0, stringBuilder0, z2);
        }
        if(z) {
            this.P(u0, stringBuilder0, z1);
            stringBuilder0.append(": ");
        }
        stringBuilder0.append(this.Y((x1 == null ? x0 : x1)));
        this.H(u0, stringBuilder0);
        if(this.u() && x1 != null) {
            stringBuilder0.append(" /*");
            stringBuilder0.append(this.Y(x0));
            stringBuilder0.append("*/");
        }
        if(((y1.b)k1.y.a(arr_s[23], k1)) != null && (k1.n() ? u0.T0() : d.a(u0))) {
            y1.b b1 = (y1.b)k1.y.a(arr_s[23], k1);
            z1.i.b(b1);
            stringBuilder0.append(" = " + ((String)b1.l(u0)));
        }
    }

    @Override  // n2.i
    public final void g(LinkedHashSet linkedHashSet0) {
        this.a.g(linkedHashSet0);
    }

    public final void g0(StringBuilder stringBuilder0, List list0, boolean z) {
        boolean z1;
        switch(((o)this.a.D.a(k.W[28], this.a)).ordinal()) {
            case 0: {
                z1 = true;
                break;
            }
            case 1: {
                z1 = z ? false : true;
                break;
            }
            case 2: {
                z1 = false;
                break;
            }
            default: {
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        int v = list0.size();
        this.t().getClass();
        z1.i.e(stringBuilder0, "builder");
        stringBuilder0.append("(");
        int v1 = 0;
        for(Object object0: list0) {
            this.t().getClass();
            z1.i.e(((Q1.U)object0), "parameter");
            this.f0(((Q1.U)object0), z1, stringBuilder0, false);
            this.t().getClass();
            if(v1 != v - 1) {
                stringBuilder0.append(", ");
            }
            ++v1;
        }
        this.t().getClass();
        stringBuilder0.append(")");
    }

    @Override  // n2.i
    public final void h() {
        this.a.h();
    }

    public final boolean h0(N1.n n0, StringBuilder stringBuilder0) {
        if(this.q().contains(h.l)) {
            k k0 = this.a;
            E1.s[] arr_s = k.W;
            if(((Boolean)k0.n.a(arr_s[12], k0)).booleanValue()) {
                n0 = N1.o.f(n0.a.c());
            }
            if(((Boolean)k0.o.a(arr_s[13], k0)).booleanValue() || !z1.i.a(n0, N1.o.j)) {
                stringBuilder0.append(this.I(n0.a.b()));
                stringBuilder0.append(" ");
                return true;
            }
        }
        return false;
    }

    @Override  // n2.i
    public final void i() {
        this.a.i();
    }

    public final void i0(StringBuilder stringBuilder0, List list0) {
        if(!((Boolean)this.a.v.a(k.W[20], this.a)).booleanValue()) {
            ArrayList arrayList0 = new ArrayList(0);
            for(Object object0: list0) {
                Q q0 = (Q)object0;
                List list1 = q0.getUpperBounds();
                z1.i.d(list1, "typeParameter.upperBounds");
                for(Object object1: n1.l.B(list1)) {
                    l2.f f0 = q0.getName();
                    z1.i.d(f0, "typeParameter.name");
                    z1.i.d(((x)object1), "it");
                    arrayList0.add(this.O(f0, false) + " : " + this.Y(((x)object1)));
                }
            }
            if(!arrayList0.isEmpty()) {
                stringBuilder0.append(" ");
                stringBuilder0.append(this.I("where"));
                stringBuilder0.append(" ");
                n1.l.J(arrayList0, stringBuilder0, ", ", null, null, null, 0x7C);
            }
        }
    }

    @Override  // n2.i
    public final void j(n2.c c0) {
        this.a.j(c0);
    }

    public static boolean j0(x x0) {
        if(b.a.P(x0)) {
            List list0 = x0.v0();
            if(list0 == null || !list0.isEmpty()) {
                for(Object object0: list0) {
                    if(((O)object0).c()) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override  // n2.i
    public final void k() {
        this.a.k();
    }

    @Override  // n2.i
    public final void l(Set set0) {
        z1.i.e(set0, "<set-?>");
        this.a.l(set0);
    }

    @Override  // n2.i
    public final void m(o o0) {
        this.a.m(o0);
    }

    public static final void n(g g0, N1.L l0, StringBuilder stringBuilder0) {
        if(!g0.r()) {
            k k0 = g0.a;
            E1.s[] arr_s = k.W;
            if(!((Boolean)k0.g.a(arr_s[5], k0)).booleanValue()) {
                if(g0.q().contains(h.o)) {
                    g0.y(stringBuilder0, l0, null);
                    t t0 = l0.t0();
                    if(t0 != null) {
                        g0.y(stringBuilder0, t0, O1.e.j);
                    }
                    t t1 = l0.l0();
                    if(t1 != null) {
                        g0.y(stringBuilder0, t1, O1.e.r);
                    }
                    if(((n2.p)k0.G.a(arr_s[0x1F], k0)) == n2.p.j) {
                        Q1.L l1 = l0.b();
                        if(l1 != null) {
                            g0.y(stringBuilder0, l1, O1.e.m);
                        }
                        M m0 = l0.e();
                        if(m0 != null) {
                            g0.y(stringBuilder0, m0, O1.e.n);
                            List list0 = m0.y0();
                            z1.i.d(list0, "setter.valueParameters");
                            Q1.U u0 = (Q1.U)n1.l.T(list0);
                            z1.i.d(u0, "it");
                            g0.y(stringBuilder0, u0, O1.e.q);
                        }
                    }
                }
                List list1 = l0.w0();
                z1.i.d(list1, "property.contextReceiverParameters");
                g0.C(stringBuilder0, list1);
                N1.n n0 = l0.c();
                z1.i.d(n0, "property.visibility");
                g0.h0(n0, stringBuilder0);
                g0.N(stringBuilder0, g0.q().contains(h.v) && l0.Q(), "const");
                g0.K(l0, stringBuilder0);
                g0.M(l0, stringBuilder0);
                g0.S(l0, stringBuilder0);
                g0.N(stringBuilder0, g0.q().contains(h.w) && l0.D0(), "lateinit");
                g0.J(l0, stringBuilder0);
            }
            g0.e0(l0, stringBuilder0, false);
            List list2 = l0.t();
            z1.i.d(list2, "property.typeParameters");
            g0.d0(stringBuilder0, list2, true);
            g0.V(l0, stringBuilder0);
        }
        g0.P(l0, stringBuilder0, true);
        stringBuilder0.append(": ");
        x x0 = l0.d();
        z1.i.d(x0, "property.type");
        stringBuilder0.append(g0.Y(x0));
        g0.W(l0, stringBuilder0);
        g0.H(l0, stringBuilder0);
        List list3 = l0.t();
        z1.i.d(list3, "property.typeParameters");
        g0.i0(stringBuilder0, list3);
    }

    public final String o(String s) {
        return this.s().a(s);
    }

    public final n2.c p() {
        return (n2.c)this.a.b.a(k.W[0], this.a);
    }

    public final Set q() {
        return (Set)this.a.e.a(k.W[3], this.a);
    }

    public final boolean r() {
        return ((Boolean)this.a.f.a(k.W[4], this.a)).booleanValue();
    }

    public final s s() {
        return (s)this.a.C.a(k.W[27], this.a);
    }

    public final n2.d t() {
        return (n2.d)this.a.B.a(k.W[26], this.a);
    }

    public final boolean u() {
        return ((Boolean)this.a.j.a(k.W[8], this.a)).booleanValue();
    }

    public static int v(N1.x x0) {
        if(x0 instanceof N1.e) {
            return ((N1.e)x0).L() == 2 ? 4 : 1;
        }
        N1.j j0 = x0.l();
        N1.e e0 = j0 instanceof N1.e ? ((N1.e)j0) : null;
        if(e0 != null && x0 instanceof N1.c) {
            Collection collection0 = ((N1.c)x0).p();
            z1.i.d(collection0, "this.overriddenDescriptors");
            if(!collection0.isEmpty() && e0.j() != 1) {
                return 3;
            }
            if(e0.L() == 2 && !z1.i.a(((N1.c)x0).c(), N1.o.a)) {
                return ((N1.c)x0).j() == 4 ? 4 : 3;
            }
        }
        return 1;
    }

    public final String w(N1.j j0) {
        String s;
        z1.i.e(j0, "declarationDescriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        j0.x0(new b1.e(this, 28), stringBuilder0);
        k k0 = this.a;
        E1.s[] arr_s = k.W;
        if(((Boolean)k0.c.a(arr_s[1], k0)).booleanValue() && !(j0 instanceof E) && !(j0 instanceof I)) {
            N1.j j1 = j0.l();
            if(j1 != null && !(j1 instanceof N1.z)) {
                stringBuilder0.append(" ");
                switch(this.s().ordinal()) {
                    case 0: {
                        s = "defined in";
                        break;
                    }
                    case 1: {
                        s = "<i>defined in</i>";
                        break;
                    }
                    default: {
                        throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
                stringBuilder0.append(s);
                stringBuilder0.append(" ");
                l2.e e0 = o2.e.g(j1);
                z1.i.d(e0, "getFqName(containingDeclaration)");
                stringBuilder0.append((e0.a.isEmpty() ? "root package" : this.o(n1.j.u(e0.e()))));
                if(((Boolean)k0.d.a(arr_s[2], k0)).booleanValue() && j1 instanceof E && j0 instanceof N1.k) {
                    ((N1.k)j0).n().getClass();
                }
            }
        }
        String s1 = stringBuilder0.toString();
        z1.i.d(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }

    public final String x(c c0, O1.e e0) {
        List list1;
        z1.i.e(c0, "annotation");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('@');
        if(e0 != null) {
            stringBuilder0.append(e0.i + ':');
        }
        x x0 = c0.d();
        stringBuilder0.append(this.Y(x0));
        k k0 = this.a;
        E1.s[] arr_s = k.W;
        n2.j j0 = k0.M;
        if(((n2.a)j0.a(arr_s[37], k0)).i) {
            Map map0 = c0.b();
            n1.u u0 = null;
            N1.e e1 = ((Boolean)k0.H.a(arr_s[0x20], k0)).booleanValue() ? d.d(c0) : null;
            if(e1 != null) {
                Q1.k k1 = e1.a0();
                if(k1 != null) {
                    List list0 = k1.y0();
                    if(list0 != null) {
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object0: list0) {
                            if(((Q1.U)object0).T0()) {
                                arrayList0.add(object0);
                            }
                        }
                        u0 = new ArrayList(n1.o.u(arrayList0));
                        for(Object object1: arrayList0) {
                            ((ArrayList)u0).add(((Q1.U)object1).getName());
                        }
                    }
                }
            }
            if(u0 == null) {
                u0 = n1.u.i;
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object2: u0) {
                z1.i.d(((l2.f)object2), "it");
                if(!map0.containsKey(((l2.f)object2))) {
                    arrayList1.add(object2);
                }
            }
            ArrayList arrayList2 = new ArrayList(n1.o.u(arrayList1));
            for(Object object3: arrayList1) {
                arrayList2.add(((l2.f)object3).b() + " = ...");
            }
            Set set0 = map0.entrySet();
            ArrayList arrayList3 = new ArrayList(n1.o.u(set0));
            for(Object object4: set0) {
                l2.f f0 = (l2.f)((Map.Entry)object4).getKey();
                q2.g g0 = (q2.g)((Map.Entry)object4).getValue();
                arrayList3.add(f0.b() + " = " + (u0.contains(f0) ? "..." : this.B(g0)));
            }
            ArrayList arrayList4 = n1.l.Q(arrayList3, arrayList2);
            if(arrayList4.size() <= 1) {
                list1 = n1.l.Z(arrayList4);
            }
            else {
                Object[] arr_object = arrayList4.toArray(new Comparable[0]);
                z1.i.e(((Comparable[])arr_object), "<this>");
                if(((Comparable[])arr_object).length > 1) {
                    Arrays.sort(((Comparable[])arr_object));
                }
                list1 = n1.i.x(arr_object);
            }
            if(((n2.a)j0.a(k.W[37], k0)).j || !list1.isEmpty()) {
                n1.l.J(list1, stringBuilder0, ", ", "(", ")", null, 0x70);
            }
        }
        if(this.u() && (C2.c.i(x0) || x0.I0().i() instanceof C)) {
            stringBuilder0.append(" /* annotation class not found */");
        }
        String s = stringBuilder0.toString();
        z1.i.d(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final void y(StringBuilder stringBuilder0, O1.a a0, O1.e e0) {
        if(this.q().contains(h.o)) {
            k k0 = this.a;
            Set set0 = a0 instanceof x ? k0.f() : ((Set)k0.J.a(k.W[34], k0));
            y1.b b0 = (y1.b)k0.L.a(k.W[36], k0);
            for(Object object0: a0.s()) {
                c c0 = (c)object0;
                if(!n1.l.A(set0, c0.a()) && !z1.i.a(c0.a(), K1.n.r) && (b0 == null || ((Boolean)b0.l(c0)).booleanValue())) {
                    stringBuilder0.append(this.x(c0, e0));
                    if(((Boolean)k0.I.a(k.W[33], k0)).booleanValue()) {
                        stringBuilder0.append('\n');
                    }
                    else {
                        stringBuilder0.append(" ");
                    }
                }
            }
        }
    }

    public static void z(g g0, StringBuilder stringBuilder0, O1.a a0) {
        g0.y(stringBuilder0, a0, null);
    }
}

