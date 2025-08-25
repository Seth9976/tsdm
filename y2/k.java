package y2;

import N1.j;
import Q1.B;
import Q1.p;
import e2.h;
import i2.a;
import i2.f;
import i2.g;
import java.util.List;
import o.M0;

public final class k {
    public final i a;
    public final f b;
    public final j c;
    public final B d;
    public final g e;
    public final a f;
    public final h g;
    public final M0 h;
    public final s i;

    public k(i i0, f f0, j j0, B b0, g g0, a a0, h h0, M0 m00, List list0) {
        z1.i.e(i0, "components");
        String s1;
        z1.i.e(f0, "nameResolver");
        z1.i.e(j0, "containingDeclaration");
        z1.i.e(g0, "versionRequirementTable");
        z1.i.e(a0, "metadataVersion");
        z1.i.e(list0, "typeParameters");
        super();
        this.a = i0;
        this.b = f0;
        this.c = j0;
        this.d = b0;
        this.e = g0;
        this.f = a0;
        this.g = h0;
        String s = "Deserializer for \"" + j0.getName() + '\"';
        if(h0 == null) {
            s1 = "[container not found]";
        }
        else {
            s1 = "Class \'" + h0.a().b().b() + '\'';
            if(s1 == null) {
                s1 = "[container not found]";
            }
        }
        this.h = new M0(this, m00, list0, s, s1);
        this.i = new s(this);
    }

    public final k a(j j0, List list0, f f0, B b0, g g0, a a0) {
        z1.i.e(list0, "typeParameterProtos");
        z1.i.e(f0, "nameResolver");
        z1.i.e(g0, "versionRequirementTable");
        z1.i.e(a0, "metadataVersion");
        return (a0.b != 1 || a0.c < 4) && a0.b <= 1 ? new k(this.a, f0, j0, b0, this.e, a0, this.g, this.h, list0) : new k(this.a, f0, j0, b0, g0, a0, this.g, this.h, list0);
    }

    public static k b(k k0, p p0, List list0) {
        return k0.a(p0, list0, k0.b, k0.d, k0.e, k0.f);
    }
}

