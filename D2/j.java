package d2;

public final class j {
    public final i a;
    public final boolean b;

    public j(i i0) {
        this.a = i0;
        this.b = false;
    }

    public j(i i0, boolean z) {
        this.a = i0;
        this.b = z;
    }

    public static j a(j j0, i i0, boolean z, int v) {
        if((v & 1) != 0) {
            i0 = j0.a;
        }
        if((v & 2) != 0) {
            z = j0.b;
        }
        j0.getClass();
        z1.i.e(i0, "qualifier");
        return new j(i0, z);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return this.a == ((j)object0).a ? this.b == ((j)object0).b : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b;
        if(v1) {
            v1 = 1;
        }
        return v * 0x1F + v1;
    }

    @Override
    public final String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.a + ", isForWarningOnly=" + this.b + ')';
    }
}

