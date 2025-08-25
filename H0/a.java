package H0;

import A2.m;
import E1.C;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class a extends C {
    public final Map n;
    public final m o;
    public final boolean p;

    public a(Map map0, boolean z) {
        super(4);
        this.o = new m();
        this.n = map0;
        this.p = z;
    }

    @Override  // E1.C
    public final String H() {
        return (String)this.n.get("method");
    }

    @Override  // E1.C
    public final boolean I() {
        return this.p;
    }

    @Override  // E1.C
    public final d J() {
        return this.o;
    }

    @Override  // E1.C
    public final boolean N() {
        return this.n.containsKey("transactionId");
    }

    public final void o0(ArrayList arrayList0) {
        if(!this.p) {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            hashMap1.put("code", ((String)this.o.k));
            hashMap1.put("message", ((String)this.o.l));
            hashMap1.put("data", ((HashMap)this.o.m));
            hashMap0.put("error", hashMap1);
            arrayList0.add(hashMap0);
        }
    }

    public final void p0(ArrayList arrayList0) {
        if(!this.p) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("result", ((Serializable)this.o.j));
            arrayList0.add(hashMap0);
        }
    }

    @Override  // E1.C
    public final Object y(String s) {
        return this.n.get(s);
    }
}

