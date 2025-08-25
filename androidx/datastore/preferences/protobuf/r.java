package androidx.datastore.preferences.protobuf;

import j..util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map.Entry;

public final class r {
    public final Y a;
    public boolean b;
    public static final int c;

    static {
        new r(0);
    }

    public r() {
        this.a = Y.f();
    }

    public r(int v) {
        Y y0 = Y.f();
        super();
        this.a = y0;
        this.a();
        this.a();
    }

    public final void a() {
        if(this.b) {
            return;
        }
        Y y0 = this.a;
        int v = y0.i.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Map.Entry map$Entry0 = y0.c(v1);
            if(map$Entry0.getValue() instanceof w) {
                w w0 = (w)map$Entry0.getValue();
                w0.getClass();
                T.c.getClass();
                Class class0 = w0.getClass();
                T.c.a(class0).c(w0);
                w0.h();
            }
        }
        if(!y0.k) {
            if(y0.i.size() > 0) {
                y0.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator iterator0 = y0.d().iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                ((Map.Entry)object0).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if(!y0.k) {
            y0.j = y0.j.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(y0.j);
            y0.m = y0.m.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(y0.m);
            y0.k = true;
        }
        this.b = true;
    }

    public static void b(m m0, r0 r00, int v, Object object0) {
        if(r00 == r0.l) {
            m0.Q0(v, 3);
            ((a)object0).b(m0);
            m0.Q0(v, 4);
            return;
        }
        m0.Q0(v, r00.j);
        switch(r00.ordinal()) {
            case 0: {
                m0.K0(Double.doubleToRawLongBits(((double)(((Double)object0)))));
                return;
            }
            case 1: {
                m0.I0(Float.floatToRawIntBits(((float)(((Float)object0)))));
                return;
            }
            case 2: {
                m0.U0(((long)(((Long)object0))));
                return;
            }
            case 3: {
                m0.U0(((long)(((Long)object0))));
                return;
            }
            case 4: {
                m0.M0(((int)(((Integer)object0))));
                return;
            }
            case 5: {
                m0.K0(((long)(((Long)object0))));
                return;
            }
            case 6: {
                m0.I0(((int)(((Integer)object0))));
                return;
            }
            case 7: {
                m0.C0(((byte)((Boolean)object0).booleanValue()));
                return;
            }
            case 8: {
                if(object0 instanceof g) {
                    m0.G0(((g)object0));
                    return;
                }
                m0.P0(((String)object0));
                return;
            }
            case 9: {
                ((a)object0).b(m0);
                return;
            }
            case 10: {
                m0.getClass();
                m0.S0(((w)(((a)object0))).a(null));
                ((a)object0).b(m0);
                return;
            }
            case 11: {
                if(object0 instanceof g) {
                    m0.G0(((g)object0));
                    return;
                }
                m0.S0(((byte[])object0).length);
                m0.D0(((byte[])object0), 0, ((byte[])object0).length);
                return;
            }
            case 12: {
                m0.S0(((int)(((Integer)object0))));
                return;
            }
            case 13: {
                m0.M0(((int)(((Integer)object0))));
                return;
            }
            case 14: {
                m0.I0(((int)(((Integer)object0))));
                return;
            }
            case 15: {
                m0.K0(((long)(((Long)object0))));
                return;
            }
            case 16: {
                int v1 = (int)(((Integer)object0));
                m0.S0(v1 >> 0x1F ^ v1 << 1);
                return;
            }
            case 17: {
                long v2 = (long)(((Long)object0));
                m0.U0(v2 >> 0x3F ^ v2 << 1);
            }
        }
    }

    @Override
    public final Object clone() {
        r r0 = new r();
        Y y0 = this.a;
        if(y0.i.size() <= 0) {
            Iterator iterator0 = y0.d().iterator();
            if(!iterator0.hasNext()) {
                return r0;
            }
            Object object0 = iterator0.next();
            if(((Map.Entry)object0).getKey() != null) {
                throw new ClassCastException();
            }
            ((Map.Entry)object0).getValue();
            throw null;
        }
        Map.Entry map$Entry0 = y0.c(0);
        if(map$Entry0.getKey() != null) {
            throw new ClassCastException();
        }
        map$Entry0.getValue();
        throw null;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof r ? this.a.equals(((r)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

