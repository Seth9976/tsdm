package a2;

import C2.x;
import java.util.ArrayList;
import java.util.List;

public final class v {
    public final x a;
    public final List b;
    public final ArrayList c;
    public final List d;

    public v(x x0, List list0, ArrayList arrayList0, List list1) {
        this.a = x0;
        this.b = list0;
        this.c = arrayList0;
        this.d = list1;
    }

    // 去混淆评级： 中等(50)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof v && this.a.equals(((v)object0).a) && this.b.equals(((v)object0).b) && this.c.equals(((v)object0).c) && this.d.equals(((v)object0).d);
    }

    @Override
    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 961) * 0x1F) * 961;
    }

    @Override
    public final String toString() {
        return "MethodSignatureData(returnType=" + this.a + ", receiverType=null, valueParameters=" + this.b + ", typeParameters=" + this.c + ", hasStableParameterNames=false, errors=" + this.d + ')';
    }
}

