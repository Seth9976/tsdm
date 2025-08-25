package H0;

import E1.C;
import c1.m;
import c1.o;
import java.util.Map;
import org.json.JSONObject;

public final class c extends C {
    public final b n;
    public final m o;

    public c(m m0, o o0) {
        super(4);
        this.o = m0;
        this.n = new b(o0, 0);
    }

    @Override  // E1.C
    public final String H() {
        return this.o.a;
    }

    @Override  // E1.C
    public final d J() {
        return this.n;
    }

    @Override  // E1.C
    public final boolean N() {
        Object object0 = this.o.b;
        if(object0 == null) {
            return false;
        }
        if(object0 instanceof Map) {
            return ((Map)object0).containsKey("transactionId");
        }
        if(!(object0 instanceof JSONObject)) {
            throw new ClassCastException();
        }
        return ((JSONObject)object0).has("transactionId");
    }

    @Override  // E1.C
    public final Object y(String s) {
        return this.o.a(s);
    }
}

