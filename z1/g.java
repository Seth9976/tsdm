package z1;

import E1.f;

public abstract class g extends b implements f, z1.f {
    public final int o;
    public final int p;

    public g(int v) {
        this(v, a.i, null, null, null, 0);
    }

    public g(int v, Object object0) {
        this(v, object0, null, null, null, 0);
    }

    public g(int v, Object object0, Class class0, String s, String s1, int v1) {
        super(object0, class0, s, s1, (v1 & 1) == 1);
        this.o = v;
        this.p = 0;
    }

    @Override  // z1.b
    public final E1.b a() {
        return t.a.a(this);
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(object0 instanceof g) {
                return this.getName().equals(((g)object0).getName()) && this.f().equals(((g)object0).f()) && this.p == ((g)object0).p && this.o == ((g)object0).o && i.a(this.j, ((g)object0).j) && i.a(this.c(), ((g)object0).c());
            }
            if(object0 instanceof f) {
                E1.b b0 = this.i;
                if(b0 == null) {
                    b0 = this.a();
                    this.i = b0;
                }
                return object0.equals(b0);
            }
            return false;
        }
        return true;
    }

    @Override  // z1.f
    public final int g() {
        return this.o;
    }

    @Override
    public final int hashCode() {
        int v = this.c() == null ? 0 : this.c().hashCode() * 0x1F;
        int v1 = this.getName().hashCode();
        return this.f().hashCode() + (v1 + v) * 0x1F;
    }

    @Override
    public final String toString() {
        E1.b b0 = this.i;
        if(b0 == null) {
            b0 = this.a();
            this.i = b0;
        }
        if(b0 != this) {
            return b0.toString();
        }
        return "<init>".equals(this.getName()) ? "constructor (Kotlin reflection is not available)" : "function " + this.getName() + " (Kotlin reflection is not available)";
    }
}

