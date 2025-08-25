package j1;

import c1.u;
import c1.v;
import java.nio.ByteBuffer;
import java.util.List;
import n1.n;
import z1.i;

public final class b extends v {
    public final int d;
    public static final b e;

    static {
        b.e = new b(0);
    }

    public b(int v) {
        this.d = v;
        super();
    }

    @Override  // c1.v
    public Object f(byte b, ByteBuffer byteBuffer0) {
        if(this.d != 1) {
            return super.f(b, byteBuffer0);
        }
        i.e(byteBuffer0, "buffer");
        if(b == 0xFFFFFF81) {
            Long long0 = (Long)this.e(byteBuffer0);
            if(long0 != null) {
                int v1 = (int)long0.longValue();
                K.j.getClass();
                K[] arr_k = K.values();
                for(int v = 0; v < arr_k.length; ++v) {
                    K k0 = arr_k[v];
                    if(k0.i == v1) {
                        return k0;
                    }
                }
                return null;
            }
        }
        else {
            switch(b) {
                case 0xFFFFFF82: {
                    Object object0 = this.e(byteBuffer0);
                    List list0 = object0 instanceof List ? ((List)object0) : null;
                    if(list0 != null) {
                        String s = (String)list0.get(0);
                        Object object1 = list0.get(1);
                        i.c(object1, "null cannot be cast to non-null type kotlin.Boolean");
                        return new g(s, ((Boolean)object1).booleanValue());
                    }
                    break;
                }
                case 0xFFFFFF83: {
                    Object object2 = this.e(byteBuffer0);
                    List list1 = object2 instanceof List ? ((List)object2) : null;
                    if(list1 != null) {
                        String s1 = (String)list1.get(0);
                        Object object3 = list1.get(1);
                        i.c(object3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.StringListLookupResultType");
                        return new M(s1, ((K)object3));
                    }
                    break;
                }
                default: {
                    return super.f(b, byteBuffer0);
                }
            }
        }
        return null;
    }

    @Override  // c1.v
    public void k(u u0, Object object0) {
        if(this.d != 1) {
            super.k(u0, object0);
            return;
        }
        if(object0 instanceof K) {
            u0.write(0x81);
            this.k(u0, ((K)object0).i);
            return;
        }
        if(object0 instanceof g) {
            u0.write(130);
            this.k(u0, n.q(new Object[]{((g)object0).a, Boolean.valueOf(((g)object0).b)}));
            return;
        }
        if(object0 instanceof M) {
            u0.write(0x83);
            this.k(u0, n.q(new Object[]{((M)object0).a, ((M)object0).b}));
            return;
        }
        super.k(u0, object0);
    }
}

