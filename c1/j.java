package c1;

import E1.C;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public final class j implements l {
    public static final j a;

    static {
        j.a = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c1.l
    public final Object a(ByteBuffer byteBuffer0) {
        if(byteBuffer0 == null) {
            return null;
        }
        try {
            x.b.getClass();
            JSONTokener jSONTokener0 = new JSONTokener(x.c(byteBuffer0));
            Object object0 = jSONTokener0.nextValue();
            if(jSONTokener0.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return object0;
        }
        catch(JSONException jSONException0) {
            throw new IllegalArgumentException("Invalid JSON", jSONException0);
        }
    }

    @Override  // c1.l
    public final ByteBuffer b(Object object0) {
        if(object0 == null) {
            return null;
        }
        Object object1 = C.l0(object0);
        if(object1 instanceof String) {
            String s = JSONObject.quote(((String)object1));
            x.b.getClass();
            return x.d(s);
        }
        x.b.getClass();
        return x.d(object1.toString());
    }
}

