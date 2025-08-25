package b2;

import C2.B;
import d2.b;
import java.util.Set;
import z1.i;

public final class a {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Set e;
    public final B f;

    public a(int v, int v1, boolean z, boolean z1, Set set0, B b0) {
        b.i(v, "howThisTypeIsUsed");
        b.i(v1, "flexibility");
        super();
        this.a = v;
        this.b = v1;
        this.c = z;
        this.d = z1;
        this.e = set0;
        this.f = b0;
    }

    public a(int v, boolean z, boolean z1, Set set0, int v1) {
        if((v1 & 16) != 0) {
            set0 = null;
        }
        this(v, 1, ((v1 & 4) == 0 ? z : false), ((v1 & 8) == 0 ? z1 : false), set0, null);
    }

    public static a a(a a0, int v, boolean z, Set set0, B b0, int v1) {
        int v2 = a0.a;
        if((v1 & 2) != 0) {
            v = a0.b;
        }
        if((v1 & 4) != 0) {
            z = a0.c;
        }
        boolean z1 = a0.d;
        if((v1 & 16) != 0) {
            set0 = a0.e;
        }
        if((v1 & 0x20) != 0) {
            b0 = a0.f;
        }
        a0.getClass();
        b.i(v2, "howThisTypeIsUsed");
        b.i(v, "flexibility");
        return new a(v2, v, z, z1, set0, b0);
    }

    public final a b(int v) {
        b.i(v, "flexibility");
        return a.a(this, v, false, null, null, 61);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof a && i.a(((a)object0).f, this.f) && ((a)object0).a == this.a && ((a)object0).b == this.b && ((a)object0).c == this.c && ((a)object0).d == this.d;
    }

    @Override
    public final int hashCode() {
        int v = this.f == null ? 0 : this.f.hashCode();
        int v1 = P.i.b(this.a) + v * 0x1F + v;
        int v2 = P.i.b(this.b) + v1 * 0x1F + v1;
        int v3 = v2 * 0x1F + this.c + v2;
        return v3 * 0x1F + this.d + v3;
    }

    @Override
    public final String toString() {
        String s1;
        String s;
        StringBuilder stringBuilder0 = new StringBuilder("JavaTypeAttributes(howThisTypeIsUsed=");
        switch(this.a) {
            case 1: {
                s = "SUPERTYPE";
                break;
            }
            case 2: {
                s = "COMMON";
                break;
            }
            default: {
                s = "null";
            }
        }
        stringBuilder0.append(s);
        stringBuilder0.append(", flexibility=");
        switch(this.b) {
            case 1: {
                s1 = "INFLEXIBLE";
                break;
            }
            case 2: {
                s1 = "FLEXIBLE_UPPER_BOUND";
                break;
            }
            case 3: {
                s1 = "FLEXIBLE_LOWER_BOUND";
                break;
            }
            default: {
                s1 = "null";
            }
        }
        stringBuilder0.append(s1);
        stringBuilder0.append(", isRaw=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isForAnnotationParameter=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", visitedTypeParameters=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", defaultType=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

