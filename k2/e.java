package k2;

import E1.C;
import z1.i;

public final class e extends C {
    public final String n;
    public final String o;

    public e(String s, String s1) {
        i.e(s, "name");
        i.e(s1, "desc");
        super(28);
        this.n = s;
        this.o = s1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return i.a(this.n, ((e)object0).n) ? i.a(this.o, ((e)object0).o) : false;
    }

    @Override  // E1.C
    public final String h() {
        return this.n + this.o;
    }

    @Override
    public final int hashCode() {
        return this.o.hashCode() + this.n.hashCode() * 0x1F;
    }
}

