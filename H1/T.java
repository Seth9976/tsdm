package h1;

import c1.v;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public final class t extends v {
    public static final t d;

    static {
        t.d = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.v
    public final Object f(byte b, ByteBuffer byteBuffer0) {
        switch(b) {
            case 0xFFFFFF81: {
                Object object0 = this.e(byteBuffer0);
                if(object0 != null) {
                    return u.values()[((Long)object0).intValue()];
                }
                break;
            }
            case 0xFFFFFF82: {
                Object object1 = this.e(byteBuffer0);
                if(object1 != null) {
                    return w.values()[((Long)object1).intValue()];
                }
                break;
            }
            case 0xFFFFFF83: {
                Object object2 = this.e(byteBuffer0);
                if(object2 != null) {
                    return m.values()[((Long)object2).intValue()];
                }
                break;
            }
            case 0xFFFFFF84: {
                ArrayList arrayList0 = (ArrayList)this.e(byteBuffer0);
                o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
                Boolean boolean0 = (Boolean)arrayList0.get(0);
                if(boolean0 == null) {
                    throw new IllegalStateException("Nonnull field \"allowMultiple\" is null.");
                }
                o0.a = boolean0;
                Boolean boolean1 = (Boolean)arrayList0.get(1);
                if(boolean1 == null) {
                    throw new IllegalStateException("Nonnull field \"usePhotoPicker\" is null.");
                }
                o0.b = boolean1;
                o0.c = (Long)arrayList0.get(2);
                return o0;
            }
            case 0xFFFFFF85: {
                ArrayList arrayList1 = (ArrayList)this.e(byteBuffer0);
                r r0 = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
                r0.a = (Double)arrayList1.get(0);
                r0.b = (Double)arrayList1.get(1);
                Long long0 = (Long)arrayList1.get(2);
                if(long0 == null) {
                    throw new IllegalStateException("Nonnull field \"quality\" is null.");
                }
                r0.c = long0;
                return r0;
            }
            case 0xFFFFFF86: {
                ArrayList arrayList2 = (ArrayList)this.e(byteBuffer0);
                s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                r r1 = (r)arrayList2.get(0);
                if(r1 == null) {
                    throw new IllegalStateException("Nonnull field \"imageSelectionOptions\" is null.");
                }
                s0.a = r1;
                return s0;
            }
            case 0xFFFFFF87: {
                ArrayList arrayList3 = (ArrayList)this.e(byteBuffer0);
                x x0 = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
                x0.a = (Long)arrayList3.get(0);
                return x0;
            }
            case -120: {
                ArrayList arrayList4 = (ArrayList)this.e(byteBuffer0);
                h1.v v0 = new h1.v();  // 初始化器: Ljava/lang/Object;-><init>()V
                w w0 = (w)arrayList4.get(0);
                if(w0 == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                v0.a = w0;
                v0.b = (u)arrayList4.get(1);
                return v0;
            }
            case 0xFFFFFF89: {
                ArrayList arrayList5 = (ArrayList)this.e(byteBuffer0);
                k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
                String s1 = (String)arrayList5.get(0);
                if(s1 == null) {
                    throw new IllegalStateException("Nonnull field \"code\" is null.");
                }
                k0.a = s1;
                k0.b = (String)arrayList5.get(1);
                return k0;
            }
            case 0xFFFFFF8A: {
                ArrayList arrayList6 = (ArrayList)this.e(byteBuffer0);
                l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
                m m0 = (m)arrayList6.get(0);
                if(m0 == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                l0.a = m0;
                l0.b = (k)arrayList6.get(1);
                List list0 = (List)arrayList6.get(2);
                if(list0 == null) {
                    throw new IllegalStateException("Nonnull field \"paths\" is null.");
                }
                l0.c = list0;
                return l0;
            }
            default: {
                return super.f(b, byteBuffer0);
            }
        }
        return null;
    }

    @Override  // c1.v
    public final void k(c1.u u0, Object object0) {
        Integer integer0 = null;
        if(object0 instanceof u) {
            u0.write(0x81);
            if(object0 != null) {
                integer0 = ((u)object0).i;
            }
            this.k(u0, integer0);
            return;
        }
        if(object0 instanceof w) {
            u0.write(130);
            if(object0 != null) {
                integer0 = ((w)object0).i;
            }
            this.k(u0, integer0);
            return;
        }
        if(object0 instanceof m) {
            u0.write(0x83);
            if(object0 != null) {
                integer0 = ((m)object0).i;
            }
            this.k(u0, integer0);
            return;
        }
        if(object0 instanceof o) {
            u0.write(0x84);
            ((o)object0).getClass();
            ArrayList arrayList0 = new ArrayList(3);
            arrayList0.add(((o)object0).a);
            arrayList0.add(((o)object0).b);
            arrayList0.add(((o)object0).c);
            this.k(u0, arrayList0);
            return;
        }
        if(object0 instanceof r) {
            u0.write(0x85);
            ((r)object0).getClass();
            ArrayList arrayList1 = new ArrayList(3);
            arrayList1.add(((r)object0).a);
            arrayList1.add(((r)object0).b);
            arrayList1.add(((r)object0).c);
            this.k(u0, arrayList1);
            return;
        }
        if(object0 instanceof s) {
            u0.write(0x86);
            ((s)object0).getClass();
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(((s)object0).a);
            this.k(u0, arrayList2);
            return;
        }
        if(object0 instanceof x) {
            u0.write(0x87);
            ((x)object0).getClass();
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(((x)object0).a);
            this.k(u0, arrayList3);
            return;
        }
        if(object0 instanceof h1.v) {
            u0.write(0x88);
            ((h1.v)object0).getClass();
            ArrayList arrayList4 = new ArrayList(2);
            arrayList4.add(((h1.v)object0).a);
            arrayList4.add(((h1.v)object0).b);
            this.k(u0, arrayList4);
            return;
        }
        if(object0 instanceof k) {
            u0.write(0x89);
            ((k)object0).getClass();
            ArrayList arrayList5 = new ArrayList(2);
            arrayList5.add(((k)object0).a);
            arrayList5.add(((k)object0).b);
            this.k(u0, arrayList5);
            return;
        }
        if(object0 instanceof l) {
            u0.write(0x8A);
            ((l)object0).getClass();
            ArrayList arrayList6 = new ArrayList(3);
            arrayList6.add(((l)object0).a);
            arrayList6.add(((l)object0).b);
            arrayList6.add(((l)object0).c);
            this.k(u0, arrayList6);
            return;
        }
        super.k(u0, object0);
    }
}

