package c1;

import java.util.Map;
import org.json.JSONObject;

public final class m {
    public final String a;
    public final Object b;

    public m(String s, Object object0) {
        this.a = s;
        this.b = object0;
    }

    public final Object a(String s) {
        Object object0 = this.b;
        if(object0 == null) {
            return null;
        }
        if(object0 instanceof Map) {
            return ((Map)object0).get(s);
        }
        if(!(object0 instanceof JSONObject)) {
            throw new ClassCastException();
        }
        return ((JSONObject)object0).opt(s);
    }
}

