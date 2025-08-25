package y2;

import N1.N;
import g2.j;
import i2.a;
import i2.f;
import z1.i;

public final class d {
    public final f a;
    public final j b;
    public final a c;
    public final N d;

    public d(f f0, j j0, a a0, N n0) {
        i.e(f0, "nameResolver");
        i.e(j0, "classProto");
        i.e(n0, "sourceElement");
        super();
        this.a = f0;
        this.b = j0;
        this.c = a0;
        this.d = n0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!i.a(this.a, ((d)object0).a)) {
            return false;
        }
        if(!i.a(this.b, ((d)object0).b)) {
            return false;
        }
        return i.a(this.c, ((d)object0).c) ? i.a(this.d, ((d)object0).d) : false;
    }

    @Override
    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}

