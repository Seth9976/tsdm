package C2;

import D2.f;
import P.i;

public abstract class O {
    public abstract int a();

    public abstract x b();

    public abstract boolean c();

    public abstract O d(f arg1);

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof O && this.c() == ((O)object0).c() && this.a() == ((O)object0).a() && this.b().equals(((O)object0).b());
    }

    @Override
    public final int hashCode() {
        int v = i.b(this.a());
        if(Z.l(this.b())) {
            return v * 0x1F + 19;
        }
        return this.c() ? v * 0x1F + 17 : v * 0x1F + this.b().hashCode();
    }

    @Override
    public final String toString() {
        if(this.c()) {
            return "*";
        }
        return this.a() == 1 ? this.b().toString() : X.m(this.a()) + " " + this.b();
    }
}

