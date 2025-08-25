package S0;

import B2.m;
import android.util.Log;
import c1.c;
import c3.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;
import x0.o;
import x0.t;

public final class s implements c, b, o {
    public final int i;
    public final Object j;

    public s(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    @Override  // c3.b
    public Object a(e3.b b0) {
        return (e3.c)this.j;
    }

    @Override  // x0.o
    public Object b() {
        Object object0 = this.j;
        if(this.i != 5) {
            Class class0 = (Class)object0;
            try {
                return t.a.a(class0);
            }
            catch(Exception exception0) {
                throw new RuntimeException("Unable to create instance of " + class0 + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", exception0);
            }
        }
        Constructor constructor0 = (Constructor)object0;
        try {
            return constructor0.newInstance();
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("Failed to invoke constructor \'" + A0.c.b(constructor0) + "\' with no args", instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("Failed to invoke constructor \'" + A0.c.b(constructor0) + "\' with no args", invocationTargetException0.getCause());
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.12.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException0);
        }
    }

    @Override  // c1.c
    public void c(Object object0) {
        boolean z = false;
        if(object0 != null) {
            try {
                z = ((JSONObject)object0).getBoolean("handled");
            }
            catch(JSONException jSONException0) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + jSONException0);
            }
        }
        ((m)((s)this.j).j).c(z);
    }
}

