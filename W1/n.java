package W1;

import d2.i;
import d2.j;
import java.util.Collection;

public final class n {
    public final j a;
    public final Collection b;
    public final boolean c;

    public n(j j0, Collection collection0) {
        this(j0, collection0, j0.a == i.k);
    }

    public n(j j0, Collection collection0, boolean z) {
        z1.i.e(collection0, "qualifierApplicabilityTypes");
        super();
        this.a = j0;
        this.b = collection0;
        this.c = z;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(!z1.i.a(this.a, ((n)object0).a)) {
            return false;
        }
        return z1.i.a(this.b, ((n)object0).b) ? this.c == ((n)object0).c : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        int v2 = this.c;
        if(v2) {
            v2 = 1;
        }
        return (v1 + v * 0x1F) * 0x1F + v2;
    }

    @Override
    public final String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.a + ", qualifierApplicabilityTypes=" + this.b + ", definitelyNotNull=" + this.c + ')';
    }
}

