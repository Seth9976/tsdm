package k1;

import c1.u;
import c1.v;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

public final class c extends v {
    public static final c d;

    static {
        c.d = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.v
    public final Object f(byte b, ByteBuffer byteBuffer0) {
        switch(b) {
            case 0xFFFFFF81: {
                ArrayList arrayList0 = (ArrayList)this.e(byteBuffer0);
                e e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
                Boolean boolean0 = (Boolean)arrayList0.get(0);
                if(boolean0 == null) {
                    throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
                }
                e0.a = boolean0;
                Boolean boolean1 = (Boolean)arrayList0.get(1);
                if(boolean1 == null) {
                    throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
                }
                e0.b = boolean1;
                Map map0 = (Map)arrayList0.get(2);
                if(map0 == null) {
                    throw new IllegalStateException("Nonnull field \"headers\" is null.");
                }
                e0.c = map0;
                return e0;
            }
            case 0xFFFFFF82: {
                ArrayList arrayList1 = (ArrayList)this.e(byteBuffer0);
                a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
                Boolean boolean2 = (Boolean)arrayList1.get(0);
                if(boolean2 == null) {
                    throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
                }
                a0.a = boolean2;
                return a0;
            }
            default: {
                return super.f(b, byteBuffer0);
            }
        }
    }

    @Override  // c1.v
    public final void k(u u0, Object object0) {
        if(object0 instanceof e) {
            u0.write(0x81);
            ((e)object0).getClass();
            ArrayList arrayList0 = new ArrayList(3);
            arrayList0.add(((e)object0).a);
            arrayList0.add(((e)object0).b);
            arrayList0.add(((e)object0).c);
            this.k(u0, arrayList0);
            return;
        }
        if(object0 instanceof a) {
            u0.write(130);
            ((a)object0).getClass();
            ArrayList arrayList1 = new ArrayList(1);
            arrayList1.add(((a)object0).a);
            this.k(u0, arrayList1);
            return;
        }
        super.k(u0, object0);
    }
}

