package c1;

import E1.C;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public final class k implements q {
    public static final k a;

    static {
        k.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.q
    public ByteBuffer a(m m0) {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("method", m0.a);
            jSONObject0.put("args", C.l0(m0.b));
            Object object0 = C.l0(jSONObject0);
            if(object0 instanceof String) {
                String s = JSONObject.quote(((String)object0));
                x.b.getClass();
                return x.d(s);
            }
            x.b.getClass();
            return x.d(object0.toString());
        }
        catch(JSONException jSONException0) {
            throw new IllegalArgumentException("Invalid JSON", jSONException0);
        }
    }

    @Override  // c1.q
    public ByteBuffer b(Object object0) {
        JSONArray jSONArray0 = new JSONArray().put(C.l0(object0));
        if(jSONArray0 == null) {
            return null;
        }
        Object object1 = C.l0(jSONArray0);
        if(object1 instanceof String) {
            String s = JSONObject.quote(((String)object1));
            x.b.getClass();
            return x.d(s);
        }
        x.b.getClass();
        return x.d(object1.toString());
    }

    @Override  // c1.q
    public m c(ByteBuffer byteBuffer0) {
        Object object1;
        Object object0 = null;
        if(byteBuffer0 == null) {
            object1 = null;
        }
        else {
            try {
                x.b.getClass();
                JSONTokener jSONTokener0 = new JSONTokener(x.c(byteBuffer0));
                object1 = jSONTokener0.nextValue();
                if(jSONTokener0.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
            }
            catch(JSONException jSONException0) {
                try {
                    throw new IllegalArgumentException("Invalid JSON", jSONException0);
                label_11:
                    if(object1 instanceof JSONObject) {
                        Object object2 = ((JSONObject)object1).get("method");
                        Object object3 = ((JSONObject)object1).opt("args");
                        if(object3 != JSONObject.NULL) {
                            object0 = object3;
                        }
                        if(object2 instanceof String) {
                            return new m(((String)object2), object0);
                        }
                    }
                    throw new IllegalArgumentException("Invalid method call: " + object1);
                }
                catch(JSONException jSONException1) {
                }
                throw new IllegalArgumentException("Invalid JSON", jSONException1);
            }
        }
        goto label_11;
    }

    @Override  // c1.q
    public Object d(ByteBuffer byteBuffer0) {
        Object object1;
        Object object0 = null;
        try {
            x.b.getClass();
            JSONTokener jSONTokener0 = new JSONTokener(x.c(byteBuffer0));
            object1 = jSONTokener0.nextValue();
            if(jSONTokener0.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            goto label_8;
        }
        catch(JSONException jSONException0) {
            try {
                throw new IllegalArgumentException("Invalid JSON", jSONException0);
            label_8:
                if(object1 instanceof JSONArray) {
                    switch(((JSONArray)object1).length()) {
                        case 1: {
                            goto label_11;
                        }
                        case 3: {
                            goto label_13;
                        }
                    }
                    throw new IllegalArgumentException("Invalid envelope: " + object1);
                label_11:
                    Object object2 = ((JSONArray)object1).opt(0);
                    return object2 == JSONObject.NULL ? null : object2;
                label_13:
                    Object object3 = ((JSONArray)object1).get(0);
                    Object object4 = ((JSONArray)object1).opt(1);
                    Object object5 = JSONObject.NULL;
                    if(object4 == object5) {
                        object4 = null;
                    }
                    Object object6 = ((JSONArray)object1).opt(2);
                    if(object6 != object5) {
                        object0 = object6;
                    }
                    if(object3 instanceof String && (object4 == null || object4 instanceof String)) {
                        throw new i(((String)object3), ((String)object4), object0);
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + object1);
            }
            catch(JSONException jSONException1) {
            }
        }
        throw new IllegalArgumentException("Invalid JSON", jSONException1);
    }

    @Override  // c1.q
    public ByteBuffer e(String s, String s1) {
        JSONArray jSONArray0 = new JSONArray().put("error").put(C.l0(s)).put(JSONObject.NULL).put(C.l0(s1));
        if(jSONArray0 == null) {
            return null;
        }
        Object object0 = C.l0(jSONArray0);
        if(object0 instanceof String) {
            String s2 = JSONObject.quote(((String)object0));
            x.b.getClass();
            return x.d(s2);
        }
        x.b.getClass();
        return x.d(object0.toString());
    }

    @Override  // c1.q
    public ByteBuffer f(String s, String s1, Object object0) {
        JSONArray jSONArray0 = new JSONArray().put(s).put(C.l0(s1)).put(C.l0(object0));
        if(jSONArray0 == null) {
            return null;
        }
        Object object1 = C.l0(jSONArray0);
        if(object1 instanceof String) {
            String s2 = JSONObject.quote(((String)object1));
            x.b.getClass();
            return x.d(s2);
        }
        x.b.getClass();
        return x.d(object1.toString());
    }
}

