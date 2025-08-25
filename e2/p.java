package e2;

import z1.i;

public final class p {
    public final String a;

    public p(String s) {
        this.a = s;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? i.a(this.a, ((p)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "MemberSignature(signature=" + this.a + ')';
    }
}

