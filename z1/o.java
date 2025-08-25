package z1;

import E1.s;
import H1.p0;

public abstract class o extends b implements s {
    public final boolean o;

    public o(Object object0, Class class0, String s, String s1, int v) {
        boolean z = true;
        super(object0, class0, s, s1, (v & 1) == 1);
        if((v & 2) != 2) {
            z = false;
        }
        this.o = z;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(object0 instanceof o) {
                return this.c().equals(((o)object0).c()) && this.l.equals(((o)object0).l) && this.m.equals(((o)object0).m) && i.a(this.j, ((o)object0).j);
            }
            return object0 instanceof s ? object0.equals(this.h()) : false;
        }
        return true;
    }

    public final E1.b h() {
        if(this.o) {
            return this;
        }
        E1.b b0 = this.i;
        if(b0 == null) {
            b0 = this.a();
            this.i = b0;
        }
        return b0;
    }

    @Override
    public final int hashCode() {
        int v = this.c().hashCode();
        return this.m.hashCode() + (this.l.hashCode() + v * 0x1F) * 0x1F;
    }

    public final s m() {
        if(this.o) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        E1.b b0 = this.h();
        if(b0 == this) {
            throw new p0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");  // 初始化器: Ljava/lang/Error;-><init>(Ljava/lang/String;)V
        }
        return (s)b0;
    }

    @Override
    public final String toString() {
        E1.b b0 = this.h();
        return b0 == this ? d2.b.f(new StringBuilder("property "), this.l, " (Kotlin reflection is not available)") : b0.toString();
    }
}

